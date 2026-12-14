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
 * {@link UpdateManagedCollectorRequest} extends {@link RequestModel}
 *
 * <p>UpdateManagedCollectorRequest</p>
 */
public class UpdateManagedCollectorRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("workspace")
    @com.aliyun.core.annotation.Validation(required = true)
    private String workspace;

    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("collectorId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String collectorId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("clientToken")
    private String clientToken;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("collectorVersion")
    private String collectorVersion;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("configYaml")
    private String configYaml;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("dryRun")
    private Boolean dryRun;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("expectedVersion")
    private Long expectedVersion;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("protocols")
    private java.util.List<String> protocols;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("restorePrevious")
    private Boolean restorePrevious;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("telemetry")
    private Telemetry telemetry;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("tlsSecretRef")
    private String tlsSecretRef;

    private UpdateManagedCollectorRequest(Builder builder) {
        super(builder);
        this.workspace = builder.workspace;
        this.collectorId = builder.collectorId;
        this.clientToken = builder.clientToken;
        this.collectorVersion = builder.collectorVersion;
        this.configYaml = builder.configYaml;
        this.dryRun = builder.dryRun;
        this.expectedVersion = builder.expectedVersion;
        this.protocols = builder.protocols;
        this.restorePrevious = builder.restorePrevious;
        this.telemetry = builder.telemetry;
        this.tlsSecretRef = builder.tlsSecretRef;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateManagedCollectorRequest create() {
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
     * @return collectorId
     */
    public String getCollectorId() {
        return this.collectorId;
    }

    /**
     * @return clientToken
     */
    public String getClientToken() {
        return this.clientToken;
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
     * @return dryRun
     */
    public Boolean getDryRun() {
        return this.dryRun;
    }

    /**
     * @return expectedVersion
     */
    public Long getExpectedVersion() {
        return this.expectedVersion;
    }

    /**
     * @return protocols
     */
    public java.util.List<String> getProtocols() {
        return this.protocols;
    }

    /**
     * @return restorePrevious
     */
    public Boolean getRestorePrevious() {
        return this.restorePrevious;
    }

    /**
     * @return telemetry
     */
    public Telemetry getTelemetry() {
        return this.telemetry;
    }

    /**
     * @return tlsSecretRef
     */
    public String getTlsSecretRef() {
        return this.tlsSecretRef;
    }

    public static final class Builder extends Request.Builder<UpdateManagedCollectorRequest, Builder> {
        private String workspace; 
        private String collectorId; 
        private String clientToken; 
        private String collectorVersion; 
        private String configYaml; 
        private Boolean dryRun; 
        private Long expectedVersion; 
        private java.util.List<String> protocols; 
        private Boolean restorePrevious; 
        private Telemetry telemetry; 
        private String tlsSecretRef; 

        private Builder() {
            super();
        } 

        private Builder(UpdateManagedCollectorRequest request) {
            super(request);
            this.workspace = request.workspace;
            this.collectorId = request.collectorId;
            this.clientToken = request.clientToken;
            this.collectorVersion = request.collectorVersion;
            this.configYaml = request.configYaml;
            this.dryRun = request.dryRun;
            this.expectedVersion = request.expectedVersion;
            this.protocols = request.protocols;
            this.restorePrevious = request.restorePrevious;
            this.telemetry = request.telemetry;
            this.tlsSecretRef = request.tlsSecretRef;
        } 

        /**
         * <p>The name of the workspace. The workspace must already exist under the current account and in the requested region. Use default for the default workspace.</p>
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
         * <p>The identity of the managed Collector instance. This value is returned by the create operation. Use the same instance identity for query, update, and delete operations.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>mc-0123456789abcdef0123456789abcdef</p>
         */
        public Builder collectorId(String collectorId) {
            this.putPathParameter("collectorId", collectorId);
            this.collectorId = collectorId;
            return this;
        }

        /**
         * <p>The idempotency token, which is required for create and update requests that are not dry runs. The token must be 1 to 64 printable ASCII characters in length. Use the original value when you retry the same request, and use a new value for different configuration changes.</p>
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
         * <p>The open-source version number of the Collector. Valid values are returned by ListManagedCollectorRuntimeVersions in the current region. When you switch versions, submit the complete configYaml that matches the target version at the same time.</p>
         * 
         * <strong>example:</strong>
         * <p>0.165.0</p>
         */
        public Builder collectorVersion(String collectorVersion) {
            this.putBodyParameter("collectorVersion", collectorVersion);
            this.collectorVersion = collectorVersion;
            return this;
        }

        /**
         * <p>The complete native YAML string used by this version of the Collector. The UTF-8 encoded string cannot exceed 256 KiB. The OTLP receiver protocols must be consistent with the selected protocols. The trace pipeline can reference the platform-injected otlp_grpc or arms exporter.</p>
         * 
         * <strong>example:</strong>
         * <p>receivers:\n  otlp:\n    protocols:\n      grpc: {}\n      http: {}\nprocessors:\n  batch: {}\nservice:\n  pipelines:\n    traces:\n      receivers: [otlp]\n      processors: [batch]\n      exporters: [otlp_grpc/arms]\n</p>
         */
        public Builder configYaml(String configYaml) {
            this.putBodyParameter("configYaml", configYaml);
            this.configYaml = configYaml;
            return this;
        }

        /**
         * <p>Specifies whether to perform only a control plane dry run. If you set this parameter to true, only the dry run result is returned, and no instance is created or updated. If you set this parameter to false, the actual changes are processed. Default value: false.</p>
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
         * <p>The instance revision number for concurrency validation. Call GetManagedCollector to obtain the collector.revision value and pass it as is. The update request is rejected if the revision does not match.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder expectedVersion(Long expectedVersion) {
            this.putBodyParameter("expectedVersion", expectedVersion);
            this.expectedVersion = expectedVersion;
            return this;
        }

        /**
         * <p>The set of enabled OTLP receiver protocols. The set can include grpc and http, which correspond to ports 4317 and 4318, respectively.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;grpc&quot;, &quot;http&quot;]</p>
         */
        public Builder protocols(java.util.List<String> protocols) {
            this.putBodyParameter("protocols", protocols);
            this.protocols = protocols;
            return this;
        }

        /**
         * <p>Specifies whether to restore the previous running configuration. If you set this parameter to true, do not submit new values for collectorVersion, configYaml, protocols, or tlsSecretRef at the same time. Default value: false.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder restorePrevious(Boolean restorePrevious) {
            this.putBodyParameter("restorePrevious", restorePrevious);
            this.restorePrevious = restorePrevious;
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

        /**
         * <p>The reference name of the authorized mutual TLS credentials for the OTLP receiver. Use a reference that can be resolved by the platform. Do not submit the certificate or private key content in this parameter.</p>
         * 
         * <strong>example:</strong>
         * <p>collector-tls</p>
         */
        public Builder tlsSecretRef(String tlsSecretRef) {
            this.putBodyParameter("tlsSecretRef", tlsSecretRef);
            this.tlsSecretRef = tlsSecretRef;
            return this;
        }

        @Override
        public UpdateManagedCollectorRequest build() {
            return new UpdateManagedCollectorRequest(this);
        } 

    } 

    /**
     * 
     * {@link UpdateManagedCollectorRequest} extends {@link TeaModel}
     *
     * <p>UpdateManagedCollectorRequest</p>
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
             * <p>The region ID of the destination SLS project for self-monitoring. This value must be consistent with the actual region of the specified project.</p>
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
