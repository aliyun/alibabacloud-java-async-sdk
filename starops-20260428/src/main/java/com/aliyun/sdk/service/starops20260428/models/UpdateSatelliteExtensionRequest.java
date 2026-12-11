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
 * {@link UpdateSatelliteExtensionRequest} extends {@link RequestModel}
 *
 * <p>UpdateSatelliteExtensionRequest</p>
 */
public class UpdateSatelliteExtensionRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("name")
    @com.aliyun.core.annotation.Validation(required = true, minLength = 1)
    private String name;

    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("satelliteId")
    @com.aliyun.core.annotation.Validation(required = true, minLength = 1)
    private String satelliteId;

    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("extensionName")
    @com.aliyun.core.annotation.Validation(required = true, minLength = 1)
    private String extensionName;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("defaultToolMode")
    private String defaultToolMode;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("description")
    private String description;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("displayName")
    private String displayName;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("enabled")
    private Boolean enabled;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("mcp")
    private Mcp mcp;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("toolPolicies")
    private java.util.List<ToolPolicies> toolPolicies;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("type")
    private String type;

    private UpdateSatelliteExtensionRequest(Builder builder) {
        super(builder);
        this.name = builder.name;
        this.satelliteId = builder.satelliteId;
        this.extensionName = builder.extensionName;
        this.defaultToolMode = builder.defaultToolMode;
        this.description = builder.description;
        this.displayName = builder.displayName;
        this.enabled = builder.enabled;
        this.mcp = builder.mcp;
        this.toolPolicies = builder.toolPolicies;
        this.type = builder.type;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateSatelliteExtensionRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return name
     */
    public String getName() {
        return this.name;
    }

    /**
     * @return satelliteId
     */
    public String getSatelliteId() {
        return this.satelliteId;
    }

    /**
     * @return extensionName
     */
    public String getExtensionName() {
        return this.extensionName;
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

    public static final class Builder extends Request.Builder<UpdateSatelliteExtensionRequest, Builder> {
        private String name; 
        private String satelliteId; 
        private String extensionName; 
        private String defaultToolMode; 
        private String description; 
        private String displayName; 
        private Boolean enabled; 
        private Mcp mcp; 
        private java.util.List<ToolPolicies> toolPolicies; 
        private String type; 

        private Builder() {
            super();
        } 

        private Builder(UpdateSatelliteExtensionRequest request) {
            super(request);
            this.name = request.name;
            this.satelliteId = request.satelliteId;
            this.extensionName = request.extensionName;
            this.defaultToolMode = request.defaultToolMode;
            this.description = request.description;
            this.displayName = request.displayName;
            this.enabled = request.enabled;
            this.mcp = request.mcp;
            this.toolPolicies = request.toolPolicies;
            this.type = request.type;
        } 

        /**
         * <p>The name of the digital worker. The name must start with a lowercase letter or a digit, and can contain only lowercase letters, digits, underscores (_), and hyphens (-). The name can be up to 64 characters in length.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>ops-bot</p>
         */
        public Builder name(String name) {
            this.putPathParameter("name", name);
            this.name = name;
            return this;
        }

        /**
         * <p>The ID of the satellite. The ID is in the format of sat- followed by 16 lowercase hexadecimal characters.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>sat-0123456789abcdef</p>
         */
        public Builder satelliteId(String satelliteId) {
            this.putPathParameter("satelliteId", satelliteId);
            this.satelliteId = satelliteId;
            return this;
        }

        /**
         * <p>The name of the extension to be updated.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>jira</p>
         */
        public Builder extensionName(String extensionName) {
            this.putPathParameter("extensionName", extensionName);
            this.putBodyParameter("extensionName", extensionName);
            this.extensionName = extensionName;
            return this;
        }

        /**
         * <p>The mode used for tools that are not listed in toolPolicies, including tools added to the MCP server later. Valid values: auto (automatic execution), hil (manual confirmation required before each execution), and disabled (unavailable). If this parameter is not provided, it is restored to the default value disabled.</p>
         * 
         * <strong>example:</strong>
         * <p>disabled</p>
         */
        public Builder defaultToolMode(String defaultToolMode) {
            this.putBodyParameter("defaultToolMode", defaultToolMode);
            this.defaultToolMode = defaultToolMode;
            return this;
        }

        /**
         * <p>The description of the extension. The description can be up to 1,024 bytes in length. If this parameter is not provided, it is restored to the default value, which is an empty string.</p>
         * 
         * <strong>example:</strong>
         * <p>Internal Jira MCP service</p>
         */
        public Builder description(String description) {
            this.putBodyParameter("description", description);
            this.description = description;
            return this;
        }

        /**
         * <p>The display name. The name can be up to 512 bytes in length. If this parameter is not provided, it is restored to the default value, which is an empty string.</p>
         * 
         * <strong>example:</strong>
         * <p>Jira</p>
         */
        public Builder displayName(String displayName) {
            this.putBodyParameter("displayName", displayName);
            this.displayName = displayName;
            return this;
        }

        /**
         * <p>Specifies whether to enable the extension. If this parameter is not provided, it is restored to the default value true. If this parameter is set to false, the machine stops the extension.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder enabled(Boolean enabled) {
            this.putBodyParameter("enabled", enabled);
            this.enabled = enabled;
            return this;
        }

        /**
         * <p>The connection configuration of the MCP server. This parameter is required when the extension type is mcp. Currently, only HTTP (Streamable HTTP or HTTP+SSE) connections are supported. The protocol version and transport method are automatically identified. This parameter can only contain the url, headers, and auth fields.</p>
         */
        public Builder mcp(Mcp mcp) {
            this.putBodyParameter("mcp", mcp);
            this.mcp = mcp;
            return this;
        }

        /**
         * <p>The mode settings for individual tools. A maximum of 256 items are allowed. This parameter replaces the original list as a whole. The list can include tools that are not in the current tool catalog. If this parameter is not provided, the original list is cleared.</p>
         */
        public Builder toolPolicies(java.util.List<ToolPolicies> toolPolicies) {
            this.putBodyParameter("toolPolicies", toolPolicies);
            this.toolPolicies = toolPolicies;
            return this;
        }

        /**
         * <p>The type of the extension. This parameter is optional. If provided, it must be the same as the type specified when the extension was created.</p>
         * 
         * <strong>example:</strong>
         * <p>mcp</p>
         */
        public Builder type(String type) {
            this.putBodyParameter("type", type);
            this.type = type;
            return this;
        }

        @Override
        public UpdateSatelliteExtensionRequest build() {
            return new UpdateSatelliteExtensionRequest(this);
        } 

    } 

    /**
     * 
     * {@link UpdateSatelliteExtensionRequest} extends {@link TeaModel}
     *
     * <p>UpdateSatelliteExtensionRequest</p>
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
             * <p>The authentication information. The keys cannot be repeated. If type is bearer, this parameter must contain token. The token cannot be empty or contain only whitespace characters, and cannot contain control characters. The token can include or exclude the Bearer prefix. If type is basic, this parameter must contain username and password. The username cannot be empty and cannot contain colons (:) or control characters. The password cannot be empty or contain only whitespace characters. Other keys do not participate in authentication and are saved and returned as-is.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;token&quot;:&quot;example-token&quot;}</p>
             */
            public Builder keyInfo(java.util.Map<String, String> keyInfo) {
                this.keyInfo = keyInfo;
                return this;
            }

            /**
             * <p>The authentication method. Valid values: bearer and basic. The value is case-insensitive. If the value is an empty string, no authentication is performed, and keyInfo must be empty.</p>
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
     * {@link UpdateSatelliteExtensionRequest} extends {@link TeaModel}
     *
     * <p>UpdateSatelliteExtensionRequest</p>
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
             * <p>The authentication configuration for accessing the MCP server. If this parameter is not provided or the type is an empty string, no authentication is performed. If this parameter and the Authorization header are configured at the same time, the authentication information generated by this parameter prevails. If this parameter is not provided, the original authentication configuration is cleared.</p>
             */
            public Builder auth(Auth auth) {
                this.auth = auth;
                return this;
            }

            /**
             * <p>The additional request headers used when connecting to the MCP server. The key is the header name and the value is the header value. The name must conform to the HTTP token syntax, is case-insensitive, and cannot be repeated. A maximum of 16 headers are allowed, excluding Authorization. A single name can be up to 64 bytes in length, and a single value can be up to 4 KiB in length. The total size of the name and value cannot exceed 8 KiB, including Authorization. You cannot set the Host, Content-Length, Content-Type, Accept, Connection, Transfer-Encoding, Mcp-Session-Id, MCP-Protocol-Version, Mcp-Method, and Mcp-Name headers, or headers that start with Mcp-Param-. If this parameter is not provided, the original request headers are cleared.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;X-Custom-Header&quot;:&quot;example-value&quot;}</p>
             */
            public Builder headers(java.util.Map<String, String> headers) {
                this.headers = headers;
                return this;
            }

            /**
             * <p>The URL of the MCP server. This parameter is required when the extension type is mcp. The URL must be an absolute URL that starts with http:// or https:// in lowercase. The URL can be up to 2,048 bytes in length and cannot contain user information (user:pass@) or fragments (#). Credentials must be placed in auth or headers.</p>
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
     * {@link UpdateSatelliteExtensionRequest} extends {@link TeaModel}
     *
     * <p>UpdateSatelliteExtensionRequest</p>
     */
    public static class ToolPolicies extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("mode")
        @com.aliyun.core.annotation.Validation(required = true, minLength = 1)
        private String mode;

        @com.aliyun.core.annotation.NameInMap("toolName")
        @com.aliyun.core.annotation.Validation(required = true, minLength = 1)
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
             * <p>The mode of the tool. Valid values: auto (automatic execution), hil (manual confirmation required before each execution), and disabled (unavailable).</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>auto</p>
             */
            public Builder mode(String mode) {
                this.mode = mode;
                return this;
            }

            /**
             * <p>The name of the tool. The name is obtained from the tool catalog returned by FetchSatelliteExtensionTools. The name cannot be empty, can be up to 256 bytes in length, cannot contain control characters, and cannot be repeated in the list.</p>
             * <p>This parameter is required.</p>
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
}
