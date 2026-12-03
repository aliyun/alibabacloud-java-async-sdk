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
 * {@link FetchSatelliteExtensionToolsResponseBody} extends {@link TeaModel}
 *
 * <p>FetchSatelliteExtensionToolsResponseBody</p>
 */
public class FetchSatelliteExtensionToolsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("errorCode")
    private String errorCode;

    @com.aliyun.core.annotation.NameInMap("errorMessage")
    private String errorMessage;

    @com.aliyun.core.annotation.NameInMap("machineId")
    private String machineId;

    @com.aliyun.core.annotation.NameInMap("mcp")
    private Mcp mcp;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("skippedTools")
    private java.util.List<SkippedTools> skippedTools;

    @com.aliyun.core.annotation.NameInMap("stage")
    private String stage;

    @com.aliyun.core.annotation.NameInMap("status")
    private String status;

    @com.aliyun.core.annotation.NameInMap("tools")
    private java.util.List<Tools> tools;

    private FetchSatelliteExtensionToolsResponseBody(Builder builder) {
        this.errorCode = builder.errorCode;
        this.errorMessage = builder.errorMessage;
        this.machineId = builder.machineId;
        this.mcp = builder.mcp;
        this.requestId = builder.requestId;
        this.skippedTools = builder.skippedTools;
        this.stage = builder.stage;
        this.status = builder.status;
        this.tools = builder.tools;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static FetchSatelliteExtensionToolsResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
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
     * @return machineId
     */
    public String getMachineId() {
        return this.machineId;
    }

    /**
     * @return mcp
     */
    public Mcp getMcp() {
        return this.mcp;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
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
        private String errorCode; 
        private String errorMessage; 
        private String machineId; 
        private Mcp mcp; 
        private String requestId; 
        private java.util.List<SkippedTools> skippedTools; 
        private String stage; 
        private String status; 
        private java.util.List<Tools> tools; 

        private Builder() {
        } 

        private Builder(FetchSatelliteExtensionToolsResponseBody model) {
            this.errorCode = model.errorCode;
            this.errorMessage = model.errorMessage;
            this.machineId = model.machineId;
            this.mcp = model.mcp;
            this.requestId = model.requestId;
            this.skippedTools = model.skippedTools;
            this.stage = model.stage;
            this.status = model.status;
            this.tools = model.tools;
        } 

        /**
         * <p>The error code. Examples: STARTUP_TIMEOUT (retrieval timed out), FETCH_BUSY (too many ongoing retrievals on the machine). If the retrieval is successful, an empty string is returned.</p>
         * 
         * <strong>example:</strong>
         * <p>STARTUP_TIMEOUT</p>
         */
        public Builder errorCode(String errorCode) {
            this.errorCode = errorCode;
            return this;
        }

        /**
         * <p>The error message. It is an English technical message of up to 2 KiB in size, in which credentials are replaced with ***. Callers must not parse its content. If the retrieval is successful, an empty string is returned.</p>
         * 
         * <strong>example:</strong>
         * <p>failed to connect to the MCP server: connection refused</p>
         */
        public Builder errorMessage(String errorMessage) {
            this.errorMessage = errorMessage;
            return this;
        }

        /**
         * <p>The ID of the machine that performs the retrieval.</p>
         * 
         * <strong>example:</strong>
         * <p>c-0123456789abcdef</p>
         */
        public Builder machineId(String machineId) {
            this.machineId = machineId;
            return this;
        }

        /**
         * <p>The connection information of the MCP server, which is for display purposes only.</p>
         */
        public Builder mcp(Mcp mcp) {
            this.mcp = mcp;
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
         * <p>The tools that are not provided.</p>
         */
        public Builder skippedTools(java.util.List<SkippedTools> skippedTools) {
            this.skippedTools = skippedTools;
            return this;
        }

        /**
         * <p>The stage where the failure occurred. Valid values: CONFIG, START, INITIALIZE, LIST_TOOLS. If the retrieval is successful, an empty string is returned.</p>
         * 
         * <strong>example:</strong>
         * <p>INITIALIZE</p>
         */
        public Builder stage(String stage) {
            this.stage = stage;
            return this;
        }

        /**
         * <p>The retrieval result. Valid values: READY (retrieval succeeded), ERROR (retrieval failed), UNSUPPORTED_TYPE (the machine does not support the extension type). Failures on the MCP server side, such as connection or authentication failures, are returned in this field while the HTTP status code remains 200.</p>
         * 
         * <strong>example:</strong>
         * <p>READY</p>
         */
        public Builder status(String status) {
            this.status = status;
            return this;
        }

        /**
         * <p>The retrieved tool catalog. If the retrieval fails, an empty array is returned.</p>
         */
        public Builder tools(java.util.List<Tools> tools) {
            this.tools = tools;
            return this;
        }

        public FetchSatelliteExtensionToolsResponseBody build() {
            return new FetchSatelliteExtensionToolsResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link FetchSatelliteExtensionToolsResponseBody} extends {@link TeaModel}
     *
     * <p>FetchSatelliteExtensionToolsResponseBody</p>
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
     * {@link FetchSatelliteExtensionToolsResponseBody} extends {@link TeaModel}
     *
     * <p>FetchSatelliteExtensionToolsResponseBody</p>
     */
    public static class Mcp extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("protocolVersion")
        private String protocolVersion;

        @com.aliyun.core.annotation.NameInMap("serverInfo")
        private ServerInfo serverInfo;

        @com.aliyun.core.annotation.NameInMap("transport")
        private String transport;

        private Mcp(Builder builder) {
            this.protocolVersion = builder.protocolVersion;
            this.serverInfo = builder.serverInfo;
            this.transport = builder.transport;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Mcp create() {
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

            private Builder(Mcp model) {
                this.protocolVersion = model.protocolVersion;
                this.serverInfo = model.serverInfo;
                this.transport = model.transport;
            } 

            /**
             * <p>The MCP protocol version actually used.</p>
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
             * <p>The transport method actually used. Valid values: streamable-http, sse.</p>
             * 
             * <strong>example:</strong>
             * <p>streamable-http</p>
             */
            public Builder transport(String transport) {
                this.transport = transport;
                return this;
            }

            public Mcp build() {
                return new Mcp(this);
            } 

        } 

    }
    /**
     * 
     * {@link FetchSatelliteExtensionToolsResponseBody} extends {@link TeaModel}
     *
     * <p>FetchSatelliteExtensionToolsResponseBody</p>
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
             * <p>The reason why the tool is not provided. Valid values: TASK_REQUIRED, INVALID_X_MCP_HEADER, DUPLICATE_NAME, INVALID_NAME, TOO_LARGE.</p>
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
     * {@link FetchSatelliteExtensionToolsResponseBody} extends {@link TeaModel}
     *
     * <p>FetchSatelliteExtensionToolsResponseBody</p>
     */
    public static class Tools extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("toolJson")
        private String toolJson;

        private Tools(Builder builder) {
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
            private String name; 
            private String toolJson; 

            private Builder() {
            } 

            private Builder(Tools model) {
                this.name = model.name;
                this.toolJson = model.toolJson;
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
             * <p>The tool definition in the JSON text format of the MCP Tool object. Original numbers must be preserved during parsing.</p>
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
}
