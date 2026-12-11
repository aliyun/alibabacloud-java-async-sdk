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
 * {@link UpdateSatelliteExtensionResponseBody} extends {@link TeaModel}
 *
 * <p>UpdateSatelliteExtensionResponseBody</p>
 */
public class UpdateSatelliteExtensionResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("configRevision")
    private Long configRevision;

    @com.aliyun.core.annotation.NameInMap("extension")
    private Extension extension;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    private UpdateSatelliteExtensionResponseBody(Builder builder) {
        this.configRevision = builder.configRevision;
        this.extension = builder.extension;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateSatelliteExtensionResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return configRevision
     */
    public Long getConfigRevision() {
        return this.configRevision;
    }

    /**
     * @return extension
     */
    public Extension getExtension() {
        return this.extension;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private Long configRevision; 
        private Extension extension; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(UpdateSatelliteExtensionResponseBody model) {
            this.configRevision = model.configRevision;
            this.extension = model.extension;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The version of the updated extension configuration. You can compare this version with the appliedConfigRevision returned by GetSatelliteExtension to determine whether the machine has applied the configuration.</p>
         * 
         * <strong>example:</strong>
         * <p>8</p>
         */
        public Builder configRevision(Long configRevision) {
            this.configRevision = configRevision;
            return this;
        }

        /**
         * <p>The updated extension configuration, excluding the running status.</p>
         */
        public Builder extension(Extension extension) {
            this.extension = extension;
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

        public UpdateSatelliteExtensionResponseBody build() {
            return new UpdateSatelliteExtensionResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link UpdateSatelliteExtensionResponseBody} extends {@link TeaModel}
     *
     * <p>UpdateSatelliteExtensionResponseBody</p>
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
             * <p>The authentication method. Valid values: bearer and basic.</p>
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
     * {@link UpdateSatelliteExtensionResponseBody} extends {@link TeaModel}
     *
     * <p>UpdateSatelliteExtensionResponseBody</p>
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
             * <p>The additional request headers used when connecting to the MCP server. The key is the header name.</p>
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
     * {@link UpdateSatelliteExtensionResponseBody} extends {@link TeaModel}
     *
     * <p>UpdateSatelliteExtensionResponseBody</p>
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
             * <p>The target mode of the tool. Valid values: auto, hil, and disabled.</p>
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
     * {@link UpdateSatelliteExtensionResponseBody} extends {@link TeaModel}
     *
     * <p>UpdateSatelliteExtensionResponseBody</p>
     */
    public static class Extension extends TeaModel {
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

        @com.aliyun.core.annotation.NameInMap("toolPolicies")
        private java.util.List<ToolPolicies> toolPolicies;

        @com.aliyun.core.annotation.NameInMap("type")
        private String type;

        @com.aliyun.core.annotation.NameInMap("updateTime")
        private String updateTime;

        private Extension(Builder builder) {
            this.createTime = builder.createTime;
            this.defaultToolMode = builder.defaultToolMode;
            this.description = builder.description;
            this.displayName = builder.displayName;
            this.enabled = builder.enabled;
            this.extensionName = builder.extensionName;
            this.mcp = builder.mcp;
            this.toolPolicies = builder.toolPolicies;
            this.type = builder.type;
            this.updateTime = builder.updateTime;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Extension create() {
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
            private java.util.List<ToolPolicies> toolPolicies; 
            private String type; 
            private String updateTime; 

            private Builder() {
            } 

            private Builder(Extension model) {
                this.createTime = model.createTime;
                this.defaultToolMode = model.defaultToolMode;
                this.description = model.description;
                this.displayName = model.displayName;
                this.enabled = model.enabled;
                this.extensionName = model.extensionName;
                this.mcp = model.mcp;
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
             * <p>The mode used for tools that are not listed in toolPolicies. Valid values: auto, hil, and disabled.</p>
             * 
             * <strong>example:</strong>
             * <p>disabled</p>
             */
            public Builder defaultToolMode(String defaultToolMode) {
                this.defaultToolMode = defaultToolMode;
                return this;
            }

            /**
             * <p>The description of the extension. If not set, the value is an empty string.</p>
             * 
             * <strong>example:</strong>
             * <p>Internal Jira MCP service</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>The display name. If not set, the value is an empty string.</p>
             * 
             * <strong>example:</strong>
             * <p>Jira</p>
             */
            public Builder displayName(String displayName) {
                this.displayName = displayName;
                return this;
            }

            /**
             * <p>Indicates whether the extension is enabled.</p>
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
             * <p>The mode settings for an individual tool.</p>
             */
            public Builder toolPolicies(java.util.List<ToolPolicies> toolPolicies) {
                this.toolPolicies = toolPolicies;
                return this;
            }

            /**
             * <p>The type of the extension. Currently, the value is mcp.</p>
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

            public Extension build() {
                return new Extension(this);
            } 

        } 

    }
}
