// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.agentcore20260804.models;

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
 * {@link GetManagedAgentResponseBody} extends {@link TeaModel}
 *
 * <p>GetManagedAgentResponseBody</p>
 */
public class GetManagedAgentResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("data")
    private Data data;

    @com.aliyun.core.annotation.NameInMap("httpStatusCode")
    private Integer httpStatusCode;

    @com.aliyun.core.annotation.NameInMap("message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("success")
    private Boolean success;

    private GetManagedAgentResponseBody(Builder builder) {
        this.code = builder.code;
        this.data = builder.data;
        this.httpStatusCode = builder.httpStatusCode;
        this.message = builder.message;
        this.requestId = builder.requestId;
        this.success = builder.success;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetManagedAgentResponseBody create() {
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
     * @return httpStatusCode
     */
    public Integer getHttpStatusCode() {
        return this.httpStatusCode;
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

    /**
     * @return success
     */
    public Boolean getSuccess() {
        return this.success;
    }

    public static final class Builder {
        private String code; 
        private Data data; 
        private Integer httpStatusCode; 
        private String message; 
        private String requestId; 
        private Boolean success; 

        private Builder() {
        } 

        private Builder(GetManagedAgentResponseBody model) {
            this.code = model.code;
            this.data = model.data;
            this.httpStatusCode = model.httpStatusCode;
            this.message = model.message;
            this.requestId = model.requestId;
            this.success = model.success;
        } 

        /**
         * <p>The business status code. The value is SUCCESS if the request is successful.</p>
         * 
         * <strong>example:</strong>
         * <p>SUCCESS</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The details of the managed Harness agent.</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The HTTP status code. The value is 200 if the request is successful.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder httpStatusCode(Integer httpStatusCode) {
            this.httpStatusCode = httpStatusCode;
            return this;
        }

        /**
         * <p>The request processing result message.</p>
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
         * <p>1a2b3c4d-xxxx-xxxx-xxxx-xxxxxxxxxxxx</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>Indicates whether the request is successful.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        public GetManagedAgentResponseBody build() {
            return new GetManagedAgentResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetManagedAgentResponseBody} extends {@link TeaModel}
     *
     * <p>GetManagedAgentResponseBody</p>
     */
    public static class AgenticFsMounts extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("accessPointId")
        private String accessPointId;

        @com.aliyun.core.annotation.NameInMap("fileSystemId")
        private String fileSystemId;

        @com.aliyun.core.annotation.NameInMap("mountPath")
        private String mountPath;

        @com.aliyun.core.annotation.NameInMap("path")
        private String path;

        @com.aliyun.core.annotation.NameInMap("readOnly")
        private Boolean readOnly;

        @com.aliyun.core.annotation.NameInMap("server")
        private String server;

        private AgenticFsMounts(Builder builder) {
            this.accessPointId = builder.accessPointId;
            this.fileSystemId = builder.fileSystemId;
            this.mountPath = builder.mountPath;
            this.path = builder.path;
            this.readOnly = builder.readOnly;
            this.server = builder.server;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static AgenticFsMounts create() {
            return builder().build();
        }

        /**
         * @return accessPointId
         */
        public String getAccessPointId() {
            return this.accessPointId;
        }

        /**
         * @return fileSystemId
         */
        public String getFileSystemId() {
            return this.fileSystemId;
        }

        /**
         * @return mountPath
         */
        public String getMountPath() {
            return this.mountPath;
        }

        /**
         * @return path
         */
        public String getPath() {
            return this.path;
        }

        /**
         * @return readOnly
         */
        public Boolean getReadOnly() {
            return this.readOnly;
        }

        /**
         * @return server
         */
        public String getServer() {
            return this.server;
        }

        public static final class Builder {
            private String accessPointId; 
            private String fileSystemId; 
            private String mountPath; 
            private String path; 
            private Boolean readOnly; 
            private String server; 

            private Builder() {
            } 

            private Builder(AgenticFsMounts model) {
                this.accessPointId = model.accessPointId;
                this.fileSystemId = model.fileSystemId;
                this.mountPath = model.mountPath;
                this.path = model.path;
                this.readOnly = model.readOnly;
                this.server = model.server;
            } 

            /**
             * <p>The ID of the NAS access point. This parameter is optional and must be provided in pairs with fileSystemId. It must correspond to the server and is used for editing echo and RAM authorization.</p>
             * 
             * <strong>example:</strong>
             * <p>ap-0123456789abcdef0</p>
             */
            public Builder accessPointId(String accessPointId) {
                this.accessPointId = accessPointId;
                return this;
            }

            /**
             * <p>The ID of the NAS file system. This parameter is optional and must be provided in pairs with accessPointId. It must correspond to the server and is used for editing echo and RAM authorization.</p>
             * 
             * <strong>example:</strong>
             * <p>0123456789</p>
             */
            public Builder fileSystemId(String fileSystemId) {
                this.fileSystemId = fileSystemId;
                return this;
            }

            /**
             * <p>The absolute mount path in the container, such as /data/train. Mount targets must not be duplicated or form parent-child overwrites, and must avoid platform-reserved directories.</p>
             * 
             * <strong>example:</strong>
             * <p>/mnt/agenticfs/data</p>
             */
            public Builder mountPath(String mountPath) {
                this.mountPath = mountPath;
                return this;
            }

            /**
             * <p>The existing non-empty relative directory under the access point. This parameter is required and verified by the backend for each mount item. The root directory, absolute paths, or parent directory segments are not allowed.</p>
             * 
             * <strong>example:</strong>
             * <p>workspace/data</p>
             */
            public Builder path(String path) {
                this.path = path;
                return this;
            }

            /**
             * <p>Specifies whether the mount is read-only. If omitted, the default value is false. This is not the read-only policy of the RAM role.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder readOnly(Boolean readOnly) {
                this.readOnly = readOnly;
                return this;
            }

            /**
             * <p>The domain name of the access point. This parameter is required and verified by the backend for each mount item. It does not contain the protocol, port, or path, and takes the DomainName from the NAS ListAccessPoints response.</p>
             * 
             * <strong>example:</strong>
             * <p>ap-0123456789abcdef0.0123456789-vlm36.cn-hangzhou.nas.aliyuncs.com</p>
             */
            public Builder server(String server) {
                this.server = server;
                return this;
            }

            public AgenticFsMounts build() {
                return new AgenticFsMounts(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetManagedAgentResponseBody} extends {@link TeaModel}
     *
     * <p>GetManagedAgentResponseBody</p>
     */
    public static class VersionSelector extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("type")
        private String type;

        @com.aliyun.core.annotation.NameInMap("value")
        private String value;

        private VersionSelector(Builder builder) {
            this.type = builder.type;
            this.value = builder.value;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static VersionSelector create() {
            return builder().build();
        }

        /**
         * @return type
         */
        public String getType() {
            return this.type;
        }

        /**
         * @return value
         */
        public String getValue() {
            return this.value;
        }

        public static final class Builder {
            private String type; 
            private String value; 

            private Builder() {
            } 

            private Builder(VersionSelector model) {
                this.type = model.type;
                this.value = model.value;
            } 

            /**
             * <p>The type of the version selector. Valid values: LABEL (selects by tag) and VERSION (selects by specific version).</p>
             * 
             * <strong>example:</strong>
             * <p>LABEL</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            /**
             * <p>The value of the selector. For LABEL, it is the tag name (such as latest). For VERSION, it is the specific version number.</p>
             * 
             * <strong>example:</strong>
             * <p>latest</p>
             */
            public Builder value(String value) {
                this.value = value;
                return this;
            }

            public VersionSelector build() {
                return new VersionSelector(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetManagedAgentResponseBody} extends {@link TeaModel}
     *
     * <p>GetManagedAgentResponseBody</p>
     */
    public static class ConfiguredSkills extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("name")
        @com.aliyun.core.annotation.Validation(required = true)
        private String name;

        @com.aliyun.core.annotation.NameInMap("sourceType")
        private String sourceType;

        @com.aliyun.core.annotation.NameInMap("version")
        private String version;

        @com.aliyun.core.annotation.NameInMap("versionSelector")
        private VersionSelector versionSelector;

        private ConfiguredSkills(Builder builder) {
            this.name = builder.name;
            this.sourceType = builder.sourceType;
            this.version = builder.version;
            this.versionSelector = builder.versionSelector;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ConfiguredSkills create() {
            return builder().build();
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return sourceType
         */
        public String getSourceType() {
            return this.sourceType;
        }

        /**
         * @return version
         */
        public String getVersion() {
            return this.version;
        }

        /**
         * @return versionSelector
         */
        public VersionSelector getVersionSelector() {
            return this.versionSelector;
        }

        public static final class Builder {
            private String name; 
            private String sourceType; 
            private String version; 
            private VersionSelector versionSelector; 

            private Builder() {
            } 

            private Builder(ConfiguredSkills model) {
                this.name = model.name;
                this.sourceType = model.sourceType;
                this.version = model.version;
                this.versionSelector = model.versionSelector;
            } 

            /**
             * <p>The name of the skill in Workspace AI Registry.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>web-search</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The source type of the skill. Valid values: REFERENCE (references an AI Registry asset) and STATIC (statically provided with the deployment artifact).</p>
             * 
             * <strong>example:</strong>
             * <p>REFERENCE</p>
             */
            public Builder sourceType(String sourceType) {
                this.sourceType = sourceType;
                return this;
            }

            /**
             * <p>The legacy compatibility field. New requests use sourceType and versionSelector.</p>
             * 
             * <strong>example:</strong>
             * <p>1.0.0</p>
             */
            public Builder version(String version) {
                this.version = version;
                return this;
            }

            /**
             * <p>The version selector for the skill reference. Supports LABEL for tags and VERSION for specific versions. If omitted, LABEL/latest is used. Selectors are not provided for STATIC sources.</p>
             */
            public Builder versionSelector(VersionSelector versionSelector) {
                this.versionSelector = versionSelector;
                return this;
            }

            public ConfiguredSkills build() {
                return new ConfiguredSkills(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetManagedAgentResponseBody} extends {@link TeaModel}
     *
     * <p>GetManagedAgentResponseBody</p>
     */
    public static class Bindings extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("resourceId")
        private String resourceId;

        @com.aliyun.core.annotation.NameInMap("type")
        private String type;

        private Bindings(Builder builder) {
            this.resourceId = builder.resourceId;
            this.type = builder.type;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Bindings create() {
            return builder().build();
        }

        /**
         * @return resourceId
         */
        public String getResourceId() {
            return this.resourceId;
        }

        /**
         * @return type
         */
        public String getType() {
            return this.type;
        }

        public static final class Builder {
            private String resourceId; 
            private String type; 

            private Builder() {
            } 

            private Builder(Bindings model) {
                this.resourceId = model.resourceId;
                this.type = model.type;
            } 

            /**
             * <p>The ID of the context resource in the current workspace.</p>
             * 
             * <strong>example:</strong>
             * <p>kb-example</p>
             */
            public Builder resourceId(String resourceId) {
                this.resourceId = resourceId;
                return this;
            }

            /**
             * <p>Read-only string. The currently known types are KNOWLEDGE_BASE (knowledge base) and DATA_CONNECTOR (data connector). The response may be extended with new types. The client should retain unknown values and should not fail to parse the entire response due to unknown types. New request types are subject to the actual support scope of the server.</p>
             * 
             * <strong>example:</strong>
             * <p>KNOWLEDGE_BASE</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            public Bindings build() {
                return new Bindings(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetManagedAgentResponseBody} extends {@link TeaModel}
     *
     * <p>GetManagedAgentResponseBody</p>
     */
    public static class ContextConfiguration extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("bindings")
        private java.util.List<Bindings> bindings;

        @com.aliyun.core.annotation.NameInMap("enabled")
        private Boolean enabled;

        private ContextConfiguration(Builder builder) {
            this.bindings = builder.bindings;
            this.enabled = builder.enabled;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ContextConfiguration create() {
            return builder().build();
        }

        /**
         * @return bindings
         */
        public java.util.List<Bindings> getBindings() {
            return this.bindings;
        }

        /**
         * @return enabled
         */
        public Boolean getEnabled() {
            return this.enabled;
        }

        public static final class Builder {
            private java.util.List<Bindings> bindings; 
            private Boolean enabled; 

            private Builder() {
            } 

            private Builder(ContextConfiguration model) {
                this.bindings = model.bindings;
                this.enabled = model.enabled;
            } 

            /**
             * <p>Read-only resource references. This field may be omitted when no selection is made. A disabled configuration can still retain a non-empty selection. You cannot determine whether it is enabled solely based on whether the array is empty.</p>
             */
            public Builder bindings(java.util.List<Bindings> bindings) {
                this.bindings = bindings;
                return this;
            }

            /**
             * <p>Read-only. When the configuration object is returned, it indicates the enabling status of the configuration. A value of false indicates that the configuration is disabled. A missing entire configuration object indicates that the response does not provide the configuration and cannot be treated as false.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder enabled(Boolean enabled) {
                this.enabled = enabled;
                return this;
            }

            public ContextConfiguration build() {
                return new ContextConfiguration(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetManagedAgentResponseBody} extends {@link TeaModel}
     *
     * <p>GetManagedAgentResponseBody</p>
     */
    public static class EffectiveContextConfigurationBindings extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("resourceId")
        private String resourceId;

        @com.aliyun.core.annotation.NameInMap("type")
        private String type;

        private EffectiveContextConfigurationBindings(Builder builder) {
            this.resourceId = builder.resourceId;
            this.type = builder.type;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static EffectiveContextConfigurationBindings create() {
            return builder().build();
        }

        /**
         * @return resourceId
         */
        public String getResourceId() {
            return this.resourceId;
        }

        /**
         * @return type
         */
        public String getType() {
            return this.type;
        }

        public static final class Builder {
            private String resourceId; 
            private String type; 

            private Builder() {
            } 

            private Builder(EffectiveContextConfigurationBindings model) {
                this.resourceId = model.resourceId;
                this.type = model.type;
            } 

            /**
             * <p>The ID of the context resource in the current workspace.</p>
             * 
             * <strong>example:</strong>
             * <p>kb-example</p>
             */
            public Builder resourceId(String resourceId) {
                this.resourceId = resourceId;
                return this;
            }

            /**
             * <p>Read-only string. The currently known types are KNOWLEDGE_BASE (knowledge base) and DATA_CONNECTOR (data connector). The response may be extended with new types. The client should retain unknown values and should not fail to parse the entire response due to unknown types. New request types are subject to the actual support scope of the server.</p>
             * 
             * <strong>example:</strong>
             * <p>KNOWLEDGE_BASE</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            public EffectiveContextConfigurationBindings build() {
                return new EffectiveContextConfigurationBindings(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetManagedAgentResponseBody} extends {@link TeaModel}
     *
     * <p>GetManagedAgentResponseBody</p>
     */
    public static class EffectiveContextConfiguration extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("bindings")
        private java.util.List<EffectiveContextConfigurationBindings> bindings;

        @com.aliyun.core.annotation.NameInMap("enabled")
        private Boolean enabled;

        private EffectiveContextConfiguration(Builder builder) {
            this.bindings = builder.bindings;
            this.enabled = builder.enabled;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static EffectiveContextConfiguration create() {
            return builder().build();
        }

        /**
         * @return bindings
         */
        public java.util.List<EffectiveContextConfigurationBindings> getBindings() {
            return this.bindings;
        }

        /**
         * @return enabled
         */
        public Boolean getEnabled() {
            return this.enabled;
        }

        public static final class Builder {
            private java.util.List<EffectiveContextConfigurationBindings> bindings; 
            private Boolean enabled; 

            private Builder() {
            } 

            private Builder(EffectiveContextConfiguration model) {
                this.bindings = model.bindings;
                this.enabled = model.enabled;
            } 

            /**
             * <p>Read-only resource references. This field may be omitted when no selection is made. A disabled configuration can still retain a non-empty selection. You cannot determine whether it is enabled solely based on whether the array is empty.</p>
             */
            public Builder bindings(java.util.List<EffectiveContextConfigurationBindings> bindings) {
                this.bindings = bindings;
                return this;
            }

            /**
             * <p>Read-only. When the configuration object is returned, it indicates the enabling status of the configuration. A value of false indicates that the configuration is disabled. A missing entire configuration object indicates that the response does not provide the configuration and cannot be treated as false.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder enabled(Boolean enabled) {
                this.enabled = enabled;
                return this;
            }

            public EffectiveContextConfiguration build() {
                return new EffectiveContextConfiguration(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetManagedAgentResponseBody} extends {@link TeaModel}
     *
     * <p>GetManagedAgentResponseBody</p>
     */
    public static class CredentialReferences extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("credentialId")
        @com.aliyun.core.annotation.Validation(required = true)
        private String credentialId;

        private CredentialReferences(Builder builder) {
            this.credentialId = builder.credentialId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static CredentialReferences create() {
            return builder().build();
        }

        /**
         * @return credentialId
         */
        public String getCredentialId() {
            return this.credentialId;
        }

        public static final class Builder {
            private String credentialId; 

            private Builder() {
            } 

            private Builder(CredentialReferences model) {
                this.credentialId = model.credentialId;
            } 

            /**
             * <p>The credential ID.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>cred-1</p>
             */
            public Builder credentialId(String credentialId) {
                this.credentialId = credentialId;
                return this;
            }

            public CredentialReferences build() {
                return new CredentialReferences(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetManagedAgentResponseBody} extends {@link TeaModel}
     *
     * <p>GetManagedAgentResponseBody</p>
     */
    public static class Variables extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("name")
        @com.aliyun.core.annotation.Validation(required = true)
        private String name;

        @com.aliyun.core.annotation.NameInMap("value")
        @com.aliyun.core.annotation.Validation(required = true)
        private String value;

        private Variables(Builder builder) {
            this.name = builder.name;
            this.value = builder.value;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Variables create() {
            return builder().build();
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return value
         */
        public String getValue() {
            return this.value;
        }

        public static final class Builder {
            private String name; 
            private String value; 

            private Builder() {
            } 

            private Builder(Variables model) {
                this.name = model.name;
                this.value = model.value;
            } 

            /**
             * <p>The name of the environment variable.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>API_KEY</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The value of the environment variable.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>sk-xxxx</p>
             */
            public Builder value(String value) {
                this.value = value;
                return this;
            }

            public Variables build() {
                return new Variables(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetManagedAgentResponseBody} extends {@link TeaModel}
     *
     * <p>GetManagedAgentResponseBody</p>
     */
    public static class Environment extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("credentialReferences")
        private java.util.List<CredentialReferences> credentialReferences;

        @com.aliyun.core.annotation.NameInMap("variables")
        private java.util.List<Variables> variables;

        private Environment(Builder builder) {
            this.credentialReferences = builder.credentialReferences;
            this.variables = builder.variables;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Environment create() {
            return builder().build();
        }

        /**
         * @return credentialReferences
         */
        public java.util.List<CredentialReferences> getCredentialReferences() {
            return this.credentialReferences;
        }

        /**
         * @return variables
         */
        public java.util.List<Variables> getVariables() {
            return this.variables;
        }

        public static final class Builder {
            private java.util.List<CredentialReferences> credentialReferences; 
            private java.util.List<Variables> variables; 

            private Builder() {
            } 

            private Builder(Environment model) {
                this.credentialReferences = model.credentialReferences;
                this.variables = model.variables;
            } 

            /**
             * <p>The list of credential references.</p>
             */
            public Builder credentialReferences(java.util.List<CredentialReferences> credentialReferences) {
                this.credentialReferences = credentialReferences;
                return this;
            }

            /**
             * <p>The list of environment variables.</p>
             */
            public Builder variables(java.util.List<Variables> variables) {
                this.variables = variables;
                return this;
            }

            public Environment build() {
                return new Environment(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetManagedAgentResponseBody} extends {@link TeaModel}
     *
     * <p>GetManagedAgentResponseBody</p>
     */
    public static class Configuration extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("connectorServiceAccountKey")
        private String connectorServiceAccountKey;

        @com.aliyun.core.annotation.NameInMap("connectorServiceAccountName")
        private String connectorServiceAccountName;

        private Configuration(Builder builder) {
            this.connectorServiceAccountKey = builder.connectorServiceAccountKey;
            this.connectorServiceAccountName = builder.connectorServiceAccountName;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Configuration create() {
            return builder().build();
        }

        /**
         * @return connectorServiceAccountKey
         */
        public String getConnectorServiceAccountKey() {
            return this.connectorServiceAccountKey;
        }

        /**
         * @return connectorServiceAccountName
         */
        public String getConnectorServiceAccountName() {
            return this.connectorServiceAccountName;
        }

        public static final class Builder {
            private String connectorServiceAccountKey; 
            private String connectorServiceAccountName; 

            private Builder() {
            } 

            private Builder(Configuration model) {
                this.connectorServiceAccountKey = model.connectorServiceAccountKey;
                this.connectorServiceAccountName = model.connectorServiceAccountName;
            } 

            /**
             * <p>The record ID of the connector account key bound to qodercli, not the original service account key.</p>
             * 
             * <strong>example:</strong>
             * <p>key-xxxx</p>
             */
            public Builder connectorServiceAccountKey(String connectorServiceAccountKey) {
                this.connectorServiceAccountKey = connectorServiceAccountKey;
                return this;
            }

            /**
             * <p>The name of the connector account bound to qodercli.</p>
             * 
             * <strong>example:</strong>
             * <p>my-connector-key</p>
             */
            public Builder connectorServiceAccountName(String connectorServiceAccountName) {
                this.connectorServiceAccountName = connectorServiceAccountName;
                return this;
            }

            public Configuration build() {
                return new Configuration(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetManagedAgentResponseBody} extends {@link TeaModel}
     *
     * <p>GetManagedAgentResponseBody</p>
     */
    public static class Harness extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("configuration")
        private Configuration configuration;

        @com.aliyun.core.annotation.NameInMap("outdatedInstanceCount")
        private Long outdatedInstanceCount;

        @com.aliyun.core.annotation.NameInMap("type")
        private String type;

        @com.aliyun.core.annotation.NameInMap("version")
        private String version;

        private Harness(Builder builder) {
            this.configuration = builder.configuration;
            this.outdatedInstanceCount = builder.outdatedInstanceCount;
            this.type = builder.type;
            this.version = builder.version;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Harness create() {
            return builder().build();
        }

        /**
         * @return configuration
         */
        public Configuration getConfiguration() {
            return this.configuration;
        }

        /**
         * @return outdatedInstanceCount
         */
        public Long getOutdatedInstanceCount() {
            return this.outdatedInstanceCount;
        }

        /**
         * @return type
         */
        public String getType() {
            return this.type;
        }

        /**
         * @return version
         */
        public String getVersion() {
            return this.version;
        }

        public static final class Builder {
            private Configuration configuration; 
            private Long outdatedInstanceCount; 
            private String type; 
            private String version; 

            private Builder() {
            } 

            private Builder(Harness model) {
                this.configuration = model.configuration;
                this.outdatedInstanceCount = model.outdatedInstanceCount;
                this.type = model.type;
                this.version = model.version;
            } 

            /**
             * <p>The runtime framework configuration.</p>
             */
            public Builder configuration(Configuration configuration) {
                this.configuration = configuration;
                return this;
            }

            /**
             * <p>The total number of instances that are not aligned with the tag of the pool target image.</p>
             * 
             * <strong>example:</strong>
             * <p>2</p>
             */
            public Builder outdatedInstanceCount(Long outdatedInstanceCount) {
                this.outdatedInstanceCount = outdatedInstanceCount;
                return this;
            }

            /**
             * <p>The type of the runtime framework.</p>
             * 
             * <strong>example:</strong>
             * <p>qodercli</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            /**
             * <p>The Harness version corresponding to the pool target image.</p>
             * 
             * <strong>example:</strong>
             * <p>202611031754</p>
             */
            public Builder version(String version) {
                this.version = version;
                return this;
            }

            public Harness build() {
                return new Harness(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetManagedAgentResponseBody} extends {@link TeaModel}
     *
     * <p>GetManagedAgentResponseBody</p>
     */
    public static class AskUser extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("enabled")
        private Boolean enabled;

        private AskUser(Builder builder) {
            this.enabled = builder.enabled;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static AskUser create() {
            return builder().build();
        }

        /**
         * @return enabled
         */
        public Boolean getEnabled() {
            return this.enabled;
        }

        public static final class Builder {
            private Boolean enabled; 

            private Builder() {
            } 

            private Builder(AskUser model) {
                this.enabled = model.enabled;
            } 

            /**
             * <p>Specifies whether to allow the agent to confirm details or collect required information through a form when executing a task. A value of true indicates that the feature is enabled. A value of false indicates that the feature is explicitly disabled. If this parameter is omitted or set to null, it means unspecified and cannot be automatically converted to false.</p>
             */
            public Builder enabled(Boolean enabled) {
                this.enabled = enabled;
                return this;
            }

            public AskUser build() {
                return new AskUser(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetManagedAgentResponseBody} extends {@link TeaModel}
     *
     * <p>GetManagedAgentResponseBody</p>
     */
    public static class Hitl extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("askUser")
        private AskUser askUser;

        private Hitl(Builder builder) {
            this.askUser = builder.askUser;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Hitl create() {
            return builder().build();
        }

        /**
         * @return askUser
         */
        public AskUser getAskUser() {
            return this.askUser;
        }

        public static final class Builder {
            private AskUser askUser; 

            private Builder() {
            } 

            private Builder(Hitl model) {
                this.askUser = model.askUser;
            } 

            /**
             * <p>The optional Agent questioning configuration. An empty object or null is allowed. The default value of enabled is not automatically populated.</p>
             */
            public Builder askUser(AskUser askUser) {
                this.askUser = askUser;
                return this;
            }

            public Hitl build() {
                return new Hitl(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetManagedAgentResponseBody} extends {@link TeaModel}
     *
     * <p>GetManagedAgentResponseBody</p>
     */
    public static class Mapping extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("agentId")
        @com.aliyun.core.annotation.Validation(maxLength = 256)
        private String agentId;

        @com.aliyun.core.annotation.NameInMap("sessionId")
        @com.aliyun.core.annotation.Validation(maxLength = 256)
        private String sessionId;

        @com.aliyun.core.annotation.NameInMap("teamId")
        @com.aliyun.core.annotation.Validation(maxLength = 256)
        private String teamId;

        @com.aliyun.core.annotation.NameInMap("userId")
        @com.aliyun.core.annotation.Validation(maxLength = 256)
        private String userId;

        private Mapping(Builder builder) {
            this.agentId = builder.agentId;
            this.sessionId = builder.sessionId;
            this.teamId = builder.teamId;
            this.userId = builder.userId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Mapping create() {
            return builder().build();
        }

        /**
         * @return agentId
         */
        public String getAgentId() {
            return this.agentId;
        }

        /**
         * @return sessionId
         */
        public String getSessionId() {
            return this.sessionId;
        }

        /**
         * @return teamId
         */
        public String getTeamId() {
            return this.teamId;
        }

        /**
         * @return userId
         */
        public String getUserId() {
            return this.userId;
        }

        public static final class Builder {
            private String agentId; 
            private String sessionId; 
            private String teamId; 
            private String userId; 

            private Builder() {
            } 

            private Builder(Mapping model) {
                this.agentId = model.agentId;
                this.sessionId = model.sessionId;
                this.teamId = model.teamId;
                this.userId = model.userId;
            } 

            /**
             * <p>The optional single-value JSONPath that starts with $ and is up to 256 bytes in length. It is used to extract the memory-isolated agentId from the request body. If it is not configured or not matched, it is omitted.</p>
             * 
             * <strong>example:</strong>
             * <p>$.forwardedProps.customer.agentId</p>
             */
            public Builder agentId(String agentId) {
                this.agentId = agentId;
                return this;
            }

            /**
             * <p>The reserved field that is not consumed by the current runtime. The sessionId is automatically managed by the system. It is an optional single-value JSONPath that starts with $ and is up to 256 bytes in length. The control plane verifies the format, retains the storage and return, and does not project it to the runtime configuration.</p>
             * 
             * <strong>example:</strong>
             * <p>$.threadId</p>
             */
            public Builder sessionId(String sessionId) {
                this.sessionId = sessionId;
                return this;
            }

            /**
             * <p>The optional single-value JSONPath that starts with $ and is up to 256 bytes in length. It is used to extract the memory-isolated teamId from the request body. If it is not configured or not matched, it is omitted.</p>
             * 
             * <strong>example:</strong>
             * <p>$.forwardedProps.customer.teamId</p>
             */
            public Builder teamId(String teamId) {
                this.teamId = teamId;
                return this;
            }

            /**
             * <p>The optional single-value JSONPath that starts with $ and is up to 256 bytes in length. It is used to extract the memory-isolated userId from the request body. If it is not configured or not matched, it is omitted.</p>
             * 
             * <strong>example:</strong>
             * <p>$.forwardedProps.customer.uid</p>
             */
            public Builder userId(String userId) {
                this.userId = userId;
                return this;
            }

            public Mapping build() {
                return new Mapping(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetManagedAgentResponseBody} extends {@link TeaModel}
     *
     * <p>GetManagedAgentResponseBody</p>
     */
    public static class Scope extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("mapping")
        private Mapping mapping;

        @com.aliyun.core.annotation.NameInMap("mode")
        private String mode;

        private Scope(Builder builder) {
            this.mapping = builder.mapping;
            this.mode = builder.mode;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Scope create() {
            return builder().build();
        }

        /**
         * @return mapping
         */
        public Mapping getMapping() {
            return this.mapping;
        }

        /**
         * @return mode
         */
        public String getMode() {
            return this.mode;
        }

        public static final class Builder {
            private Mapping mapping; 
            private String mode; 

            private Builder() {
            } 

            private Builder(Scope model) {
                this.mapping = model.mapping;
                this.mode = model.mode;
            } 

            /**
             * <p>This parameter is valid only when mode is set to custom_mapping. It is prohibited to pass this parameter in other modes, including custom. It extracts agentId, userId, and teamId from the request body by using a single-value JSONPath. sessionId is a reserved field that is not consumed by the current runtime and is automatically managed by the system. If this parameter is omitted, set to null, or set to {}, it is processed according to the none default mode.</p>
             */
            public Builder mapping(Mapping mapping) {
                this.mapping = mapping;
                return this;
            }

            /**
             * <p>The memory scope policy mode. Valid values:</p>
             * <ul>
             * <li>none: the default mode.</li>
             * <li>agent_identity: user authentication.</li>
             * <li>appflow: IM integration.</li>
             * <li>custom: explicit parameter passing.</li>
             * <li>custom_mapping: parameter specification.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>custom</p>
             */
            public Builder mode(String mode) {
                this.mode = mode;
                return this;
            }

            public Scope build() {
                return new Scope(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetManagedAgentResponseBody} extends {@link TeaModel}
     *
     * <p>GetManagedAgentResponseBody</p>
     */
    public static class Memory extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("scope")
        private Scope scope;

        private Memory(Builder builder) {
            this.scope = builder.scope;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Memory create() {
            return builder().build();
        }

        /**
         * @return scope
         */
        public Scope getScope() {
            return this.scope;
        }

        public static final class Builder {
            private Scope scope; 

            private Builder() {
            } 

            private Builder(Memory model) {
                this.scope = model.scope;
            } 

            /**
             * <p>The memory scope configuration of the managed agent, which is projected to spec.memory.scope in agent.yaml.</p>
             */
            public Builder scope(Scope scope) {
                this.scope = scope;
                return this;
            }

            public Memory build() {
                return new Memory(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetManagedAgentResponseBody} extends {@link TeaModel}
     *
     * <p>GetManagedAgentResponseBody</p>
     */
    public static class Quota extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("enabled")
        private Boolean enabled;

        @com.aliyun.core.annotation.NameInMap("limitType")
        private String limitType;

        @com.aliyun.core.annotation.NameInMap("overLimit")
        private Boolean overLimit;

        @com.aliyun.core.annotation.NameInMap("periodType")
        private String periodType;

        @com.aliyun.core.annotation.NameInMap("ruleStatus")
        private String ruleStatus;

        @com.aliyun.core.annotation.NameInMap("usageLimit")
        private Long usageLimit;

        @com.aliyun.core.annotation.NameInMap("usedAmount")
        private Long usedAmount;

        private Quota(Builder builder) {
            this.enabled = builder.enabled;
            this.limitType = builder.limitType;
            this.overLimit = builder.overLimit;
            this.periodType = builder.periodType;
            this.ruleStatus = builder.ruleStatus;
            this.usageLimit = builder.usageLimit;
            this.usedAmount = builder.usedAmount;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Quota create() {
            return builder().build();
        }

        /**
         * @return enabled
         */
        public Boolean getEnabled() {
            return this.enabled;
        }

        /**
         * @return limitType
         */
        public String getLimitType() {
            return this.limitType;
        }

        /**
         * @return overLimit
         */
        public Boolean getOverLimit() {
            return this.overLimit;
        }

        /**
         * @return periodType
         */
        public String getPeriodType() {
            return this.periodType;
        }

        /**
         * @return ruleStatus
         */
        public String getRuleStatus() {
            return this.ruleStatus;
        }

        /**
         * @return usageLimit
         */
        public Long getUsageLimit() {
            return this.usageLimit;
        }

        /**
         * @return usedAmount
         */
        public Long getUsedAmount() {
            return this.usedAmount;
        }

        public static final class Builder {
            private Boolean enabled; 
            private String limitType; 
            private Boolean overLimit; 
            private String periodType; 
            private String ruleStatus; 
            private Long usageLimit; 
            private Long usedAmount; 

            private Builder() {
            } 

            private Builder(Quota model) {
                this.enabled = model.enabled;
                this.limitType = model.limitType;
                this.overLimit = model.overLimit;
                this.periodType = model.periodType;
                this.ruleStatus = model.ruleStatus;
                this.usageLimit = model.usageLimit;
                this.usedAmount = model.usedAmount;
            } 

            /**
             * <p>Specifies whether the quota is enabled. This field is not returned if no quota is configured.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder enabled(Boolean enabled) {
                this.enabled = enabled;
                return this;
            }

            /**
             * <p>The quota limit type. Currently, only token is supported.</p>
             * 
             * <strong>example:</strong>
             * <p>token</p>
             */
            public Builder limitType(String limitType) {
                this.limitType = limitType;
                return this;
            }

            /**
             * <p>Specifies whether the quota is exceeded in the current cycle. This field is read-only and returned by the backend.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder overLimit(Boolean overLimit) {
                this.overLimit = overLimit;
                return this;
            }

            /**
             * <p>The quota statistical period. A value of day indicates daily, and month indicates monthly.</p>
             * 
             * <strong>example:</strong>
             * <p>day</p>
             */
            public Builder periodType(String periodType) {
                this.periodType = periodType;
                return this;
            }

            /**
             * <p>The gateway quota rule status. This field is read-only and returned by the backend.</p>
             * 
             * <strong>example:</strong>
             * <p>ACTIVE</p>
             */
            public Builder ruleStatus(String ruleStatus) {
                this.ruleStatus = ruleStatus;
                return this;
            }

            /**
             * <p>The maximum number of tokens allowed to be consumed in a single cycle.</p>
             * 
             * <strong>example:</strong>
             * <p>1000000</p>
             */
            public Builder usageLimit(Long usageLimit) {
                this.usageLimit = usageLimit;
                return this;
            }

            /**
             * <p>The number of tokens consumed in the current cycle. This field is read-only and returned by the backend.</p>
             * 
             * <strong>example:</strong>
             * <p>12345</p>
             */
            public Builder usedAmount(Long usedAmount) {
                this.usedAmount = usedAmount;
                return this;
            }

            public Quota build() {
                return new Quota(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetManagedAgentResponseBody} extends {@link TeaModel}
     *
     * <p>GetManagedAgentResponseBody</p>
     */
    public static class Model extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("modelConnectionId")
        private String modelConnectionId;

        @com.aliyun.core.annotation.NameInMap("modelName")
        private String modelName;

        @com.aliyun.core.annotation.NameInMap("quota")
        private Quota quota;

        @com.aliyun.core.annotation.NameInMap("thinkingLevel")
        private String thinkingLevel;

        private Model(Builder builder) {
            this.modelConnectionId = builder.modelConnectionId;
            this.modelName = builder.modelName;
            this.quota = builder.quota;
            this.thinkingLevel = builder.thinkingLevel;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Model create() {
            return builder().build();
        }

        /**
         * @return modelConnectionId
         */
        public String getModelConnectionId() {
            return this.modelConnectionId;
        }

        /**
         * @return modelName
         */
        public String getModelName() {
            return this.modelName;
        }

        /**
         * @return quota
         */
        public Quota getQuota() {
            return this.quota;
        }

        /**
         * @return thinkingLevel
         */
        public String getThinkingLevel() {
            return this.thinkingLevel;
        }

        public static final class Builder {
            private String modelConnectionId; 
            private String modelName; 
            private Quota quota; 
            private String thinkingLevel; 

            private Builder() {
            } 

            private Builder(Model model) {
                this.modelConnectionId = model.modelConnectionId;
                this.modelName = model.modelName;
                this.quota = model.quota;
                this.thinkingLevel = model.thinkingLevel;
            } 

            /**
             * <p>The model connection ID.</p>
             * 
             * <strong>example:</strong>
             * <p>mc-1</p>
             */
            public Builder modelConnectionId(String modelConnectionId) {
                this.modelConnectionId = modelConnectionId;
                return this;
            }

            /**
             * <p>The upstream model name.</p>
             * 
             * <strong>example:</strong>
             * <p>qwen-max</p>
             */
            public Builder modelName(String modelName) {
                this.modelName = modelName;
                return this;
            }

            /**
             * <p>The model token quota configuration and usage status for the current cycle. This field is empty if no quota is configured.</p>
             */
            public Builder quota(Quota quota) {
                this.quota = quota;
                return this;
            }

            /**
             * <p>The thinking level. Valid values: off, low, medium, high, xhigh, and max. If not set, the default thinking level (default) is used. In the response, this field may be missing, null, or an empty string, all of which indicate default. The specific effect depends on the support of the selected Harness and model.</p>
             * 
             * <strong>example:</strong>
             * <p>high</p>
             */
            public Builder thinkingLevel(String thinkingLevel) {
                this.thinkingLevel = thinkingLevel;
                return this;
            }

            public Model build() {
                return new Model(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetManagedAgentResponseBody} extends {@link TeaModel}
     *
     * <p>GetManagedAgentResponseBody</p>
     */
    public static class AccessInternet extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("enabled")
        private Boolean enabled;

        private AccessInternet(Builder builder) {
            this.enabled = builder.enabled;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static AccessInternet create() {
            return builder().build();
        }

        /**
         * @return enabled
         */
        public Boolean getEnabled() {
            return this.enabled;
        }

        public static final class Builder {
            private Boolean enabled; 

            private Builder() {
            } 

            private Builder(AccessInternet model) {
                this.enabled = model.enabled;
            } 

            /**
             * <p>Specifies whether Internet access is allowed.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder enabled(Boolean enabled) {
                this.enabled = enabled;
                return this;
            }

            public AccessInternet build() {
                return new AccessInternet(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetManagedAgentResponseBody} extends {@link TeaModel}
     *
     * <p>GetManagedAgentResponseBody</p>
     */
    public static class AccessVpc extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("enabled")
        private Boolean enabled;

        private AccessVpc(Builder builder) {
            this.enabled = builder.enabled;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static AccessVpc create() {
            return builder().build();
        }

        /**
         * @return enabled
         */
        public Boolean getEnabled() {
            return this.enabled;
        }

        public static final class Builder {
            private Boolean enabled; 

            private Builder() {
            } 

            private Builder(AccessVpc model) {
                this.enabled = model.enabled;
            } 

            /**
             * <p>Specifies whether VPC access is allowed.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder enabled(Boolean enabled) {
                this.enabled = enabled;
                return this;
            }

            public AccessVpc build() {
                return new AccessVpc(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetManagedAgentResponseBody} extends {@link TeaModel}
     *
     * <p>GetManagedAgentResponseBody</p>
     */
    public static class Network extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("accessInternet")
        private AccessInternet accessInternet;

        @com.aliyun.core.annotation.NameInMap("accessVpc")
        private AccessVpc accessVpc;

        private Network(Builder builder) {
            this.accessInternet = builder.accessInternet;
            this.accessVpc = builder.accessVpc;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Network create() {
            return builder().build();
        }

        /**
         * @return accessInternet
         */
        public AccessInternet getAccessInternet() {
            return this.accessInternet;
        }

        /**
         * @return accessVpc
         */
        public AccessVpc getAccessVpc() {
            return this.accessVpc;
        }

        public static final class Builder {
            private AccessInternet accessInternet; 
            private AccessVpc accessVpc; 

            private Builder() {
            } 

            private Builder(Network model) {
                this.accessInternet = model.accessInternet;
                this.accessVpc = model.accessVpc;
            } 

            /**
             * <p>The public network access configuration.</p>
             */
            public Builder accessInternet(AccessInternet accessInternet) {
                this.accessInternet = accessInternet;
                return this;
            }

            /**
             * <p>The VPC access configuration.</p>
             */
            public Builder accessVpc(AccessVpc accessVpc) {
                this.accessVpc = accessVpc;
                return this;
            }

            public Network build() {
                return new Network(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetManagedAgentResponseBody} extends {@link TeaModel}
     *
     * <p>GetManagedAgentResponseBody</p>
     */
    public static class OssMounts extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("bucketName")
        private String bucketName;

        @com.aliyun.core.annotation.NameInMap("mountPath")
        private String mountPath;

        @com.aliyun.core.annotation.NameInMap("path")
        private String path;

        @com.aliyun.core.annotation.NameInMap("readOnly")
        private Boolean readOnly;

        private OssMounts(Builder builder) {
            this.bucketName = builder.bucketName;
            this.mountPath = builder.mountPath;
            this.path = builder.path;
            this.readOnly = builder.readOnly;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static OssMounts create() {
            return builder().build();
        }

        /**
         * @return bucketName
         */
        public String getBucketName() {
            return this.bucketName;
        }

        /**
         * @return mountPath
         */
        public String getMountPath() {
            return this.mountPath;
        }

        /**
         * @return path
         */
        public String getPath() {
            return this.path;
        }

        /**
         * @return readOnly
         */
        public Boolean getReadOnly() {
            return this.readOnly;
        }

        public static final class Builder {
            private String bucketName; 
            private String mountPath; 
            private String path; 
            private Boolean readOnly; 

            private Builder() {
            } 

            private Builder(OssMounts model) {
                this.bucketName = model.bucketName;
                this.mountPath = model.mountPath;
                this.path = model.path;
                this.readOnly = model.readOnly;
            } 

            /**
             * <p>The name of the OSS bucket. This is required for each mount item and validated by the backend.</p>
             * 
             * <strong>example:</strong>
             * <p>bucket-001</p>
             */
            public Builder bucketName(String bucketName) {
                this.bucketName = bucketName;
                return this;
            }

            /**
             * <p>The absolute mount path in the container, such as /data/train. Mount targets must not be duplicated or form parent-child overwrites, and must avoid platform-reserved directories.</p>
             * 
             * <strong>example:</strong>
             * <p>/mnt/oss/datasets</p>
             */
            public Builder mountPath(String mountPath) {
                this.mountPath = mountPath;
                return this;
            }

            /**
             * <p>The non-empty relative directory prefix in the currently configured bucket.</p>
             * 
             * <strong>example:</strong>
             * <p>datasets</p>
             */
            public Builder path(String path) {
                this.path = path;
                return this;
            }

            /**
             * <p>Specifies whether the mount is read-only. If not specified, the default value is false.</p>
             */
            public Builder readOnly(Boolean readOnly) {
                this.readOnly = readOnly;
                return this;
            }

            public OssMounts build() {
                return new OssMounts(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetManagedAgentResponseBody} extends {@link TeaModel}
     *
     * <p>GetManagedAgentResponseBody</p>
     */
    public static class PromptVariables extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("defaultValue")
        private String defaultValue;

        @com.aliyun.core.annotation.NameInMap("description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("name")
        private String name;

        private PromptVariables(Builder builder) {
            this.defaultValue = builder.defaultValue;
            this.description = builder.description;
            this.name = builder.name;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static PromptVariables create() {
            return builder().build();
        }

        /**
         * @return defaultValue
         */
        public String getDefaultValue() {
            return this.defaultValue;
        }

        /**
         * @return description
         */
        public String getDescription() {
            return this.description;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        public static final class Builder {
            private String defaultValue; 
            private String description; 
            private String name; 

            private Builder() {
            } 

            private Builder(PromptVariables model) {
                this.defaultValue = model.defaultValue;
                this.description = model.description;
                this.name = model.name;
            } 

            /**
             * <p>The default value.</p>
             * 
             * <strong>example:</strong>
             * <p>default</p>
             */
            public Builder defaultValue(String defaultValue) {
                this.defaultValue = defaultValue;
                return this;
            }

            /**
             * <p>The variable description.</p>
             * 
             * <strong>example:</strong>
             * <p>desc</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>The variable name.</p>
             * 
             * <strong>example:</strong>
             * <p>brand</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            public PromptVariables build() {
                return new PromptVariables(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetManagedAgentResponseBody} extends {@link TeaModel}
     *
     * <p>GetManagedAgentResponseBody</p>
     */
    public static class Compute extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("computeClass")
        @com.aliyun.core.annotation.Validation(required = true)
        private String computeClass;

        private Compute(Builder builder) {
            this.computeClass = builder.computeClass;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Compute create() {
            return builder().build();
        }

        /**
         * @return computeClass
         */
        public String getComputeClass() {
            return this.computeClass;
        }

        public static final class Builder {
            private String computeClass; 

            private Builder() {
            } 

            private Builder(Compute model) {
                this.computeClass = model.computeClass;
            } 

            /**
             * <p>The compute class.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>STANDARD</p>
             */
            public Builder computeClass(String computeClass) {
                this.computeClass = computeClass;
                return this;
            }

            public Compute build() {
                return new Compute(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetManagedAgentResponseBody} extends {@link TeaModel}
     *
     * <p>GetManagedAgentResponseBody</p>
     */
    public static class Hpa extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("enabled")
        private Boolean enabled;

        @com.aliyun.core.annotation.NameInMap("maxConcurrentSessionsPerSandbox")
        @com.aliyun.core.annotation.Validation(maximum = 2147483647, minimum = 1)
        private Integer maxConcurrentSessionsPerSandbox;

        @com.aliyun.core.annotation.NameInMap("maxSandboxCount")
        private Integer maxSandboxCount;

        @com.aliyun.core.annotation.NameInMap("minSandboxCount")
        private Integer minSandboxCount;

        @com.aliyun.core.annotation.NameInMap("sessionTtlSeconds")
        @com.aliyun.core.annotation.Validation(maximum = 2147483647, minimum = 1)
        private Integer sessionTtlSeconds;

        private Hpa(Builder builder) {
            this.enabled = builder.enabled;
            this.maxConcurrentSessionsPerSandbox = builder.maxConcurrentSessionsPerSandbox;
            this.maxSandboxCount = builder.maxSandboxCount;
            this.minSandboxCount = builder.minSandboxCount;
            this.sessionTtlSeconds = builder.sessionTtlSeconds;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Hpa create() {
            return builder().build();
        }

        /**
         * @return enabled
         */
        public Boolean getEnabled() {
            return this.enabled;
        }

        /**
         * @return maxConcurrentSessionsPerSandbox
         */
        public Integer getMaxConcurrentSessionsPerSandbox() {
            return this.maxConcurrentSessionsPerSandbox;
        }

        /**
         * @return maxSandboxCount
         */
        public Integer getMaxSandboxCount() {
            return this.maxSandboxCount;
        }

        /**
         * @return minSandboxCount
         */
        public Integer getMinSandboxCount() {
            return this.minSandboxCount;
        }

        /**
         * @return sessionTtlSeconds
         */
        public Integer getSessionTtlSeconds() {
            return this.sessionTtlSeconds;
        }

        public static final class Builder {
            private Boolean enabled; 
            private Integer maxConcurrentSessionsPerSandbox; 
            private Integer maxSandboxCount; 
            private Integer minSandboxCount; 
            private Integer sessionTtlSeconds; 

            private Builder() {
            } 

            private Builder(Hpa model) {
                this.enabled = model.enabled;
                this.maxConcurrentSessionsPerSandbox = model.maxConcurrentSessionsPerSandbox;
                this.maxSandboxCount = model.maxSandboxCount;
                this.minSandboxCount = model.minSandboxCount;
                this.sessionTtlSeconds = model.sessionTtlSeconds;
            } 

            /**
             * <p>Specifies whether elastic auto-scaling is enabled in the current configuration.</p>
             */
            public Builder enabled(Boolean enabled) {
                this.enabled = enabled;
                return this;
            }

            /**
             * <p>The maximum number of concurrent sessions per instance in the current configuration.</p>
             * 
             * <strong>example:</strong>
             * <p>5</p>
             */
            public Builder maxConcurrentSessionsPerSandbox(Integer maxConcurrentSessionsPerSandbox) {
                this.maxConcurrentSessionsPerSandbox = maxConcurrentSessionsPerSandbox;
                return this;
            }

            /**
             * <p>The upper limit of the number of instances in the current configuration.</p>
             * 
             * <strong>example:</strong>
             * <p>3</p>
             */
            public Builder maxSandboxCount(Integer maxSandboxCount) {
                this.maxSandboxCount = maxSandboxCount;
                return this;
            }

            /**
             * <p>The lower limit of the number of instances in the current configuration.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder minSandboxCount(Integer minSandboxCount) {
                this.minSandboxCount = minSandboxCount;
                return this;
            }

            /**
             * <p>The maximum idle time for a session in the current configuration, in seconds.</p>
             * 
             * <strong>example:</strong>
             * <p>3600</p>
             */
            public Builder sessionTtlSeconds(Integer sessionTtlSeconds) {
                this.sessionTtlSeconds = sessionTtlSeconds;
                return this;
            }

            public Hpa build() {
                return new Hpa(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetManagedAgentResponseBody} extends {@link TeaModel}
     *
     * <p>GetManagedAgentResponseBody</p>
     */
    public static class SessionPolicy extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("headerName")
        private String headerName;

        @com.aliyun.core.annotation.NameInMap("type")
        @com.aliyun.core.annotation.Validation(required = true)
        private String type;

        private SessionPolicy(Builder builder) {
            this.headerName = builder.headerName;
            this.type = builder.type;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static SessionPolicy create() {
            return builder().build();
        }

        /**
         * @return headerName
         */
        public String getHeaderName() {
            return this.headerName;
        }

        /**
         * @return type
         */
        public String getType() {
            return this.type;
        }

        public static final class Builder {
            private String headerName; 
            private String type; 

            private Builder() {
            } 

            private Builder(SessionPolicy model) {
                this.headerName = model.headerName;
                this.type = model.type;
            } 

            /**
             * <p>The name of the HTTP header used for session affinity. This takes effect when sessionPolicy.type is set to ISOLATED_HEADER_FIELD.</p>
             * 
             * <strong>example:</strong>
             * <p>X-Session-Id</p>
             */
            public Builder headerName(String headerName) {
                this.headerName = headerName;
                return this;
            }

            /**
             * <p>The session policy type.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>DISABLED</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            public SessionPolicy build() {
                return new SessionPolicy(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetManagedAgentResponseBody} extends {@link TeaModel}
     *
     * <p>GetManagedAgentResponseBody</p>
     */
    public static class Runtime extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("compute")
        @com.aliyun.core.annotation.Validation(required = true)
        private Compute compute;

        @com.aliyun.core.annotation.NameInMap("hpa")
        private Hpa hpa;

        @com.aliyun.core.annotation.NameInMap("sessionPolicy")
        @com.aliyun.core.annotation.Validation(required = true)
        private SessionPolicy sessionPolicy;

        private Runtime(Builder builder) {
            this.compute = builder.compute;
            this.hpa = builder.hpa;
            this.sessionPolicy = builder.sessionPolicy;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Runtime create() {
            return builder().build();
        }

        /**
         * @return compute
         */
        public Compute getCompute() {
            return this.compute;
        }

        /**
         * @return hpa
         */
        public Hpa getHpa() {
            return this.hpa;
        }

        /**
         * @return sessionPolicy
         */
        public SessionPolicy getSessionPolicy() {
            return this.sessionPolicy;
        }

        public static final class Builder {
            private Compute compute; 
            private Hpa hpa; 
            private SessionPolicy sessionPolicy; 

            private Builder() {
            } 

            private Builder(Runtime model) {
                this.compute = model.compute;
                this.hpa = model.hpa;
                this.sessionPolicy = model.sessionPolicy;
            } 

            /**
             * <p>The compute configuration.</p>
             * <p>This parameter is required.</p>
             */
            public Builder compute(Compute compute) {
                this.compute = compute;
                return this;
            }

            /**
             * <p>The sandbox auto-scaling and session configuration.</p>
             */
            public Builder hpa(Hpa hpa) {
                this.hpa = hpa;
                return this;
            }

            /**
             * <p>The session policy configuration.</p>
             * <p>This parameter is required.</p>
             */
            public Builder sessionPolicy(SessionPolicy sessionPolicy) {
                this.sessionPolicy = sessionPolicy;
                return this;
            }

            public Runtime build() {
                return new Runtime(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetManagedAgentResponseBody} extends {@link TeaModel}
     *
     * <p>GetManagedAgentResponseBody</p>
     */
    public static class SkillsVersionSelector extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("type")
        private String type;

        @com.aliyun.core.annotation.NameInMap("value")
        private String value;

        private SkillsVersionSelector(Builder builder) {
            this.type = builder.type;
            this.value = builder.value;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static SkillsVersionSelector create() {
            return builder().build();
        }

        /**
         * @return type
         */
        public String getType() {
            return this.type;
        }

        /**
         * @return value
         */
        public String getValue() {
            return this.value;
        }

        public static final class Builder {
            private String type; 
            private String value; 

            private Builder() {
            } 

            private Builder(SkillsVersionSelector model) {
                this.type = model.type;
                this.value = model.value;
            } 

            /**
             * <p>The type of the version selector. Valid values: LABEL (selects by tag) and VERSION (selects by specific version).</p>
             * 
             * <strong>example:</strong>
             * <p>LABEL</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            /**
             * <p>The value of the selector. For LABEL, it is the tag name (such as latest). For VERSION, it is the specific version number.</p>
             * 
             * <strong>example:</strong>
             * <p>latest</p>
             */
            public Builder value(String value) {
                this.value = value;
                return this;
            }

            public SkillsVersionSelector build() {
                return new SkillsVersionSelector(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetManagedAgentResponseBody} extends {@link TeaModel}
     *
     * <p>GetManagedAgentResponseBody</p>
     */
    public static class Skills extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("appliedVersion")
        private String appliedVersion;

        @com.aliyun.core.annotation.NameInMap("fromTemplate")
        private Boolean fromTemplate;

        @com.aliyun.core.annotation.NameInMap("name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("resolvedVersion")
        private String resolvedVersion;

        @com.aliyun.core.annotation.NameInMap("sourceType")
        private String sourceType;

        @com.aliyun.core.annotation.NameInMap("version")
        private String version;

        @com.aliyun.core.annotation.NameInMap("versionSelector")
        private SkillsVersionSelector versionSelector;

        private Skills(Builder builder) {
            this.appliedVersion = builder.appliedVersion;
            this.fromTemplate = builder.fromTemplate;
            this.name = builder.name;
            this.resolvedVersion = builder.resolvedVersion;
            this.sourceType = builder.sourceType;
            this.version = builder.version;
            this.versionSelector = builder.versionSelector;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Skills create() {
            return builder().build();
        }

        /**
         * @return appliedVersion
         */
        public String getAppliedVersion() {
            return this.appliedVersion;
        }

        /**
         * @return fromTemplate
         */
        public Boolean getFromTemplate() {
            return this.fromTemplate;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return resolvedVersion
         */
        public String getResolvedVersion() {
            return this.resolvedVersion;
        }

        /**
         * @return sourceType
         */
        public String getSourceType() {
            return this.sourceType;
        }

        /**
         * @return version
         */
        public String getVersion() {
            return this.version;
        }

        /**
         * @return versionSelector
         */
        public SkillsVersionSelector getVersionSelector() {
            return this.versionSelector;
        }

        public static final class Builder {
            private String appliedVersion; 
            private Boolean fromTemplate; 
            private String name; 
            private String resolvedVersion; 
            private String sourceType; 
            private String version; 
            private SkillsVersionSelector versionSelector; 

            private Builder() {
            } 

            private Builder(Skills model) {
                this.appliedVersion = model.appliedVersion;
                this.fromTemplate = model.fromTemplate;
                this.name = model.name;
                this.resolvedVersion = model.resolvedVersion;
                this.sourceType = model.sourceType;
                this.version = model.version;
                this.versionSelector = model.versionSelector;
            } 

            /**
             * <p>The effective version at runtime. This field is read-only.</p>
             * 
             * <strong>example:</strong>
             * <p>1.0.0</p>
             */
            public Builder appliedVersion(String appliedVersion) {
                this.appliedVersion = appliedVersion;
                return this;
            }

            /**
             * <p>Indicates whether the skill is from a fixed template. This field is read-only, and template items cannot be removed.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder fromTemplate(Boolean fromTemplate) {
                this.fromTemplate = fromTemplate;
                return this;
            }

            /**
             * <p>The name of the skill.</p>
             * 
             * <strong>example:</strong>
             * <p>code-analysis</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The current target version. This field is read-only.</p>
             * 
             * <strong>example:</strong>
             * <p>1.0.0</p>
             */
            public Builder resolvedVersion(String resolvedVersion) {
                this.resolvedVersion = resolvedVersion;
                return this;
            }

            /**
             * <p>The source type of the skill. Valid values: REFERENCE (references an AI Registry asset) and STATIC (statically provided with the deployment artifact).</p>
             * 
             * <strong>example:</strong>
             * <p>REFERENCE</p>
             */
            public Builder sourceType(String sourceType) {
                this.sourceType = sourceType;
                return this;
            }

            /**
             * <p>The current target version for compatibility with legacy clients. New clients use resolvedVersion and determine the effective runtime version based on appliedVersion.</p>
             * 
             * <strong>example:</strong>
             * <p>1.0.0</p>
             */
            public Builder version(String version) {
                this.version = version;
                return this;
            }

            /**
             * <p>The version selector for the skill reference. Supports LABEL for tags and VERSION for specific versions. If omitted, LABEL/latest is used. Selectors are not provided for STATIC sources.</p>
             */
            public Builder versionSelector(SkillsVersionSelector versionSelector) {
                this.versionSelector = versionSelector;
                return this;
            }

            public Skills build() {
                return new Skills(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetManagedAgentResponseBody} extends {@link TeaModel}
     *
     * <p>GetManagedAgentResponseBody</p>
     */
    public static class SubAgentsSkills extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("version")
        private String version;

        private SubAgentsSkills(Builder builder) {
            this.name = builder.name;
            this.version = builder.version;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static SubAgentsSkills create() {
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

            private Builder(SubAgentsSkills model) {
                this.name = model.name;
                this.version = model.version;
            } 

            /**
             * <p>The name of the skill.</p>
             * 
             * <strong>example:</strong>
             * <p>web-search</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The version of the skill.</p>
             * 
             * <strong>example:</strong>
             * <p>1.0.0</p>
             */
            public Builder version(String version) {
                this.version = version;
                return this;
            }

            public SubAgentsSkills build() {
                return new SubAgentsSkills(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetManagedAgentResponseBody} extends {@link TeaModel}
     *
     * <p>GetManagedAgentResponseBody</p>
     */
    public static class SubAgents extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("instruction")
        @com.aliyun.core.annotation.Validation(required = true)
        private String instruction;

        @com.aliyun.core.annotation.NameInMap("name")
        @com.aliyun.core.annotation.Validation(required = true)
        private String name;

        @com.aliyun.core.annotation.NameInMap("skills")
        private java.util.List<SubAgentsSkills> skills;

        private SubAgents(Builder builder) {
            this.instruction = builder.instruction;
            this.name = builder.name;
            this.skills = builder.skills;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static SubAgents create() {
            return builder().build();
        }

        /**
         * @return instruction
         */
        public String getInstruction() {
            return this.instruction;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return skills
         */
        public java.util.List<SubAgentsSkills> getSkills() {
            return this.skills;
        }

        public static final class Builder {
            private String instruction; 
            private String name; 
            private java.util.List<SubAgentsSkills> skills; 

            private Builder() {
            } 

            private Builder(SubAgents model) {
                this.instruction = model.instruction;
                this.name = model.name;
                this.skills = model.skills;
            } 

            /**
             * <p>The instruction of the sub-agent.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>Review the code</p>
             */
            public Builder instruction(String instruction) {
                this.instruction = instruction;
                return this;
            }

            /**
             * <p>The name of the sub-agent.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>reviewer-agent</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The list of sub-agent skills.</p>
             */
            public Builder skills(java.util.List<SubAgentsSkills> skills) {
                this.skills = skills;
                return this;
            }

            public SubAgents build() {
                return new SubAgents(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetManagedAgentResponseBody} extends {@link TeaModel}
     *
     * <p>GetManagedAgentResponseBody</p>
     */
    public static class AiRegistry extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("name")
        @com.aliyun.core.annotation.Validation(required = true)
        private String name;

        @com.aliyun.core.annotation.NameInMap("version")
        private String version;

        private AiRegistry(Builder builder) {
            this.name = builder.name;
            this.version = builder.version;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static AiRegistry create() {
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

            private Builder(AiRegistry model) {
                this.name = model.name;
                this.version = model.version;
            } 

            /**
             * <p>The name of the template in the AI registry.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>code-review-template</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The version of the template in the AI registry.</p>
             * 
             * <strong>example:</strong>
             * <p>1.0.0</p>
             */
            public Builder version(String version) {
                this.version = version;
                return this;
            }

            public AiRegistry build() {
                return new AiRegistry(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetManagedAgentResponseBody} extends {@link TeaModel}
     *
     * <p>GetManagedAgentResponseBody</p>
     */
    public static class Template extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("aiRegistry")
        private AiRegistry aiRegistry;

        private Template(Builder builder) {
            this.aiRegistry = builder.aiRegistry;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Template create() {
            return builder().build();
        }

        /**
         * @return aiRegistry
         */
        public AiRegistry getAiRegistry() {
            return this.aiRegistry;
        }

        public static final class Builder {
            private AiRegistry aiRegistry; 

            private Builder() {
            } 

            private Builder(Template model) {
                this.aiRegistry = model.aiRegistry;
            } 

            /**
             * <p>The AI registry template configuration.</p>
             */
            public Builder aiRegistry(AiRegistry aiRegistry) {
                this.aiRegistry = aiRegistry;
                return this;
            }

            public Template build() {
                return new Template(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetManagedAgentResponseBody} extends {@link TeaModel}
     *
     * <p>GetManagedAgentResponseBody</p>
     */
    public static class Tools extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("name")
        @com.aliyun.core.annotation.Validation(required = true)
        private String name;

        @com.aliyun.core.annotation.NameInMap("type")
        @com.aliyun.core.annotation.Validation(required = true)
        private String type;

        private Tools(Builder builder) {
            this.name = builder.name;
            this.type = builder.type;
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
         * @return type
         */
        public String getType() {
            return this.type;
        }

        public static final class Builder {
            private String name; 
            private String type; 

            private Builder() {
            } 

            private Builder(Tools model) {
                this.name = model.name;
                this.type = model.type;
            } 

            /**
             * <p>The name of the tool.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>code-reviewer</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The type of the tool.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>MCP</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            public Tools build() {
                return new Tools(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetManagedAgentResponseBody} extends {@link TeaModel}
     *
     * <p>GetManagedAgentResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("accessMode")
        private String accessMode;

        @com.aliyun.core.annotation.NameInMap("accessScope")
        private String accessScope;

        @com.aliyun.core.annotation.NameInMap("agentId")
        private String agentId;

        @com.aliyun.core.annotation.NameInMap("agenticFsMounts")
        private java.util.List<AgenticFsMounts> agenticFsMounts;

        @com.aliyun.core.annotation.NameInMap("configuredSkills")
        private java.util.List<ConfiguredSkills> configuredSkills;

        @com.aliyun.core.annotation.NameInMap("contextConfiguration")
        private ContextConfiguration contextConfiguration;

        @com.aliyun.core.annotation.NameInMap("createMode")
        private String createMode;

        @com.aliyun.core.annotation.NameInMap("createdAt")
        private String createdAt;

        @com.aliyun.core.annotation.NameInMap("deployType")
        private String deployType;

        @com.aliyun.core.annotation.NameInMap("description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("effectiveContextConfiguration")
        private EffectiveContextConfiguration effectiveContextConfiguration;

        @com.aliyun.core.annotation.NameInMap("environment")
        private Environment environment;

        @com.aliyun.core.annotation.NameInMap("harness")
        private Harness harness;

        @com.aliyun.core.annotation.NameInMap("hitl")
        private Hitl hitl;

        @com.aliyun.core.annotation.NameInMap("instruction")
        private String instruction;

        @com.aliyun.core.annotation.NameInMap("latestSpecVersion")
        private Long latestSpecVersion;

        @com.aliyun.core.annotation.NameInMap("latestVersionStatus")
        private String latestVersionStatus;

        @com.aliyun.core.annotation.NameInMap("memory")
        private Memory memory;

        @com.aliyun.core.annotation.NameInMap("model")
        private Model model;

        @com.aliyun.core.annotation.NameInMap("name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("network")
        private Network network;

        @com.aliyun.core.annotation.NameInMap("ossMounts")
        private java.util.List<OssMounts> ossMounts;

        @com.aliyun.core.annotation.NameInMap("promptVariables")
        private java.util.List<PromptVariables> promptVariables;

        @com.aliyun.core.annotation.NameInMap("regionId")
        private String regionId;

        @com.aliyun.core.annotation.NameInMap("runtime")
        private Runtime runtime;

        @com.aliyun.core.annotation.NameInMap("sandboxPhaseCounts")
        private java.util.Map<String, Long> sandboxPhaseCounts;

        @com.aliyun.core.annotation.NameInMap("skills")
        private java.util.List<Skills> skills;

        @com.aliyun.core.annotation.NameInMap("status")
        private String status;

        @com.aliyun.core.annotation.NameInMap("subAgents")
        private java.util.List<SubAgents> subAgents;

        @com.aliyun.core.annotation.NameInMap("template")
        private Template template;

        @com.aliyun.core.annotation.NameInMap("tools")
        private java.util.List<Tools> tools;

        @com.aliyun.core.annotation.NameInMap("updatedAt")
        private String updatedAt;

        @com.aliyun.core.annotation.NameInMap("workspaceId")
        private String workspaceId;

        private Data(Builder builder) {
            this.accessMode = builder.accessMode;
            this.accessScope = builder.accessScope;
            this.agentId = builder.agentId;
            this.agenticFsMounts = builder.agenticFsMounts;
            this.configuredSkills = builder.configuredSkills;
            this.contextConfiguration = builder.contextConfiguration;
            this.createMode = builder.createMode;
            this.createdAt = builder.createdAt;
            this.deployType = builder.deployType;
            this.description = builder.description;
            this.effectiveContextConfiguration = builder.effectiveContextConfiguration;
            this.environment = builder.environment;
            this.harness = builder.harness;
            this.hitl = builder.hitl;
            this.instruction = builder.instruction;
            this.latestSpecVersion = builder.latestSpecVersion;
            this.latestVersionStatus = builder.latestVersionStatus;
            this.memory = builder.memory;
            this.model = builder.model;
            this.name = builder.name;
            this.network = builder.network;
            this.ossMounts = builder.ossMounts;
            this.promptVariables = builder.promptVariables;
            this.regionId = builder.regionId;
            this.runtime = builder.runtime;
            this.sandboxPhaseCounts = builder.sandboxPhaseCounts;
            this.skills = builder.skills;
            this.status = builder.status;
            this.subAgents = builder.subAgents;
            this.template = builder.template;
            this.tools = builder.tools;
            this.updatedAt = builder.updatedAt;
            this.workspaceId = builder.workspaceId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return accessMode
         */
        public String getAccessMode() {
            return this.accessMode;
        }

        /**
         * @return accessScope
         */
        public String getAccessScope() {
            return this.accessScope;
        }

        /**
         * @return agentId
         */
        public String getAgentId() {
            return this.agentId;
        }

        /**
         * @return agenticFsMounts
         */
        public java.util.List<AgenticFsMounts> getAgenticFsMounts() {
            return this.agenticFsMounts;
        }

        /**
         * @return configuredSkills
         */
        public java.util.List<ConfiguredSkills> getConfiguredSkills() {
            return this.configuredSkills;
        }

        /**
         * @return contextConfiguration
         */
        public ContextConfiguration getContextConfiguration() {
            return this.contextConfiguration;
        }

        /**
         * @return createMode
         */
        public String getCreateMode() {
            return this.createMode;
        }

        /**
         * @return createdAt
         */
        public String getCreatedAt() {
            return this.createdAt;
        }

        /**
         * @return deployType
         */
        public String getDeployType() {
            return this.deployType;
        }

        /**
         * @return description
         */
        public String getDescription() {
            return this.description;
        }

        /**
         * @return effectiveContextConfiguration
         */
        public EffectiveContextConfiguration getEffectiveContextConfiguration() {
            return this.effectiveContextConfiguration;
        }

        /**
         * @return environment
         */
        public Environment getEnvironment() {
            return this.environment;
        }

        /**
         * @return harness
         */
        public Harness getHarness() {
            return this.harness;
        }

        /**
         * @return hitl
         */
        public Hitl getHitl() {
            return this.hitl;
        }

        /**
         * @return instruction
         */
        public String getInstruction() {
            return this.instruction;
        }

        /**
         * @return latestSpecVersion
         */
        public Long getLatestSpecVersion() {
            return this.latestSpecVersion;
        }

        /**
         * @return latestVersionStatus
         */
        public String getLatestVersionStatus() {
            return this.latestVersionStatus;
        }

        /**
         * @return memory
         */
        public Memory getMemory() {
            return this.memory;
        }

        /**
         * @return model
         */
        public Model getModel() {
            return this.model;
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
         * @return ossMounts
         */
        public java.util.List<OssMounts> getOssMounts() {
            return this.ossMounts;
        }

        /**
         * @return promptVariables
         */
        public java.util.List<PromptVariables> getPromptVariables() {
            return this.promptVariables;
        }

        /**
         * @return regionId
         */
        public String getRegionId() {
            return this.regionId;
        }

        /**
         * @return runtime
         */
        public Runtime getRuntime() {
            return this.runtime;
        }

        /**
         * @return sandboxPhaseCounts
         */
        public java.util.Map<String, Long> getSandboxPhaseCounts() {
            return this.sandboxPhaseCounts;
        }

        /**
         * @return skills
         */
        public java.util.List<Skills> getSkills() {
            return this.skills;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        /**
         * @return subAgents
         */
        public java.util.List<SubAgents> getSubAgents() {
            return this.subAgents;
        }

        /**
         * @return template
         */
        public Template getTemplate() {
            return this.template;
        }

        /**
         * @return tools
         */
        public java.util.List<Tools> getTools() {
            return this.tools;
        }

        /**
         * @return updatedAt
         */
        public String getUpdatedAt() {
            return this.updatedAt;
        }

        /**
         * @return workspaceId
         */
        public String getWorkspaceId() {
            return this.workspaceId;
        }

        public static final class Builder {
            private String accessMode; 
            private String accessScope; 
            private String agentId; 
            private java.util.List<AgenticFsMounts> agenticFsMounts; 
            private java.util.List<ConfiguredSkills> configuredSkills; 
            private ContextConfiguration contextConfiguration; 
            private String createMode; 
            private String createdAt; 
            private String deployType; 
            private String description; 
            private EffectiveContextConfiguration effectiveContextConfiguration; 
            private Environment environment; 
            private Harness harness; 
            private Hitl hitl; 
            private String instruction; 
            private Long latestSpecVersion; 
            private String latestVersionStatus; 
            private Memory memory; 
            private Model model; 
            private String name; 
            private Network network; 
            private java.util.List<OssMounts> ossMounts; 
            private java.util.List<PromptVariables> promptVariables; 
            private String regionId; 
            private Runtime runtime; 
            private java.util.Map<String, Long> sandboxPhaseCounts; 
            private java.util.List<Skills> skills; 
            private String status; 
            private java.util.List<SubAgents> subAgents; 
            private Template template; 
            private java.util.List<Tools> tools; 
            private String updatedAt; 
            private String workspaceId; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.accessMode = model.accessMode;
                this.accessScope = model.accessScope;
                this.agentId = model.agentId;
                this.agenticFsMounts = model.agenticFsMounts;
                this.configuredSkills = model.configuredSkills;
                this.contextConfiguration = model.contextConfiguration;
                this.createMode = model.createMode;
                this.createdAt = model.createdAt;
                this.deployType = model.deployType;
                this.description = model.description;
                this.effectiveContextConfiguration = model.effectiveContextConfiguration;
                this.environment = model.environment;
                this.harness = model.harness;
                this.hitl = model.hitl;
                this.instruction = model.instruction;
                this.latestSpecVersion = model.latestSpecVersion;
                this.latestVersionStatus = model.latestVersionStatus;
                this.memory = model.memory;
                this.model = model.model;
                this.name = model.name;
                this.network = model.network;
                this.ossMounts = model.ossMounts;
                this.promptVariables = model.promptVariables;
                this.regionId = model.regionId;
                this.runtime = model.runtime;
                this.sandboxPhaseCounts = model.sandboxPhaseCounts;
                this.skills = model.skills;
                this.status = model.status;
                this.subAgents = model.subAgents;
                this.template = model.template;
                this.tools = model.tools;
                this.updatedAt = model.updatedAt;
                this.workspaceId = model.workspaceId;
            } 

            /**
             * <p>The inbound access method.</p>
             * 
             * <strong>example:</strong>
             * <p>API_KEY</p>
             */
            public Builder accessMode(String accessMode) {
                this.accessMode = accessMode;
                return this;
            }

            /**
             * <p>The user access scope.</p>
             * 
             * <strong>example:</strong>
             * <p>ALL</p>
             */
            public Builder accessScope(String accessScope) {
                this.accessScope = accessScope;
                return this;
            }

            /**
             * <p>The ID of the managed Harness agent.</p>
             * 
             * <strong>example:</strong>
             * <p>agent-1</p>
             */
            public Builder agentId(String agentId) {
                this.agentId = agentId;
                return this;
            }

            /**
             * <p>The NAS storage mount configuration. Currently, the AgenticFS type is supported, which is used to mount file directories in access points to agent runtime instances. A maximum of 10 NAS mounts are allowed in total with ossMounts.</p>
             */
            public Builder agenticFsMounts(java.util.List<AgenticFsMounts> agenticFsMounts) {
                this.agenticFsMounts = agenticFsMounts;
                return this;
            }

            /**
             * <p>The explicitly configured skills.</p>
             */
            public Builder configuredSkills(java.util.List<ConfiguredSkills> configuredSkills) {
                this.configuredSkills = configuredSkills;
                return this;
            }

            /**
             * <p>The accepted target configuration of the managed agent, which does not indicate that the runtime configuration has taken effect. The detail responses of CreateManagedAgent, UpdateManagedAgent, and GetManagedAgent use this field. The configuration in a fixed version represents the configuration snapshot saved for that version. A returned object with enabled:false indicates that the configuration is disabled. A missing entire object indicates that the response does not provide the configuration.</p>
             */
            public Builder contextConfiguration(ContextConfiguration contextConfiguration) {
                this.contextConfiguration = contextConfiguration;
                return this;
            }

            /**
             * <p>The creation mode.</p>
             * 
             * <strong>example:</strong>
             * <p>Managed</p>
             */
            public Builder createMode(String createMode) {
                this.createMode = createMode;
                return this;
            }

            /**
             * <p>The creation time in RFC 3339 format.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-01-01T00:00:00Z</p>
             */
            public Builder createdAt(String createdAt) {
                this.createdAt = createdAt;
                return this;
            }

            /**
             * <p>The deployment type.</p>
             * 
             * <strong>example:</strong>
             * <p>Managed</p>
             */
            public Builder deployType(String deployType) {
                this.deployType = deployType;
                return this;
            }

            /**
             * <p>The description of the managed Harness agent.</p>
             * 
             * <strong>example:</strong>
             * <p>Agent for code review</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>Read-only. It is provided only by GetManagedAgent when an effective version exists, corresponding to the configuration snapshot of effectiveSpecVersion. When a new version is being prepared or fails to be released, it remains the original effective configuration. It is not returned before the first time it takes effect, or in the configuration of CreateManagedAgent, UpdateManagedAgent, and fixed versions. Omission does not mean it is disabled, and the client cannot automatically supplement it as enabled:false.</p>
             */
            public Builder effectiveContextConfiguration(EffectiveContextConfiguration effectiveContextConfiguration) {
                this.effectiveContextConfiguration = effectiveContextConfiguration;
                return this;
            }

            /**
             * <p>The environment configuration information.</p>
             */
            public Builder environment(Environment environment) {
                this.environment = environment;
                return this;
            }

            /**
             * <p>The agent runtime framework.</p>
             */
            public Builder harness(Harness harness) {
                this.harness = harness;
                return this;
            }

            /**
             * <p>The saved human-in-the-loop (HITL) configuration of the managed agent. The CreateManagedAgent, UpdateManagedAgent, and GetManagedAgent operations return askUser.enabled through this field. A missing object or a null value does not mean it is explicitly disabled. This field does not indicate that the runtime configuration has taken effect.</p>
             */
            public Builder hitl(Hitl hitl) {
                this.hitl = hitl;
                return this;
            }

            /**
             * <p>The agent instruction used to guide the behavior of the agent.</p>
             * 
             * <strong>example:</strong>
             * <p>You are a code review assistant</p>
             */
            public Builder instruction(String instruction) {
                this.instruction = instruction;
                return this;
            }

            /**
             * <p>The latest specification version number.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder latestSpecVersion(Long latestSpecVersion) {
                this.latestSpecVersion = latestSpecVersion;
                return this;
            }

            /**
             * <p>The status of the latest version.</p>
             * 
             * <strong>example:</strong>
             * <p>succeeded</p>
             */
            public Builder latestVersionStatus(String latestVersionStatus) {
                this.latestVersionStatus = latestVersionStatus;
                return this;
            }

            /**
             * <p>The saved memory scope configuration (memory.scope) of the managed agent, which is returned by the CreateManagedAgent, UpdateManagedAgent, and GetManagedAgent operations. This field reflects the target configuration saved in the control plane and does not indicate that the runtime configuration has taken effect.</p>
             */
            public Builder memory(Memory memory) {
                this.memory = memory;
                return this;
            }

            /**
             * <p>The model configuration information.</p>
             */
            public Builder model(Model model) {
                this.model = model;
                return this;
            }

            /**
             * <p>The name of the managed Harness agent.</p>
             * 
             * <strong>example:</strong>
             * <p>my-agent</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The network configuration information.</p>
             */
            public Builder network(Network network) {
                this.network = network;
                return this;
            }

            /**
             * <p>The list of OSS mounts, up to 10 items.</p>
             */
            public Builder ossMounts(java.util.List<OssMounts> ossMounts) {
                this.ossMounts = ossMounts;
                return this;
            }

            /**
             * <p>The prompt variable declarations.</p>
             */
            public Builder promptVariables(java.util.List<PromptVariables> promptVariables) {
                this.promptVariables = promptVariables;
                return this;
            }

            /**
             * <p>The region ID.</p>
             * 
             * <strong>example:</strong>
             * <p>cn-hangzhou</p>
             */
            public Builder regionId(String regionId) {
                this.regionId = regionId;
                return this;
            }

            /**
             * <p>The runtime configuration information.</p>
             */
            public Builder runtime(Runtime runtime) {
                this.runtime = runtime;
                return this;
            }

            /**
             * <p>The number of managed Harness Agent instances by sandbox phase. Current keys: PENDING (creating or initializing), RUNNING (running), HIBERNATING (hibernating), HIBERNATED (hibernated), RESUMING (resuming), TERMINATING (terminating), and FAILED (failed during runtime). Only phases that actually occur are returned, and missing keys are treated as 0. This field is a dynamic map and new keys may be added in the future. The frontend can use FAILED &gt; 0 to determine whether abnormal instances exist.</p>
             */
            public Builder sandboxPhaseCounts(java.util.Map<String, Long> sandboxPhaseCounts) {
                this.sandboxPhaseCounts = sandboxPhaseCounts;
                return this;
            }

            /**
             * <p>The list of skill configurations.</p>
             */
            public Builder skills(java.util.List<Skills> skills) {
                this.skills = skills;
                return this;
            }

            /**
             * <p>The status of the managed Harness agent.</p>
             * 
             * <strong>example:</strong>
             * <p>Running</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * <p>The list of sub-agent configurations.</p>
             */
            public Builder subAgents(java.util.List<SubAgents> subAgents) {
                this.subAgents = subAgents;
                return this;
            }

            /**
             * <p>The template configuration information.</p>
             */
            public Builder template(Template template) {
                this.template = template;
                return this;
            }

            /**
             * <p>The list of tool configurations.</p>
             */
            public Builder tools(java.util.List<Tools> tools) {
                this.tools = tools;
                return this;
            }

            /**
             * <p>The update time in RFC 3339 format.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-01-01T00:00:00Z</p>
             */
            public Builder updatedAt(String updatedAt) {
                this.updatedAt = updatedAt;
                return this;
            }

            /**
             * <p>The workspace ID.</p>
             * 
             * <strong>example:</strong>
             * <p>ws-1</p>
             */
            public Builder workspaceId(String workspaceId) {
                this.workspaceId = workspaceId;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
