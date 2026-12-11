// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.starops20260428.models;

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
 * {@link ListSatelliteExtensionsResponseBody} extends {@link TeaModel}
 *
 * <p>ListSatelliteExtensionsResponseBody</p>
 */
public class ListSatelliteExtensionsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("appliedConfigRevision")
    private Long appliedConfigRevision;

    @com.aliyun.core.annotation.NameInMap("configRevision")
    private Long configRevision;

    @com.aliyun.core.annotation.NameInMap("extensions")
    private java.util.List<Extensions> extensions;

    @com.aliyun.core.annotation.NameInMap("machineId")
    private String machineId;

    @com.aliyun.core.annotation.NameInMap("machinePresence")
    private String machinePresence;

    @com.aliyun.core.annotation.NameInMap("reportedAt")
    private String reportedAt;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("syncStatus")
    private String syncStatus;

    private ListSatelliteExtensionsResponseBody(Builder builder) {
        this.appliedConfigRevision = builder.appliedConfigRevision;
        this.configRevision = builder.configRevision;
        this.extensions = builder.extensions;
        this.machineId = builder.machineId;
        this.machinePresence = builder.machinePresence;
        this.reportedAt = builder.reportedAt;
        this.requestId = builder.requestId;
        this.syncStatus = builder.syncStatus;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListSatelliteExtensionsResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return appliedConfigRevision
     */
    public Long getAppliedConfigRevision() {
        return this.appliedConfigRevision;
    }

    /**
     * @return configRevision
     */
    public Long getConfigRevision() {
        return this.configRevision;
    }

    /**
     * @return extensions
     */
    public java.util.List<Extensions> getExtensions() {
        return this.extensions;
    }

    /**
     * @return machineId
     */
    public String getMachineId() {
        return this.machineId;
    }

    /**
     * @return machinePresence
     */
    public String getMachinePresence() {
        return this.machinePresence;
    }

    /**
     * @return reportedAt
     */
    public String getReportedAt() {
        return this.reportedAt;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return syncStatus
     */
    public String getSyncStatus() {
        return this.syncStatus;
    }

    public static final class Builder {
        private Long appliedConfigRevision; 
        private Long configRevision; 
        private java.util.List<Extensions> extensions; 
        private String machineId; 
        private String machinePresence; 
        private String reportedAt; 
        private String requestId; 
        private String syncStatus; 

        private Builder() {
        } 

        private Builder(ListSatelliteExtensionsResponseBody model) {
            this.appliedConfigRevision = model.appliedConfigRevision;
            this.configRevision = model.configRevision;
            this.extensions = model.extensions;
            this.machineId = model.machineId;
            this.machinePresence = model.machinePresence;
            this.reportedAt = model.reportedAt;
            this.requestId = model.requestId;
            this.syncStatus = model.syncStatus;
        } 

        /**
         * <p>The latest applied configuration version reported by the machine. The value is 0 if no report is received.</p>
         * 
         * <strong>example:</strong>
         * <p>6</p>
         */
        public Builder appliedConfigRevision(Long appliedConfigRevision) {
            this.appliedConfigRevision = appliedConfigRevision;
            return this;
        }

        /**
         * <p>The current extension configuration version of the environment agent. The version increases when any extension is created, updated, deleted, or rechecked.</p>
         * 
         * <strong>example:</strong>
         * <p>7</p>
         */
        public Builder configRevision(Long configRevision) {
            this.configRevision = configRevision;
            return this;
        }

        /**
         * <p>All extensions under the environment agent, sorted by extensionName. Each environment agent supports up to 16 extensions.</p>
         */
        public Builder extensions(java.util.List<Extensions> extensions) {
            this.extensions = extensions;
            return this;
        }

        /**
         * <p>The ID of the currently bound machine. The value is an empty string if no machine is bound.</p>
         * 
         * <strong>example:</strong>
         * <p>c-0123456789abcdef</p>
         */
        public Builder machineId(String machineId) {
            this.machineId = machineId;
            return this;
        }

        /**
         * <p>Indicates whether the currently bound machine is online. Valid values:</p>
         * <ul>
         * <li>ONLINE: The machine is online.</li>
         * <li>OFFLINE: The machine is offline.</li>
         * <li>UNKNOWN: The status is unknown. This value is returned when no machine is bound or the online status is temporarily unavailable. The machine may be offline even if the syncStatus is SYNCED. Refer to this field for confirmation.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>ONLINE</p>
         */
        public Builder machinePresence(String machinePresence) {
            this.machinePresence = machinePresence;
            return this;
        }

        /**
         * <p>The time when the machine last reported the extension status. The time is in ISO 8601 format (UTC) and accurate to seconds. The value is an empty string if no report is received.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-10-13T08:05:00Z</p>
         */
        public Builder reportedAt(String reportedAt) {
            this.reportedAt = reportedAt;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>0E5B3C2A-1D4F-4A6B-8C9D-7E1F2A3B4C5D</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The configuration synchronization status. Valid values:</p>
         * <ul>
         * <li>SYNCED: The machine has applied the current configuration.</li>
         * <li>PENDING: The configuration is waiting to be applied by the machine.</li>
         * <li>OFFLINE: The machine is offline.</li>
         * <li>NO_MACHINE: No machine is bound.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>PENDING</p>
         */
        public Builder syncStatus(String syncStatus) {
            this.syncStatus = syncStatus;
            return this;
        }

        public ListSatelliteExtensionsResponseBody build() {
            return new ListSatelliteExtensionsResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListSatelliteExtensionsResponseBody} extends {@link TeaModel}
     *
     * <p>ListSatelliteExtensionsResponseBody</p>
     */
    public static class Auth extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("keyInfo")
        private java.util.Map<String, String> keyInfo;

        @com.aliyun.core.annotation.NameInMap("type")
        private String type;

        private Auth(Builder builder) {
            this.keyInfo = builder.keyInfo;
            this.type = builder.type;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Auth create() {
            return builder().build();
        }

        /**
         * @return keyInfo
         */
        public java.util.Map<String, String> getKeyInfo() {
            return this.keyInfo;
        }

        /**
         * @return type
         */
        public String getType() {
            return this.type;
        }

        public static final class Builder {
            private java.util.Map<String, String> keyInfo; 
            private String type; 

            private Builder() {
            } 

            private Builder(Auth model) {
                this.keyInfo = model.keyInfo;
                this.type = model.type;
            } 

            /**
             * <p>The authentication information. The saved credentials are returned as-is.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;token&quot;:&quot;example-token&quot;}</p>
             */
            public Builder keyInfo(java.util.Map<String, String> keyInfo) {
                this.keyInfo = keyInfo;
                return this;
            }

            /**
             * <p>The authentication method. Valid values:</p>
             * <ul>
             * <li>bearer: Bearer authentication.</li>
             * <li>basic: Basic authentication.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>bearer</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            public Auth build() {
                return new Auth(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListSatelliteExtensionsResponseBody} extends {@link TeaModel}
     *
     * <p>ListSatelliteExtensionsResponseBody</p>
     */
    public static class Mcp extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("auth")
        private Auth auth;

        @com.aliyun.core.annotation.NameInMap("headers")
        private java.util.Map<String, String> headers;

        @com.aliyun.core.annotation.NameInMap("url")
        private String url;

        private Mcp(Builder builder) {
            this.auth = builder.auth;
            this.headers = builder.headers;
            this.url = builder.url;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Mcp create() {
            return builder().build();
        }

        /**
         * @return auth
         */
        public Auth getAuth() {
            return this.auth;
        }

        /**
         * @return headers
         */
        public java.util.Map<String, String> getHeaders() {
            return this.headers;
        }

        /**
         * @return url
         */
        public String getUrl() {
            return this.url;
        }

        public static final class Builder {
            private Auth auth; 
            private java.util.Map<String, String> headers; 
            private String url; 

            private Builder() {
            } 

            private Builder(Mcp model) {
                this.auth = model.auth;
                this.headers = model.headers;
                this.url = model.url;
            } 

            /**
             * <p>The authentication configuration for accessing the MCP server.</p>
             */
            public Builder auth(Auth auth) {
                this.auth = auth;
                return this;
            }

            /**
             * <p>The additional request headers added when connecting to the MCP server. The key is the request header name.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;X-Custom-Header&quot;:&quot;example-value&quot;}</p>
             */
            public Builder headers(java.util.Map<String, String> headers) {
                this.headers = headers;
                return this;
            }

            /**
             * <p>The URL of the MCP server.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="https://mcp.example.com/mcp">https://mcp.example.com/mcp</a></p>
             */
            public Builder url(String url) {
                this.url = url;
                return this;
            }

            public Mcp build() {
                return new Mcp(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListSatelliteExtensionsResponseBody} extends {@link TeaModel}
     *
     * <p>ListSatelliteExtensionsResponseBody</p>
     */
    public static class ServerInfo extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("version")
        private String version;

        private ServerInfo(Builder builder) {
            this.name = builder.name;
            this.version = builder.version;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ServerInfo create() {
            return builder().build();
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return version
         */
        public String getVersion() {
            return this.version;
        }

        public static final class Builder {
            private String name; 
            private String version; 

            private Builder() {
            } 

            private Builder(ServerInfo model) {
                this.name = model.name;
                this.version = model.version;
            } 

            /**
             * <p>The name of the MCP server.</p>
             * 
             * <strong>example:</strong>
             * <p>jira-mcp</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The version of the MCP server.</p>
             * 
             * <strong>example:</strong>
             * <p>1.2.0</p>
             */
            public Builder version(String version) {
                this.version = version;
                return this;
            }

            public ServerInfo build() {
                return new ServerInfo(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListSatelliteExtensionsResponseBody} extends {@link TeaModel}
     *
     * <p>ListSatelliteExtensionsResponseBody</p>
     */
    public static class StateMcp extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("protocolVersion")
        private String protocolVersion;

        @com.aliyun.core.annotation.NameInMap("serverInfo")
        private ServerInfo serverInfo;

        @com.aliyun.core.annotation.NameInMap("transport")
        private String transport;

        private StateMcp(Builder builder) {
            this.protocolVersion = builder.protocolVersion;
            this.serverInfo = builder.serverInfo;
            this.transport = builder.transport;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static StateMcp create() {
            return builder().build();
        }

        /**
         * @return protocolVersion
         */
        public String getProtocolVersion() {
            return this.protocolVersion;
        }

        /**
         * @return serverInfo
         */
        public ServerInfo getServerInfo() {
            return this.serverInfo;
        }

        /**
         * @return transport
         */
        public String getTransport() {
            return this.transport;
        }

        public static final class Builder {
            private String protocolVersion; 
            private ServerInfo serverInfo; 
            private String transport; 

            private Builder() {
            } 

            private Builder(StateMcp model) {
                this.protocolVersion = model.protocolVersion;
                this.serverInfo = model.serverInfo;
                this.transport = model.transport;
            } 

            /**
             * <p>The actual MCP protocol version used.</p>
             * 
             * <strong>example:</strong>
             * <p>2025-06-18</p>
             */
            public Builder protocolVersion(String protocolVersion) {
                this.protocolVersion = protocolVersion;
                return this;
            }

            /**
             * <p>The service information self-reported by the MCP server.</p>
             */
            public Builder serverInfo(ServerInfo serverInfo) {
                this.serverInfo = serverInfo;
                return this;
            }

            /**
             * <p>The actual transport method used. Valid values:</p>
             * <ul>
             * <li>streamable-http: Streamable HTTP.</li>
             * <li>sse: Server-Sent Events.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>streamable-http</p>
             */
            public Builder transport(String transport) {
                this.transport = transport;
                return this;
            }

            public StateMcp build() {
                return new StateMcp(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListSatelliteExtensionsResponseBody} extends {@link TeaModel}
     *
     * <p>ListSatelliteExtensionsResponseBody</p>
     */
    public static class SkippedTools extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("reason")
        private String reason;

        private SkippedTools(Builder builder) {
            this.name = builder.name;
            this.reason = builder.reason;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static SkippedTools create() {
            return builder().build();
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return reason
         */
        public String getReason() {
            return this.reason;
        }

        public static final class Builder {
            private String name; 
            private String reason; 

            private Builder() {
            } 

            private Builder(SkippedTools model) {
                this.name = model.name;
                this.reason = model.reason;
            } 

            /**
             * <p>The name of the tool.</p>
             * 
             * <strong>example:</strong>
             * <p>long_export</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The reason why the tool is not provided. Valid values:</p>
             * <ul>
             * <li>TASK_REQUIRED: A task is required.</li>
             * <li>INVALID_X_MCP_HEADER: The X-MCP header is invalid.</li>
             * <li>DUPLICATE_NAME: The name is duplicated.</li>
             * <li>INVALID_NAME: The name is invalid.</li>
             * <li>TOO_LARGE: The tool is too large.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>TASK_REQUIRED</p>
             */
            public Builder reason(String reason) {
                this.reason = reason;
                return this;
            }

            public SkippedTools build() {
                return new SkippedTools(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListSatelliteExtensionsResponseBody} extends {@link TeaModel}
     *
     * <p>ListSatelliteExtensionsResponseBody</p>
     */
    public static class Tools extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("effectiveMode")
        private String effectiveMode;

        @com.aliyun.core.annotation.NameInMap("name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("toolJson")
        private String toolJson;

        private Tools(Builder builder) {
            this.effectiveMode = builder.effectiveMode;
            this.name = builder.name;
            this.toolJson = builder.toolJson;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Tools create() {
            return builder().build();
        }

        /**
         * @return effectiveMode
         */
        public String getEffectiveMode() {
            return this.effectiveMode;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return toolJson
         */
        public String getToolJson() {
            return this.toolJson;
        }

        public static final class Builder {
            private String effectiveMode; 
            private String name; 
            private String toolJson; 

            private Builder() {
            } 

            private Builder(Tools model) {
                this.effectiveMode = model.effectiveMode;
                this.name = model.name;
                this.toolJson = model.toolJson;
            } 

            /**
             * <p>The effective mode of the tool. Valid values:</p>
             * <ul>
             * <li>auto: Automatic mode.</li>
             * <li>hil: Human-in-the-loop mode.</li>
             * <li>disabled: Disabled mode.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>hil</p>
             */
            public Builder effectiveMode(String effectiveMode) {
                this.effectiveMode = effectiveMode;
                return this;
            }

            /**
             * <p>The name of the tool.</p>
             * 
             * <strong>example:</strong>
             * <p>search_issues</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The tool definition, which is the JSON text of the MCP Tool object. Numbers should be preserved as-is during parsing.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;name&quot;:&quot;search_issues&quot;,&quot;description&quot;:&quot;Search issues.&quot;,&quot;inputSchema&quot;:{&quot;type&quot;:&quot;object&quot;}}</p>
             */
            public Builder toolJson(String toolJson) {
                this.toolJson = toolJson;
                return this;
            }

            public Tools build() {
                return new Tools(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListSatelliteExtensionsResponseBody} extends {@link TeaModel}
     *
     * <p>ListSatelliteExtensionsResponseBody</p>
     */
    public static class State extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("catalogAt")
        private String catalogAt;

        @com.aliyun.core.annotation.NameInMap("errorCode")
        private String errorCode;

        @com.aliyun.core.annotation.NameInMap("errorMessage")
        private String errorMessage;

        @com.aliyun.core.annotation.NameInMap("mcp")
        private StateMcp mcp;

        @com.aliyun.core.annotation.NameInMap("skippedTools")
        private java.util.List<SkippedTools> skippedTools;

        @com.aliyun.core.annotation.NameInMap("stage")
        private String stage;

        @com.aliyun.core.annotation.NameInMap("status")
        private String status;

        @com.aliyun.core.annotation.NameInMap("tools")
        private java.util.List<Tools> tools;

        private State(Builder builder) {
            this.catalogAt = builder.catalogAt;
            this.errorCode = builder.errorCode;
            this.errorMessage = builder.errorMessage;
            this.mcp = builder.mcp;
            this.skippedTools = builder.skippedTools;
            this.stage = builder.stage;
            this.status = builder.status;
            this.tools = builder.tools;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static State create() {
            return builder().build();
        }

        /**
         * @return catalogAt
         */
        public String getCatalogAt() {
            return this.catalogAt;
        }

        /**
         * @return errorCode
         */
        public String getErrorCode() {
            return this.errorCode;
        }

        /**
         * @return errorMessage
         */
        public String getErrorMessage() {
            return this.errorMessage;
        }

        /**
         * @return mcp
         */
        public StateMcp getMcp() {
            return this.mcp;
        }

        /**
         * @return skippedTools
         */
        public java.util.List<SkippedTools> getSkippedTools() {
            return this.skippedTools;
        }

        /**
         * @return stage
         */
        public String getStage() {
            return this.stage;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        /**
         * @return tools
         */
        public java.util.List<Tools> getTools() {
            return this.tools;
        }

        public static final class Builder {
            private String catalogAt; 
            private String errorCode; 
            private String errorMessage; 
            private StateMcp mcp; 
            private java.util.List<SkippedTools> skippedTools; 
            private String stage; 
            private String status; 
            private java.util.List<Tools> tools; 

            private Builder() {
            } 

            private Builder(State model) {
                this.catalogAt = model.catalogAt;
                this.errorCode = model.errorCode;
                this.errorMessage = model.errorMessage;
                this.mcp = model.mcp;
                this.skippedTools = model.skippedTools;
                this.stage = model.stage;
                this.status = model.status;
                this.tools = model.tools;
            } 

            /**
             * <p>The time when the tool catalog was last successfully read. The time is in ISO 8601 format (UTC) and accurate to seconds. The value is an empty string if the catalog has never been successfully read.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-10-13T08:04:58Z</p>
             */
            public Builder catalogAt(String catalogAt) {
                this.catalogAt = catalogAt;
                return this;
            }

            /**
             * <p>The error code. The value is an empty string if no error occurs.</p>
             * 
             * <strong>example:</strong>
             * <p>STARTUP_TIMEOUT</p>
             */
            public Builder errorCode(String errorCode) {
                this.errorCode = errorCode;
                return this;
            }

            /**
             * <p>The error message. The message is in English, up to 2 KiB in size, and credentials are replaced with ***. Callers should not parse the content. The value is an empty string if no error occurs.</p>
             * 
             * <strong>example:</strong>
             * <p>failed to connect to the MCP server: connection refused</p>
             */
            public Builder errorMessage(String errorMessage) {
                this.errorMessage = errorMessage;
                return this;
            }

            /**
             * <p>The connection information of the MCP server. This information is for display purposes only.</p>
             */
            public Builder mcp(StateMcp mcp) {
                this.mcp = mcp;
                return this;
            }

            /**
             * <p>The skipped tools.</p>
             */
            public Builder skippedTools(java.util.List<SkippedTools> skippedTools) {
                this.skippedTools = skippedTools;
                return this;
            }

            /**
             * <p>The current stage. Valid values:</p>
             * <ul>
             * <li>CONFIG: The configuration stage.</li>
             * <li>START: The start stage.</li>
             * <li>INITIALIZE: The initialization stage.</li>
             * <li>LIST_TOOLS: The tool listing stage.
             * When the status is STARTING, this field indicates the current stage. When the status is ERROR, this field indicates the failed stage. For other statuses, the value is an empty string.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>LIST_TOOLS</p>
             */
            public Builder stage(String stage) {
                this.stage = stage;
                return this;
            }

            /**
             * <p>The running status. Valid values:</p>
             * <ul>
             * <li>STARTING: The extension is connecting.</li>
             * <li>READY: The extension is ready.</li>
             * <li>ERROR: An error occurred.</li>
             * <li>DISABLED: The extension is disabled.</li>
             * <li>UNSUPPORTED_TYPE: The machine does not support the extension type.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>READY</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * <p>The tool catalog that was last successfully read. The catalog may be outdated if the status is not READY. Refer to catalogAt for the actual time.</p>
             */
            public Builder tools(java.util.List<Tools> tools) {
                this.tools = tools;
                return this;
            }

            public State build() {
                return new State(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListSatelliteExtensionsResponseBody} extends {@link TeaModel}
     *
     * <p>ListSatelliteExtensionsResponseBody</p>
     */
    public static class ToolPolicies extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("mode")
        private String mode;

        @com.aliyun.core.annotation.NameInMap("toolName")
        private String toolName;

        private ToolPolicies(Builder builder) {
            this.mode = builder.mode;
            this.toolName = builder.toolName;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ToolPolicies create() {
            return builder().build();
        }

        /**
         * @return mode
         */
        public String getMode() {
            return this.mode;
        }

        /**
         * @return toolName
         */
        public String getToolName() {
            return this.toolName;
        }

        public static final class Builder {
            private String mode; 
            private String toolName; 

            private Builder() {
            } 

            private Builder(ToolPolicies model) {
                this.mode = model.mode;
                this.toolName = model.toolName;
            } 

            /**
             * <p>The target mode for the tool. Valid values:</p>
             * <ul>
             * <li>auto: Automatic mode.</li>
             * <li>hil: Human-in-the-loop mode.</li>
             * <li>disabled: Disabled mode.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>auto</p>
             */
            public Builder mode(String mode) {
                this.mode = mode;
                return this;
            }

            /**
             * <p>The name of the tool.</p>
             * 
             * <strong>example:</strong>
             * <p>search_issues</p>
             */
            public Builder toolName(String toolName) {
                this.toolName = toolName;
                return this;
            }

            public ToolPolicies build() {
                return new ToolPolicies(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListSatelliteExtensionsResponseBody} extends {@link TeaModel}
     *
     * <p>ListSatelliteExtensionsResponseBody</p>
     */
    public static class Extensions extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("createTime")
        private String createTime;

        @com.aliyun.core.annotation.NameInMap("defaultToolMode")
        private String defaultToolMode;

        @com.aliyun.core.annotation.NameInMap("description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("displayName")
        private String displayName;

        @com.aliyun.core.annotation.NameInMap("enabled")
        private Boolean enabled;

        @com.aliyun.core.annotation.NameInMap("extensionName")
        private String extensionName;

        @com.aliyun.core.annotation.NameInMap("mcp")
        private Mcp mcp;

        @com.aliyun.core.annotation.NameInMap("state")
        private State state;

        @com.aliyun.core.annotation.NameInMap("toolPolicies")
        private java.util.List<ToolPolicies> toolPolicies;

        @com.aliyun.core.annotation.NameInMap("type")
        private String type;

        @com.aliyun.core.annotation.NameInMap("updateTime")
        private String updateTime;

        private Extensions(Builder builder) {
            this.createTime = builder.createTime;
            this.defaultToolMode = builder.defaultToolMode;
            this.description = builder.description;
            this.displayName = builder.displayName;
            this.enabled = builder.enabled;
            this.extensionName = builder.extensionName;
            this.mcp = builder.mcp;
            this.state = builder.state;
            this.toolPolicies = builder.toolPolicies;
            this.type = builder.type;
            this.updateTime = builder.updateTime;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Extensions create() {
            return builder().build();
        }

        /**
         * @return createTime
         */
        public String getCreateTime() {
            return this.createTime;
        }

        /**
         * @return defaultToolMode
         */
        public String getDefaultToolMode() {
            return this.defaultToolMode;
        }

        /**
         * @return description
         */
        public String getDescription() {
            return this.description;
        }

        /**
         * @return displayName
         */
        public String getDisplayName() {
            return this.displayName;
        }

        /**
         * @return enabled
         */
        public Boolean getEnabled() {
            return this.enabled;
        }

        /**
         * @return extensionName
         */
        public String getExtensionName() {
            return this.extensionName;
        }

        /**
         * @return mcp
         */
        public Mcp getMcp() {
            return this.mcp;
        }

        /**
         * @return state
         */
        public State getState() {
            return this.state;
        }

        /**
         * @return toolPolicies
         */
        public java.util.List<ToolPolicies> getToolPolicies() {
            return this.toolPolicies;
        }

        /**
         * @return type
         */
        public String getType() {
            return this.type;
        }

        /**
         * @return updateTime
         */
        public String getUpdateTime() {
            return this.updateTime;
        }

        public static final class Builder {
            private String createTime; 
            private String defaultToolMode; 
            private String description; 
            private String displayName; 
            private Boolean enabled; 
            private String extensionName; 
            private Mcp mcp; 
            private State state; 
            private java.util.List<ToolPolicies> toolPolicies; 
            private String type; 
            private String updateTime; 

            private Builder() {
            } 

            private Builder(Extensions model) {
                this.createTime = model.createTime;
                this.defaultToolMode = model.defaultToolMode;
                this.description = model.description;
                this.displayName = model.displayName;
                this.enabled = model.enabled;
                this.extensionName = model.extensionName;
                this.mcp = model.mcp;
                this.state = model.state;
                this.toolPolicies = model.toolPolicies;
                this.type = model.type;
                this.updateTime = model.updateTime;
            } 

            /**
             * <p>The creation time. The time is in ISO 8601 format (UTC) and accurate to seconds.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-10-13T08:00:00Z</p>
             */
            public Builder createTime(String createTime) {
                this.createTime = createTime;
                return this;
            }

            /**
             * <p>The mode used for tools not listed in toolPolicies. Valid values:</p>
             * <ul>
             * <li>auto: Automatic mode.</li>
             * <li>hil: Human-in-the-loop mode.</li>
             * <li>disabled: Disabled mode.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>disabled</p>
             */
            public Builder defaultToolMode(String defaultToolMode) {
                this.defaultToolMode = defaultToolMode;
                return this;
            }

            /**
             * <p>The description of the extension. The value is an empty string if not set.</p>
             * 
             * <strong>example:</strong>
             * <p>Internal Jira MCP service</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>The display name. The value is an empty string if not set.</p>
             * 
             * <strong>example:</strong>
             * <p>Jira</p>
             */
            public Builder displayName(String displayName) {
                this.displayName = displayName;
                return this;
            }

            /**
             * <p>Specifies whether the extension is enabled.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder enabled(Boolean enabled) {
                this.enabled = enabled;
                return this;
            }

            /**
             * <p>The name of the extension.</p>
             * 
             * <strong>example:</strong>
             * <p>jira</p>
             */
            public Builder extensionName(String extensionName) {
                this.extensionName = extensionName;
                return this;
            }

            /**
             * <p>The connection configuration of the MCP server, including the saved authentication credentials.</p>
             */
            public Builder mcp(Mcp mcp) {
                this.mcp = mcp;
                return this;
            }

            /**
             * <p>The running status of the extension. The status is asynchronously reported by the machine and may lag behind the current configuration. To determine whether the current configuration is applied, refer to appliedConfigRevision. The value is an empty object if the machine has not reported the extension.</p>
             */
            public Builder state(State state) {
                this.state = state;
                return this;
            }

            /**
             * <p>The mode settings for individual tools.</p>
             */
            public Builder toolPolicies(java.util.List<ToolPolicies> toolPolicies) {
                this.toolPolicies = toolPolicies;
                return this;
            }

            /**
             * <p>The type of the extension. The current valid value is mcp.</p>
             * 
             * <strong>example:</strong>
             * <p>mcp</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            /**
             * <p>The last update time. The time is in ISO 8601 format (UTC) and accurate to seconds.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-10-13T08:00:00Z</p>
             */
            public Builder updateTime(String updateTime) {
                this.updateTime = updateTime;
                return this;
            }

            public Extensions build() {
                return new Extensions(this);
            } 

        } 

    }
}
