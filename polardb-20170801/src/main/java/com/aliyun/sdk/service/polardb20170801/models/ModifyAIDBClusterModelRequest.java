// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.polardb20170801.models;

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
 * {@link ModifyAIDBClusterModelRequest} extends {@link RequestModel}
 *
 * <p>ModifyAIDBClusterModelRequest</p>
 */
public class ModifyAIDBClusterModelRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CustomOssBucketName")
    private String customOssBucketName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CustomOssBucketPath")
    private String customOssBucketPath;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DBClusterId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String DBClusterId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DirectCommand")
    private String directCommand;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DisplayModelName")
    @com.aliyun.core.annotation.Validation(maxLength = 128)
    private String displayModelName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DryRun")
    private Boolean dryRun;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("EnvironmentVariables")
    private java.util.Map<String, String> environmentVariables;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ExpectedRegistrationVersion")
    private String expectedRegistrationVersion;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ModelName")
    private String modelName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RegionId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RegistryPassword")
    private String registryPassword;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RegistryUsername")
    private String registryUsername;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RemoveEnvironmentVariables")
    private java.util.List<String> removeEnvironmentVariables;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResetInstanceOverride")
    private Boolean resetInstanceOverride;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RestartMode")
    private String restartMode;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Scope")
    private String scope;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("UserImage")
    private String userImage;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("WorkerBatchSize")
    private Long workerBatchSize;

    private ModifyAIDBClusterModelRequest(Builder builder) {
        super(builder);
        this.customOssBucketName = builder.customOssBucketName;
        this.customOssBucketPath = builder.customOssBucketPath;
        this.DBClusterId = builder.DBClusterId;
        this.directCommand = builder.directCommand;
        this.displayModelName = builder.displayModelName;
        this.dryRun = builder.dryRun;
        this.environmentVariables = builder.environmentVariables;
        this.expectedRegistrationVersion = builder.expectedRegistrationVersion;
        this.modelName = builder.modelName;
        this.regionId = builder.regionId;
        this.registryPassword = builder.registryPassword;
        this.registryUsername = builder.registryUsername;
        this.removeEnvironmentVariables = builder.removeEnvironmentVariables;
        this.resetInstanceOverride = builder.resetInstanceOverride;
        this.restartMode = builder.restartMode;
        this.scope = builder.scope;
        this.userImage = builder.userImage;
        this.workerBatchSize = builder.workerBatchSize;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ModifyAIDBClusterModelRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return customOssBucketName
     */
    public String getCustomOssBucketName() {
        return this.customOssBucketName;
    }

    /**
     * @return customOssBucketPath
     */
    public String getCustomOssBucketPath() {
        return this.customOssBucketPath;
    }

    /**
     * @return DBClusterId
     */
    public String getDBClusterId() {
        return this.DBClusterId;
    }

    /**
     * @return directCommand
     */
    public String getDirectCommand() {
        return this.directCommand;
    }

    /**
     * @return displayModelName
     */
    public String getDisplayModelName() {
        return this.displayModelName;
    }

    /**
     * @return dryRun
     */
    public Boolean getDryRun() {
        return this.dryRun;
    }

    /**
     * @return environmentVariables
     */
    public java.util.Map<String, String> getEnvironmentVariables() {
        return this.environmentVariables;
    }

    /**
     * @return expectedRegistrationVersion
     */
    public String getExpectedRegistrationVersion() {
        return this.expectedRegistrationVersion;
    }

    /**
     * @return modelName
     */
    public String getModelName() {
        return this.modelName;
    }

    /**
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    /**
     * @return registryPassword
     */
    public String getRegistryPassword() {
        return this.registryPassword;
    }

    /**
     * @return registryUsername
     */
    public String getRegistryUsername() {
        return this.registryUsername;
    }

    /**
     * @return removeEnvironmentVariables
     */
    public java.util.List<String> getRemoveEnvironmentVariables() {
        return this.removeEnvironmentVariables;
    }

    /**
     * @return resetInstanceOverride
     */
    public Boolean getResetInstanceOverride() {
        return this.resetInstanceOverride;
    }

    /**
     * @return restartMode
     */
    public String getRestartMode() {
        return this.restartMode;
    }

    /**
     * @return scope
     */
    public String getScope() {
        return this.scope;
    }

    /**
     * @return userImage
     */
    public String getUserImage() {
        return this.userImage;
    }

    /**
     * @return workerBatchSize
     */
    public Long getWorkerBatchSize() {
        return this.workerBatchSize;
    }

    public static final class Builder extends Request.Builder<ModifyAIDBClusterModelRequest, Builder> {
        private String customOssBucketName; 
        private String customOssBucketPath; 
        private String DBClusterId; 
        private String directCommand; 
        private String displayModelName; 
        private Boolean dryRun; 
        private java.util.Map<String, String> environmentVariables; 
        private String expectedRegistrationVersion; 
        private String modelName; 
        private String regionId; 
        private String registryPassword; 
        private String registryUsername; 
        private java.util.List<String> removeEnvironmentVariables; 
        private Boolean resetInstanceOverride; 
        private String restartMode; 
        private String scope; 
        private String userImage; 
        private Long workerBatchSize; 

        private Builder() {
            super();
        } 

        private Builder(ModifyAIDBClusterModelRequest request) {
            super(request);
            this.customOssBucketName = request.customOssBucketName;
            this.customOssBucketPath = request.customOssBucketPath;
            this.DBClusterId = request.DBClusterId;
            this.directCommand = request.directCommand;
            this.displayModelName = request.displayModelName;
            this.dryRun = request.dryRun;
            this.environmentVariables = request.environmentVariables;
            this.expectedRegistrationVersion = request.expectedRegistrationVersion;
            this.modelName = request.modelName;
            this.regionId = request.regionId;
            this.registryPassword = request.registryPassword;
            this.registryUsername = request.registryUsername;
            this.removeEnvironmentVariables = request.removeEnvironmentVariables;
            this.resetInstanceOverride = request.resetInstanceOverride;
            this.restartMode = request.restartMode;
            this.scope = request.scope;
            this.userImage = request.userImage;
            this.workerBatchSize = request.workerBatchSize;
        } 

        /**
         * <p>The name of the OSS bucket for unregistered models. This parameter must be submitted together with the bucket path.</p>
         * 
         * <strong>example:</strong>
         * <p>model-bucket</p>
         */
        public Builder customOssBucketName(String customOssBucketName) {
            this.putQueryParameter("CustomOssBucketName", customOssBucketName);
            this.customOssBucketName = customOssBucketName;
            return this;
        }

        /**
         * <p>The path in the OSS bucket for unregistered models. This parameter must be submitted together with the bucket name.</p>
         * 
         * <strong>example:</strong>
         * <p>models/qwen</p>
         */
        public Builder customOssBucketPath(String customOssBucketPath) {
            this.putQueryParameter("CustomOssBucketPath", customOssBucketPath);
            this.customOssBucketPath = customOssBucketPath;
            return this;
        }

        /**
         * <p>The PolarDB AI 3.0 logical instance ID. Usage notes: This operation is supported only for clusters with RayCluster-pod-based workers. MaaS clusters in the Bailian resource pool do not support this operation. Call the DescribeAIDBClusterAttribute operation to verify cluster compatibility.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>pm-2ze4x2mwo81knj08a</p>
         */
        public Builder DBClusterId(String DBClusterId) {
            this.putQueryParameter("DBClusterId", DBClusterId);
            this.DBClusterId = DBClusterId;
            return this;
        }

        /**
         * <p>The complete startup command, which replaces the current command.</p>
         * 
         * <strong>example:</strong>
         * <p>serve --model qwen</p>
         */
        public Builder directCommand(String directCommand) {
            this.putQueryParameter("DirectCommand", directCommand);
            this.directCommand = directCommand;
            return this;
        }

        /**
         * <p>The new display name. If you do not specify this parameter, the existing display name is retained.</p>
         * 
         * <strong>example:</strong>
         * <p>my-flagship-chat</p>
         */
        public Builder displayModelName(String displayModelName) {
            this.putQueryParameter("DisplayModelName", displayModelName);
            this.displayModelName = displayModelName;
            return this;
        }

        /**
         * <p>Specifies whether to only preview the changes.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder dryRun(Boolean dryRun) {
            this.putQueryParameter("DryRun", dryRun);
            this.dryRun = dryRun;
            return this;
        }

        /**
         * <p>The environment variables to set incrementally. An empty string indicates that the value is set to null.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;MODE&quot;:&quot;fast&quot;}</p>
         */
        public Builder environmentVariables(java.util.Map<String, String> environmentVariables) {
            String environmentVariablesShrink = shrink(environmentVariables, "EnvironmentVariables", "json");
            this.putQueryParameter("EnvironmentVariables", environmentVariablesShrink);
            this.environmentVariables = environmentVariables;
            return this;
        }

        /**
         * <p>The registration version token required for model-level changes.</p>
         * 
         * <strong>example:</strong>
         * <p>OVERRIDE</p>
         */
        public Builder expectedRegistrationVersion(String expectedRegistrationVersion) {
            this.putQueryParameter("ExpectedRegistrationVersion", expectedRegistrationVersion);
            this.expectedRegistrationVersion = expectedRegistrationVersion;
            return this;
        }

        /**
         * <p>The target model name. Select a value from the ModelName parameter returned by the DescribeAvailableModels operation.</p>
         * 
         * <strong>example:</strong>
         * <p>Qwen3-32B</p>
         */
        public Builder modelName(String modelName) {
            this.putQueryParameter("ModelName", modelName);
            this.modelName = modelName;
            return this;
        }

        /**
         * <p>The region ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-beijing</p>
         */
        public Builder regionId(String regionId) {
            this.putQueryParameter("RegionId", regionId);
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>The password or temporary token for the custom image registry. The value is not returned in the response.</p>
         * 
         * <strong>example:</strong>
         * <p>temporary-token</p>
         */
        public Builder registryPassword(String registryPassword) {
            this.putQueryParameter("RegistryPassword", registryPassword);
            this.registryPassword = registryPassword;
            return this;
        }

        /**
         * <p>The username for the custom image registry. This parameter must be submitted together with the password.</p>
         * 
         * <strong>example:</strong>
         * <p>reader</p>
         */
        public Builder registryUsername(String registryUsername) {
            this.putQueryParameter("RegistryUsername", registryUsername);
            this.registryUsername = registryUsername;
            return this;
        }

        /**
         * <p>The names of the environment variables to explicitly remove.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;OLD_MODE&quot;]</p>
         */
        public Builder removeEnvironmentVariables(java.util.List<String> removeEnvironmentVariables) {
            String removeEnvironmentVariablesShrink = shrink(removeEnvironmentVariables, "RemoveEnvironmentVariables", "json");
            this.putQueryParameter("RemoveEnvironmentVariables", removeEnvironmentVariablesShrink);
            this.removeEnvironmentVariables = removeEnvironmentVariables;
            return this;
        }

        /**
         * <p>Clears the instance overrides and reverts to the model configuration.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder resetInstanceOverride(Boolean resetInstanceOverride) {
            this.putQueryParameter("ResetInstanceOverride", resetInstanceOverride);
            this.resetInstanceOverride = resetInstanceOverride;
            return this;
        }

        /**
         * <p>The worker restart mode. Valid values: inPlace and recreate.</p>
         * 
         * <strong>example:</strong>
         * <p>inPlace</p>
         */
        public Builder restartMode(String restartMode) {
            this.putQueryParameter("RestartMode", restartMode);
            this.restartMode = restartMode;
            return this;
        }

        /**
         * <p>The configuration scope. Valid values: model and instance. Default value: instance.</p>
         * 
         * <strong>example:</strong>
         * <p>instance</p>
         */
        public Builder scope(String scope) {
            this.putQueryParameter("Scope", scope);
            this.scope = scope;
            return this;
        }

        /**
         * <p>The full reference of the custom source image. This parameter is available only for dedicated deployments.</p>
         * 
         * <strong>example:</strong>
         * <p>registry.example.com/team/model:v2</p>
         */
        public Builder userImage(String userImage) {
            this.putQueryParameter("UserImage", userImage);
            this.userImage = userImage;
            return this;
        }

        /**
         * <p>The maximum number of workers restarted per batch in a single MSD. Valid values: 1 to 30. This parameter takes effect only when RestartMode is set to inPlace.</p>
         * 
         * <strong>example:</strong>
         * <p>8</p>
         */
        public Builder workerBatchSize(Long workerBatchSize) {
            this.putQueryParameter("WorkerBatchSize", workerBatchSize);
            this.workerBatchSize = workerBatchSize;
            return this;
        }

        @Override
        public ModifyAIDBClusterModelRequest build() {
            return new ModifyAIDBClusterModelRequest(this);
        } 

    } 

}
