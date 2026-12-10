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
         * <p>工作空间名称。须为当前账号和请求地域下已存在的工作空间，默认工作空间使用 default。</p>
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
         * <p>托管 Collector 实例标识。创建接口返回该值；查询、修改和删除时使用同一实例标识。</p>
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
         * <p>幂等令牌，非预检的创建和修改请求须提供。长度为 1 至 64 个可见 ASCII 字符；同一请求重试时沿用原值，不同配置变更使用新值。</p>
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
         * <p>Collector 开源版本号。可选值由当前地域的 ListManagedCollectorRuntimeVersions 返回；切换版本时同时提交与目标版本匹配的完整 configYaml。</p>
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
         * <p>该版本 Collector 使用的完整原生 YAML 字符串，UTF-8 编码不超过 256 KiB。OTLP receiver 协议须与选定的 protocols 一致；Trace pipeline 可引用平台注入的 otlp_grpc/arms exporter。</p>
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
         * <p>是否仅执行管控预检。true 只返回预检结果，不创建或更新实例；false 受理实际变更，默认 false。</p>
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
         * <p>并发校验的实例修订号。先调用 GetManagedCollector 取得 collector.revision，再将该值原样传入；修订不匹配时本次修改不会受理。</p>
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
         * <p>已开启的 OTLP 接收协议集合，可包含 grpc 和 http，分别对应 4317、4318 端口。</p>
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
         * <p>是否恢复上一版运行配置。true 时不与 collectorVersion、configYaml、protocols 或 tlsSecretRef 的新值同时提交；默认 false。</p>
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
         * <p>Collector 自监控日志和指标向客户 SLS Project 投递的配置或结果。</p>
         */
        public Builder telemetry(Telemetry telemetry) {
            this.putBodyParameter("telemetry", telemetry);
            this.telemetry = telemetry;
            return this;
        }

        /**
         * <p>已授权的 OTLP 接收端双向 TLS 凭证引用名称。使用平台可解析的引用，不在本参数中提交证书或私钥正文。</p>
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
             * <p>是否向指定客户 SLS Project 投递 Collector 自监控日志和指标。true 表示开启，false 表示关闭。</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder enabled(Boolean enabled) {
                this.enabled = enabled;
                return this;
            }

            /**
             * <p>客户自监控日志和指标的目标 SLS Project 名称。开启投递时使用当前账号下已存在、已授权的 Project。</p>
             * 
             * <strong>example:</strong>
             * <p>collector-telemetry-example</p>
             */
            public Builder project(String project) {
                this.project = project;
                return this;
            }

            /**
             * <p>自监控目标 SLS Project 所在的地域 ID；应与指定 Project 的实际地域一致。</p>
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
