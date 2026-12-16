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
 * {@link GetMcpServerResponseBody} extends {@link TeaModel}
 *
 * <p>GetMcpServerResponseBody</p>
 */
public class GetMcpServerResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("data")
    private Data data;

    @com.aliyun.core.annotation.NameInMap("message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    private GetMcpServerResponseBody(Builder builder) {
        this.code = builder.code;
        this.data = builder.data;
        this.message = builder.message;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetMcpServerResponseBody create() {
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

        private Builder(GetMcpServerResponseBody model) {
            this.code = model.code;
            this.data = model.data;
            this.message = model.message;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The response code.</p>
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
         * <p>Success</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>Id of the request</p>
         * 
         * <strong>example:</strong>
         * <p>2A6E90D5-A711-54F4-A489-E33C2021EDDF</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public GetMcpServerResponseBody build() {
            return new GetMcpServerResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetMcpServerResponseBody} extends {@link TeaModel}
     *
     * <p>GetMcpServerResponseBody</p>
     */
    public static class AssembledSources extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("mcpServerId")
        private String mcpServerId;

        @com.aliyun.core.annotation.NameInMap("mcpServerName")
        private String mcpServerName;

        @com.aliyun.core.annotation.NameInMap("tools")
        private java.util.List<String> tools;

        private AssembledSources(Builder builder) {
            this.mcpServerId = builder.mcpServerId;
            this.mcpServerName = builder.mcpServerName;
            this.tools = builder.tools;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static AssembledSources create() {
            return builder().build();
        }

        /**
         * @return mcpServerId
         */
        public String getMcpServerId() {
            return this.mcpServerId;
        }

        /**
         * @return mcpServerName
         */
        public String getMcpServerName() {
            return this.mcpServerName;
        }

        /**
         * @return tools
         */
        public java.util.List<String> getTools() {
            return this.tools;
        }

        public static final class Builder {
            private String mcpServerId; 
            private String mcpServerName; 
            private java.util.List<String> tools; 

            private Builder() {
            } 

            private Builder(AssembledSources model) {
                this.mcpServerId = model.mcpServerId;
                this.mcpServerName = model.mcpServerName;
                this.tools = model.tools;
            } 

            /**
             * <p>MCP Server ID</p>
             * 
             * <strong>example:</strong>
             * <p>mcp-xdafeafzz</p>
             */
            public Builder mcpServerId(String mcpServerId) {
                this.mcpServerId = mcpServerId;
                return this;
            }

            /**
             * <p>The name of the MCP server.</p>
             * 
             * <strong>example:</strong>
             * <p>test-mcp</p>
             */
            public Builder mcpServerName(String mcpServerName) {
                this.mcpServerName = mcpServerName;
                return this;
            }

            /**
             * <p>The list of MCP tools.</p>
             */
            public Builder tools(java.util.List<String> tools) {
                this.tools = tools;
                return this;
            }

            public AssembledSources build() {
                return new AssembledSources(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetMcpServerResponseBody} extends {@link TeaModel}
     *
     * <p>GetMcpServerResponseBody</p>
     */
    public static class DomainInfos extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("domainId")
        private String domainId;

        @com.aliyun.core.annotation.NameInMap("name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("protocol")
        private String protocol;

        private DomainInfos(Builder builder) {
            this.domainId = builder.domainId;
            this.name = builder.name;
            this.protocol = builder.protocol;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static DomainInfos create() {
            return builder().build();
        }

        /**
         * @return domainId
         */
        public String getDomainId() {
            return this.domainId;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return protocol
         */
        public String getProtocol() {
            return this.protocol;
        }

        public static final class Builder {
            private String domainId; 
            private String name; 
            private String protocol; 

            private Builder() {
            } 

            private Builder(DomainInfos model) {
                this.domainId = model.domainId;
                this.name = model.name;
                this.protocol = model.protocol;
            } 

            /**
             * <p>The domain name ID.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="http://www.abc.com">www.abc.com</a></p>
             */
            public Builder domainId(String domainId) {
                this.domainId = domainId;
                return this;
            }

            /**
             * <p>The domain name.</p>
             * 
             * <strong>example:</strong>
             * <p>verifyicket</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The protocol.</p>
             * 
             * <strong>example:</strong>
             * <p>HTTP,HTTPS</p>
             */
            public Builder protocol(String protocol) {
                this.protocol = protocol;
                return this;
            }

            public DomainInfos build() {
                return new DomainInfos(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetMcpServerResponseBody} extends {@link TeaModel}
     *
     * <p>GetMcpServerResponseBody</p>
     */
    public static class Services extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("port")
        private Integer port;

        @com.aliyun.core.annotation.NameInMap("protocol")
        private String protocol;

        @com.aliyun.core.annotation.NameInMap("serviceId")
        private String serviceId;

        @com.aliyun.core.annotation.NameInMap("version")
        private String version;

        @com.aliyun.core.annotation.NameInMap("weight")
        private Integer weight;

        private Services(Builder builder) {
            this.port = builder.port;
            this.protocol = builder.protocol;
            this.serviceId = builder.serviceId;
            this.version = builder.version;
            this.weight = builder.weight;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Services create() {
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

        /**
         * @return serviceId
         */
        public String getServiceId() {
            return this.serviceId;
        }

        /**
         * @return version
         */
        public String getVersion() {
            return this.version;
        }

        /**
         * @return weight
         */
        public Integer getWeight() {
            return this.weight;
        }

        public static final class Builder {
            private Integer port; 
            private String protocol; 
            private String serviceId; 
            private String version; 
            private Integer weight; 

            private Builder() {
            } 

            private Builder(Services model) {
                this.port = model.port;
                this.protocol = model.protocol;
                this.serviceId = model.serviceId;
                this.version = model.version;
                this.weight = model.weight;
            } 

            /**
             * <p>The service port.</p>
             * 
             * <strong>example:</strong>
             * <p>8080</p>
             */
            public Builder port(Integer port) {
                this.port = port;
                return this;
            }

            /**
             * <p>The service protocol.</p>
             * 
             * <strong>example:</strong>
             * <p>HTTP</p>
             */
            public Builder protocol(String protocol) {
                this.protocol = protocol;
                return this;
            }

            /**
             * <p>The ID of the service.</p>
             * 
             * <strong>example:</strong>
             * <p>svc-xxx</p>
             */
            public Builder serviceId(String serviceId) {
                this.serviceId = serviceId;
                return this;
            }

            /**
             * <p>The service version.</p>
             * 
             * <strong>example:</strong>
             * <p>v2.0.0</p>
             */
            public Builder version(String version) {
                this.version = version;
                return this;
            }

            /**
             * <p>The service weight.</p>
             * 
             * <strong>example:</strong>
             * <p>100</p>
             */
            public Builder weight(Integer weight) {
                this.weight = weight;
                return this;
            }

            public Services build() {
                return new Services(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetMcpServerResponseBody} extends {@link TeaModel}
     *
     * <p>GetMcpServerResponseBody</p>
     */
    public static class BackendConfig extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("scene")
        private String scene;

        @com.aliyun.core.annotation.NameInMap("services")
        private java.util.List<Services> services;

        private BackendConfig(Builder builder) {
            this.scene = builder.scene;
            this.services = builder.services;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static BackendConfig create() {
            return builder().build();
        }

        /**
         * @return scene
         */
        public String getScene() {
            return this.scene;
        }

        /**
         * @return services
         */
        public java.util.List<Services> getServices() {
            return this.services;
        }

        public static final class Builder {
            private String scene; 
            private java.util.List<Services> services; 

            private Builder() {
            } 

            private Builder(BackendConfig model) {
                this.scene = model.scene;
                this.services = model.services;
            } 

            /**
             * <p>The backend scenario.</p>
             * 
             * <strong>example:</strong>
             * <p>SingleService</p>
             */
            public Builder scene(String scene) {
                this.scene = scene;
                return this;
            }

            /**
             * <p>The list of service configurations.</p>
             */
            public Builder services(java.util.List<Services> services) {
                this.services = services;
                return this;
            }

            public BackendConfig build() {
                return new BackendConfig(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetMcpServerResponseBody} extends {@link TeaModel}
     *
     * <p>GetMcpServerResponseBody</p>
     */
    public static class GrayMcpServerConfigs extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("backendConfig")
        private BackendConfig backendConfig;

        @com.aliyun.core.annotation.NameInMap("match")
        private HttpRouteMatch match;

        @com.aliyun.core.annotation.NameInMap("routeId")
        private String routeId;

        private GrayMcpServerConfigs(Builder builder) {
            this.backendConfig = builder.backendConfig;
            this.match = builder.match;
            this.routeId = builder.routeId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static GrayMcpServerConfigs create() {
            return builder().build();
        }

        /**
         * @return backendConfig
         */
        public BackendConfig getBackendConfig() {
            return this.backendConfig;
        }

        /**
         * @return match
         */
        public HttpRouteMatch getMatch() {
            return this.match;
        }

        /**
         * @return routeId
         */
        public String getRouteId() {
            return this.routeId;
        }

        public static final class Builder {
            private BackendConfig backendConfig; 
            private HttpRouteMatch match; 
            private String routeId; 

            private Builder() {
            } 

            private Builder(GrayMcpServerConfigs model) {
                this.backendConfig = model.backendConfig;
                this.match = model.match;
                this.routeId = model.routeId;
            } 

            /**
             * <p>The backend configuration of the canary release route.</p>
             */
            public Builder backendConfig(BackendConfig backendConfig) {
                this.backendConfig = backendConfig;
                return this;
            }

            /**
             * <p>The match rules of the canary release route.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;change_order_revision&quot;:&quot;3.686.0_fc-sz-futian.1662568293908382_faas-eerouter&quot;}</p>
             */
            public Builder match(HttpRouteMatch match) {
                this.match = match;
                return this;
            }

            /**
             * <p>The ID of the canary release route.</p>
             * 
             * <strong>example:</strong>
             * <p>gray-route-xxx</p>
             */
            public Builder routeId(String routeId) {
                this.routeId = routeId;
                return this;
            }

            public GrayMcpServerConfigs build() {
                return new GrayMcpServerConfigs(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetMcpServerResponseBody} extends {@link TeaModel}
     *
     * <p>GetMcpServerResponseBody</p>
     */
    public static class NacosMcpSyncInfo extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("importInstanceId")
        private String importInstanceId;

        @com.aliyun.core.annotation.NameInMap("importMcpServerId")
        private String importMcpServerId;

        @com.aliyun.core.annotation.NameInMap("importNamespace")
        private String importNamespace;

        private NacosMcpSyncInfo(Builder builder) {
            this.importInstanceId = builder.importInstanceId;
            this.importMcpServerId = builder.importMcpServerId;
            this.importNamespace = builder.importNamespace;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static NacosMcpSyncInfo create() {
            return builder().build();
        }

        /**
         * @return importInstanceId
         */
        public String getImportInstanceId() {
            return this.importInstanceId;
        }

        /**
         * @return importMcpServerId
         */
        public String getImportMcpServerId() {
            return this.importMcpServerId;
        }

        /**
         * @return importNamespace
         */
        public String getImportNamespace() {
            return this.importNamespace;
        }

        public static final class Builder {
            private String importInstanceId; 
            private String importMcpServerId; 
            private String importNamespace; 

            private Builder() {
            } 

            private Builder(NacosMcpSyncInfo model) {
                this.importInstanceId = model.importInstanceId;
                this.importMcpServerId = model.importMcpServerId;
                this.importNamespace = model.importNamespace;
            } 

            /**
             * <p>The Nacos instance.</p>
             * 
             * <strong>example:</strong>
             * <p>mse-xxxxx</p>
             */
            public Builder importInstanceId(String importInstanceId) {
                this.importInstanceId = importInstanceId;
                return this;
            }

            /**
             * <p>The ID of the synchronized MCP server.</p>
             * 
             * <strong>example:</strong>
             * <p>test-mcp</p>
             */
            public Builder importMcpServerId(String importMcpServerId) {
                this.importMcpServerId = importMcpServerId;
                return this;
            }

            /**
             * <p>The Nacos namespace.</p>
             * 
             * <strong>example:</strong>
             * <p>test-ns</p>
             */
            public Builder importNamespace(String importNamespace) {
                this.importNamespace = importNamespace;
                return this;
            }

            public NacosMcpSyncInfo build() {
                return new NacosMcpSyncInfo(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetMcpServerResponseBody} extends {@link TeaModel}
     *
     * <p>GetMcpServerResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("apiId")
        private String apiId;

        @com.aliyun.core.annotation.NameInMap("assembledSources")
        private java.util.List<AssembledSources> assembledSources;

        @com.aliyun.core.annotation.NameInMap("backend")
        private Backend backend;

        @com.aliyun.core.annotation.NameInMap("createFromType")
        private String createFromType;

        @com.aliyun.core.annotation.NameInMap("deployStatus")
        private String deployStatus;

        @com.aliyun.core.annotation.NameInMap("description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("domainIds")
        private java.util.List<String> domainIds;

        @com.aliyun.core.annotation.NameInMap("domainInfos")
        private java.util.List<DomainInfos> domainInfos;

        @com.aliyun.core.annotation.NameInMap("environmentId")
        private String environmentId;

        @com.aliyun.core.annotation.NameInMap("exposedUriPath")
        private String exposedUriPath;

        @com.aliyun.core.annotation.NameInMap("gatewayId")
        private String gatewayId;

        @com.aliyun.core.annotation.NameInMap("grayMcpServerConfigs")
        private java.util.List<GrayMcpServerConfigs> grayMcpServerConfigs;

        @com.aliyun.core.annotation.NameInMap("instructions")
        private String instructions;

        @com.aliyun.core.annotation.NameInMap("match")
        private HttpRouteMatch match;

        @com.aliyun.core.annotation.NameInMap("mcpServerConfig")
        private String mcpServerConfig;

        @com.aliyun.core.annotation.NameInMap("mcpServerConfigPluginAttachmentId")
        private String mcpServerConfigPluginAttachmentId;

        @com.aliyun.core.annotation.NameInMap("mcpServerId")
        private String mcpServerId;

        @com.aliyun.core.annotation.NameInMap("mcpServerPath")
        private String mcpServerPath;

        @com.aliyun.core.annotation.NameInMap("mcpStatisticsEnable")
        private Boolean mcpStatisticsEnable;

        @com.aliyun.core.annotation.NameInMap("nacosMcpSyncInfo")
        private NacosMcpSyncInfo nacosMcpSyncInfo;

        @com.aliyun.core.annotation.NameInMap("name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("protocol")
        private String protocol;

        @com.aliyun.core.annotation.NameInMap("routeId")
        private String routeId;

        @com.aliyun.core.annotation.NameInMap("type")
        private String type;

        private Data(Builder builder) {
            this.apiId = builder.apiId;
            this.assembledSources = builder.assembledSources;
            this.backend = builder.backend;
            this.createFromType = builder.createFromType;
            this.deployStatus = builder.deployStatus;
            this.description = builder.description;
            this.domainIds = builder.domainIds;
            this.domainInfos = builder.domainInfos;
            this.environmentId = builder.environmentId;
            this.exposedUriPath = builder.exposedUriPath;
            this.gatewayId = builder.gatewayId;
            this.grayMcpServerConfigs = builder.grayMcpServerConfigs;
            this.instructions = builder.instructions;
            this.match = builder.match;
            this.mcpServerConfig = builder.mcpServerConfig;
            this.mcpServerConfigPluginAttachmentId = builder.mcpServerConfigPluginAttachmentId;
            this.mcpServerId = builder.mcpServerId;
            this.mcpServerPath = builder.mcpServerPath;
            this.mcpStatisticsEnable = builder.mcpStatisticsEnable;
            this.nacosMcpSyncInfo = builder.nacosMcpSyncInfo;
            this.name = builder.name;
            this.protocol = builder.protocol;
            this.routeId = builder.routeId;
            this.type = builder.type;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return apiId
         */
        public String getApiId() {
            return this.apiId;
        }

        /**
         * @return assembledSources
         */
        public java.util.List<AssembledSources> getAssembledSources() {
            return this.assembledSources;
        }

        /**
         * @return backend
         */
        public Backend getBackend() {
            return this.backend;
        }

        /**
         * @return createFromType
         */
        public String getCreateFromType() {
            return this.createFromType;
        }

        /**
         * @return deployStatus
         */
        public String getDeployStatus() {
            return this.deployStatus;
        }

        /**
         * @return description
         */
        public String getDescription() {
            return this.description;
        }

        /**
         * @return domainIds
         */
        public java.util.List<String> getDomainIds() {
            return this.domainIds;
        }

        /**
         * @return domainInfos
         */
        public java.util.List<DomainInfos> getDomainInfos() {
            return this.domainInfos;
        }

        /**
         * @return environmentId
         */
        public String getEnvironmentId() {
            return this.environmentId;
        }

        /**
         * @return exposedUriPath
         */
        public String getExposedUriPath() {
            return this.exposedUriPath;
        }

        /**
         * @return gatewayId
         */
        public String getGatewayId() {
            return this.gatewayId;
        }

        /**
         * @return grayMcpServerConfigs
         */
        public java.util.List<GrayMcpServerConfigs> getGrayMcpServerConfigs() {
            return this.grayMcpServerConfigs;
        }

        /**
         * @return instructions
         */
        public String getInstructions() {
            return this.instructions;
        }

        /**
         * @return match
         */
        public HttpRouteMatch getMatch() {
            return this.match;
        }

        /**
         * @return mcpServerConfig
         */
        public String getMcpServerConfig() {
            return this.mcpServerConfig;
        }

        /**
         * @return mcpServerConfigPluginAttachmentId
         */
        public String getMcpServerConfigPluginAttachmentId() {
            return this.mcpServerConfigPluginAttachmentId;
        }

        /**
         * @return mcpServerId
         */
        public String getMcpServerId() {
            return this.mcpServerId;
        }

        /**
         * @return mcpServerPath
         */
        public String getMcpServerPath() {
            return this.mcpServerPath;
        }

        /**
         * @return mcpStatisticsEnable
         */
        public Boolean getMcpStatisticsEnable() {
            return this.mcpStatisticsEnable;
        }

        /**
         * @return nacosMcpSyncInfo
         */
        public NacosMcpSyncInfo getNacosMcpSyncInfo() {
            return this.nacosMcpSyncInfo;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return protocol
         */
        public String getProtocol() {
            return this.protocol;
        }

        /**
         * @return routeId
         */
        public String getRouteId() {
            return this.routeId;
        }

        /**
         * @return type
         */
        public String getType() {
            return this.type;
        }

        public static final class Builder {
            private String apiId; 
            private java.util.List<AssembledSources> assembledSources; 
            private Backend backend; 
            private String createFromType; 
            private String deployStatus; 
            private String description; 
            private java.util.List<String> domainIds; 
            private java.util.List<DomainInfos> domainInfos; 
            private String environmentId; 
            private String exposedUriPath; 
            private String gatewayId; 
            private java.util.List<GrayMcpServerConfigs> grayMcpServerConfigs; 
            private String instructions; 
            private HttpRouteMatch match; 
            private String mcpServerConfig; 
            private String mcpServerConfigPluginAttachmentId; 
            private String mcpServerId; 
            private String mcpServerPath; 
            private Boolean mcpStatisticsEnable; 
            private NacosMcpSyncInfo nacosMcpSyncInfo; 
            private String name; 
            private String protocol; 
            private String routeId; 
            private String type; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.apiId = model.apiId;
                this.assembledSources = model.assembledSources;
                this.backend = model.backend;
                this.createFromType = model.createFromType;
                this.deployStatus = model.deployStatus;
                this.description = model.description;
                this.domainIds = model.domainIds;
                this.domainInfos = model.domainInfos;
                this.environmentId = model.environmentId;
                this.exposedUriPath = model.exposedUriPath;
                this.gatewayId = model.gatewayId;
                this.grayMcpServerConfigs = model.grayMcpServerConfigs;
                this.instructions = model.instructions;
                this.match = model.match;
                this.mcpServerConfig = model.mcpServerConfig;
                this.mcpServerConfigPluginAttachmentId = model.mcpServerConfigPluginAttachmentId;
                this.mcpServerId = model.mcpServerId;
                this.mcpServerPath = model.mcpServerPath;
                this.mcpStatisticsEnable = model.mcpStatisticsEnable;
                this.nacosMcpSyncInfo = model.nacosMcpSyncInfo;
                this.name = model.name;
                this.protocol = model.protocol;
                this.routeId = model.routeId;
                this.type = model.type;
            } 

            /**
             * <p>The API ID.</p>
             * 
             * <strong>example:</strong>
             * <p>api-xxx</p>
             */
            public Builder apiId(String apiId) {
                this.apiId = apiId;
                return this;
            }

            /**
             * <p>The list of assembly sources. This parameter is required when type is set to AssemblyMCP.</p>
             */
            public Builder assembledSources(java.util.List<AssembledSources> assembledSources) {
                this.assembledSources = assembledSources;
                return this;
            }

            /**
             * <p>The backend service of the route.</p>
             */
            public Builder backend(Backend backend) {
                this.backend = backend;
                return this;
            }

            /**
             * <p>The creation source type. Valid values:</p>
             * <ul>
             * <li>ApiGatewayHttpToMCP: Gateway-hosted HTTP-to-MCP.</li>
             * <li>ApiGatewayMcpHosting: Gateway-hosted direct MCP proxy.</li>
             * <li>ApiGatewayAssembly: Gateway MCP assembly.</li>
             * <li>NacosHttpToMCP: Gateway-hosted Nacos-synchronized HTTP-to-MCP.</li>
             * <li>NacosMcpHosting: Gateway-hosted Nacos-synchronized direct MCP proxy.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>ApiGatewayHttpToMCP</p>
             */
            public Builder createFromType(String createFromType) {
                this.createFromType = createFromType;
                return this;
            }

            /**
             * <p>The publish status of the API in the current environment.</p>
             * 
             * <strong>example:</strong>
             * <p>Deployed</p>
             */
            public Builder deployStatus(String deployStatus) {
                this.deployStatus = deployStatus;
                return this;
            }

            /**
             * <p>The description.</p>
             * 
             * <strong>example:</strong>
             * <p>MCP server dedicated for testing</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>The list of domain name IDs.</p>
             */
            public Builder domainIds(java.util.List<String> domainIds) {
                this.domainIds = domainIds;
                return this;
            }

            /**
             * <p>The list of domain name information.</p>
             */
            public Builder domainInfos(java.util.List<DomainInfos> domainInfos) {
                this.domainInfos = domainInfos;
                return this;
            }

            /**
             * <p>The ID of the environment.</p>
             * 
             * <strong>example:</strong>
             * <p>env-cq7l5s5lhtgi6qasrdc0</p>
             */
            public Builder environmentId(String environmentId) {
                this.environmentId = environmentId;
                return this;
            }

            /**
             * <p>The exposed URI path. This parameter is required when protocol is set to SSE or StreamableHTTP and type is set to RealMCP.</p>
             * 
             * <strong>example:</strong>
             * <p>/sse</p>
             */
            public Builder exposedUriPath(String exposedUriPath) {
                this.exposedUriPath = exposedUriPath;
                return this;
            }

            /**
             * <p>The instance ID of the gateway.</p>
             * 
             * <strong>example:</strong>
             * <p>gw-cq2vundlhtg***</p>
             */
            public Builder gatewayId(String gatewayId) {
                this.gatewayId = gatewayId;
                return this;
            }

            /**
             * <p>The canary release route configurations.</p>
             */
            public Builder grayMcpServerConfigs(java.util.List<GrayMcpServerConfigs> grayMcpServerConfigs) {
                this.grayMcpServerConfigs = grayMcpServerConfigs;
                return this;
            }

            /**
             * <p>The MCP service instructions.</p>
             * 
             * <strong>example:</strong>
             * <p>Used to query order status. An order number is required for the query</p>
             */
            public Builder instructions(String instructions) {
                this.instructions = instructions;
                return this;
            }

            /**
             * <p>The match rules for the route.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;product_code&quot;:&quot;apigw&quot;}</p>
             */
            public Builder match(HttpRouteMatch match) {
                this.match = match;
                return this;
            }

            /**
             * <p>The HTTP-to-MCP configuration.</p>
             * 
             * <strong>example:</strong>
             * <p>Base64-encoded MCP server configuration</p>
             */
            public Builder mcpServerConfig(String mcpServerConfig) {
                this.mcpServerConfig = mcpServerConfig;
                return this;
            }

            /**
             * <p>The attachment ID of the MCP server plug-in configuration.</p>
             * 
             * <strong>example:</strong>
             * <p>pa-adfaefwaef</p>
             */
            public Builder mcpServerConfigPluginAttachmentId(String mcpServerConfigPluginAttachmentId) {
                this.mcpServerConfigPluginAttachmentId = mcpServerConfigPluginAttachmentId;
                return this;
            }

            /**
             * <p>MCP Server ID</p>
             * 
             * <strong>example:</strong>
             * <p>mcp-adfefz24afg</p>
             */
            public Builder mcpServerId(String mcpServerId) {
                this.mcpServerId = mcpServerId;
                return this;
            }

            /**
             * <p>The access path of the MCP server provided by the gateway.</p>
             * 
             * <strong>example:</strong>
             * <p>/mcp-servers/test-mcp</p>
             */
            public Builder mcpServerPath(String mcpServerPath) {
                this.mcpServerPath = mcpServerPath;
                return this;
            }

            /**
             * <p>Specifies whether MCP observability is enabled. Default value: false.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder mcpStatisticsEnable(Boolean mcpStatisticsEnable) {
                this.mcpStatisticsEnable = mcpStatisticsEnable;
                return this;
            }

            /**
             * <p>The information about the Nacos-synchronized managed MCP.</p>
             */
            public Builder nacosMcpSyncInfo(NacosMcpSyncInfo nacosMcpSyncInfo) {
                this.nacosMcpSyncInfo = nacosMcpSyncInfo;
                return this;
            }

            /**
             * <p>The name of the MCP server.</p>
             * 
             * <strong>example:</strong>
             * <p>test-mcp</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The service protocol.</p>
             * 
             * <strong>example:</strong>
             * <p>HTTP</p>
             */
            public Builder protocol(String protocol) {
                this.protocol = protocol;
                return this;
            }

            /**
             * <p>The ID of the route.</p>
             * 
             * <strong>example:</strong>
             * <p>hr-cr82undlhtgrlej***</p>
             */
            public Builder routeId(String routeId) {
                this.routeId = routeId;
                return this;
            }

            /**
             * <p>The type of the MCP server.</p>
             * 
             * <strong>example:</strong>
             * <p>RealMCP</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
