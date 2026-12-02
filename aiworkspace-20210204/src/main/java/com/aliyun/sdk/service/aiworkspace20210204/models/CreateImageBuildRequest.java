// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.aiworkspace20210204.models;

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
 * {@link CreateImageBuildRequest} extends {@link RequestModel}
 *
 * <p>CreateImageBuildRequest</p>
 */
public class CreateImageBuildRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ClientToken")
    private String clientToken;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Accessibility")
    private String accessibility;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("BuildConfig")
    @com.aliyun.core.annotation.Validation(required = true)
    private BuildConfig buildConfig;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Image")
    @com.aliyun.core.annotation.Validation(required = true)
    private Image image;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ImageBuildJobName")
    private String imageBuildJobName;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ImageBuildJobTags")
    private java.util.Map<String, ?> imageBuildJobTags;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("OverwriteImageTag")
    private Boolean overwriteImageTag;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Resource")
    @com.aliyun.core.annotation.Validation(required = true)
    private Resource resource;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("TargetRegistry")
    @com.aliyun.core.annotation.Validation(required = true)
    private TargetRegistry targetRegistry;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("UserVpc")
    private UserVpc userVpc;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("WorkspaceId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String workspaceId;

    private CreateImageBuildRequest(Builder builder) {
        super(builder);
        this.clientToken = builder.clientToken;
        this.accessibility = builder.accessibility;
        this.buildConfig = builder.buildConfig;
        this.image = builder.image;
        this.imageBuildJobName = builder.imageBuildJobName;
        this.imageBuildJobTags = builder.imageBuildJobTags;
        this.overwriteImageTag = builder.overwriteImageTag;
        this.regionId = builder.regionId;
        this.resource = builder.resource;
        this.targetRegistry = builder.targetRegistry;
        this.userVpc = builder.userVpc;
        this.workspaceId = builder.workspaceId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateImageBuildRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return clientToken
     */
    public String getClientToken() {
        return this.clientToken;
    }

    /**
     * @return accessibility
     */
    public String getAccessibility() {
        return this.accessibility;
    }

    /**
     * @return buildConfig
     */
    public BuildConfig getBuildConfig() {
        return this.buildConfig;
    }

    /**
     * @return image
     */
    public Image getImage() {
        return this.image;
    }

    /**
     * @return imageBuildJobName
     */
    public String getImageBuildJobName() {
        return this.imageBuildJobName;
    }

    /**
     * @return imageBuildJobTags
     */
    public java.util.Map<String, ?> getImageBuildJobTags() {
        return this.imageBuildJobTags;
    }

    /**
     * @return overwriteImageTag
     */
    public Boolean getOverwriteImageTag() {
        return this.overwriteImageTag;
    }

    /**
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    /**
     * @return resource
     */
    public Resource getResource() {
        return this.resource;
    }

    /**
     * @return targetRegistry
     */
    public TargetRegistry getTargetRegistry() {
        return this.targetRegistry;
    }

    /**
     * @return userVpc
     */
    public UserVpc getUserVpc() {
        return this.userVpc;
    }

    /**
     * @return workspaceId
     */
    public String getWorkspaceId() {
        return this.workspaceId;
    }

    public static final class Builder extends Request.Builder<CreateImageBuildRequest, Builder> {
        private String clientToken; 
        private String accessibility; 
        private BuildConfig buildConfig; 
        private Image image; 
        private String imageBuildJobName; 
        private java.util.Map<String, ?> imageBuildJobTags; 
        private Boolean overwriteImageTag; 
        private String regionId; 
        private Resource resource; 
        private TargetRegistry targetRegistry; 
        private UserVpc userVpc; 
        private String workspaceId; 

        private Builder() {
            super();
        } 

        private Builder(CreateImageBuildRequest request) {
            super(request);
            this.clientToken = request.clientToken;
            this.accessibility = request.accessibility;
            this.buildConfig = request.buildConfig;
            this.image = request.image;
            this.imageBuildJobName = request.imageBuildJobName;
            this.imageBuildJobTags = request.imageBuildJobTags;
            this.overwriteImageTag = request.overwriteImageTag;
            this.regionId = request.regionId;
            this.resource = request.resource;
            this.targetRegistry = request.targetRegistry;
            this.userVpc = request.userVpc;
            this.workspaceId = request.workspaceId;
        } 

        /**
         * <p>The idempotency parameter.</p>
         * 
         * <strong>example:</strong>
         * <p>123e4567-e89b-12d3-a456-426655440000</p>
         */
        public Builder clientToken(String clientToken) {
            this.putQueryParameter("ClientToken", clientToken);
            this.clientToken = clientToken;
            return this;
        }

        /**
         * <p>The visibility.</p>
         * <ul>
         * <li><strong>PUBLIC</strong>: Public.</li>
         * <li><strong>PRIVATE</strong>: Private.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>PUBLIC</p>
         */
        public Builder accessibility(String accessibility) {
            this.putBodyParameter("Accessibility", accessibility);
            this.accessibility = accessibility;
            return this;
        }

        /**
         * <p><strong>The build configuration. Specifies the content of the Dockerfile to be built.</strong></p>
         * <p>This parameter is required.</p>
         */
        public Builder buildConfig(BuildConfig buildConfig) {
            this.putBodyParameter("BuildConfig", buildConfig);
            this.buildConfig = buildConfig;
            return this;
        }

        /**
         * <p>The image metadata.</p>
         * <p>This parameter is required.</p>
         */
        public Builder image(Image image) {
            this.putBodyParameter("Image", image);
            this.image = image;
            return this;
        }

        /**
         * <p>The name of the image build job.</p>
         * 
         * <strong>example:</strong>
         * <p>build-my-image</p>
         */
        public Builder imageBuildJobName(String imageBuildJobName) {
            this.putBodyParameter("ImageBuildJobName", imageBuildJobName);
            this.imageBuildJobName = imageBuildJobName;
            return this;
        }

        /**
         * <p>The custom tags for the image build job.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;labelKey&quot;:&quot;labelValue&quot;}</p>
         */
        public Builder imageBuildJobTags(java.util.Map<String, ?> imageBuildJobTags) {
            this.putBodyParameter("ImageBuildJobTags", imageBuildJobTags);
            this.imageBuildJobTags = imageBuildJobTags;
            return this;
        }

        /**
         * <p>Specifies whether to overwrite an existing image version in the image repository.</p>
         */
        public Builder overwriteImageTag(Boolean overwriteImageTag) {
            this.putBodyParameter("OverwriteImageTag", overwriteImageTag);
            this.overwriteImageTag = overwriteImageTag;
            return this;
        }

        /**
         * <p>The region ID.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-wulanchabu</p>
         */
        public Builder regionId(String regionId) {
            this.putBodyParameter("RegionId", regionId);
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>The runtime resources for the task.</p>
         * <p>This parameter is required.</p>
         */
        public Builder resource(Resource resource) {
            this.putBodyParameter("Resource", resource);
            this.resource = resource;
            return this;
        }

        /**
         * <p><strong>The target image service configuration.</strong></p>
         * <p>This parameter is required.</p>
         */
        public Builder targetRegistry(TargetRegistry targetRegistry) {
            this.putBodyParameter("TargetRegistry", targetRegistry);
            this.targetRegistry = targetRegistry;
            return this;
        }

        /**
         * <p>The user VPC information. This parameter is required when you use a public resource group.</p>
         */
        public Builder userVpc(UserVpc userVpc) {
            this.putBodyParameter("UserVpc", userVpc);
            this.userVpc = userVpc;
            return this;
        }

        /**
         * <p>The workspace ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>12345</p>
         */
        public Builder workspaceId(String workspaceId) {
            this.putBodyParameter("WorkspaceId", workspaceId);
            this.workspaceId = workspaceId;
            return this;
        }

        @Override
        public CreateImageBuildRequest build() {
            return new CreateImageBuildRequest(this);
        } 

    } 

    /**
     * 
     * {@link CreateImageBuildRequest} extends {@link TeaModel}
     *
     * <p>CreateImageBuildRequest</p>
     */
    public static class DataSources extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("DataSourceId")
        private String dataSourceId;

        @com.aliyun.core.annotation.NameInMap("DataSourceVersion")
        private String dataSourceVersion;

        @com.aliyun.core.annotation.NameInMap("MountAccess")
        private String mountAccess;

        @com.aliyun.core.annotation.NameInMap("MountPath")
        private String mountPath;

        @com.aliyun.core.annotation.NameInMap("Options")
        private String options;

        @com.aliyun.core.annotation.NameInMap("Uri")
        private String uri;

        private DataSources(Builder builder) {
            this.dataSourceId = builder.dataSourceId;
            this.dataSourceVersion = builder.dataSourceVersion;
            this.mountAccess = builder.mountAccess;
            this.mountPath = builder.mountPath;
            this.options = builder.options;
            this.uri = builder.uri;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static DataSources create() {
            return builder().build();
        }

        /**
         * @return dataSourceId
         */
        public String getDataSourceId() {
            return this.dataSourceId;
        }

        /**
         * @return dataSourceVersion
         */
        public String getDataSourceVersion() {
            return this.dataSourceVersion;
        }

        /**
         * @return mountAccess
         */
        public String getMountAccess() {
            return this.mountAccess;
        }

        /**
         * @return mountPath
         */
        public String getMountPath() {
            return this.mountPath;
        }

        /**
         * @return options
         */
        public String getOptions() {
            return this.options;
        }

        /**
         * @return uri
         */
        public String getUri() {
            return this.uri;
        }

        public static final class Builder {
            private String dataSourceId; 
            private String dataSourceVersion; 
            private String mountAccess; 
            private String mountPath; 
            private String options; 
            private String uri; 

            private Builder() {
            } 

            private Builder(DataSources model) {
                this.dataSourceId = model.dataSourceId;
                this.dataSourceVersion = model.dataSourceVersion;
                this.mountAccess = model.mountAccess;
                this.mountPath = model.mountPath;
                this.options = model.options;
                this.uri = model.uri;
            } 

            /**
             * <p>The ID of the dataset in the workspace. Example: d-************zbs.</p>
             * 
             * <strong>example:</strong>
             * <p>d-************zbs</p>
             */
            public Builder dataSourceId(String dataSourceId) {
                this.dataSourceId = dataSourceId;
                return this;
            }

            /**
             * <p>The dataset version. If you specify this parameter, you must also specify DataSourceId. Example: v1.</p>
             * 
             * <strong>example:</strong>
             * <p>v1</p>
             */
            public Builder dataSourceVersion(String dataSourceVersion) {
                this.dataSourceVersion = dataSourceVersion;
                return this;
            }

            /**
             * <p>The read and write permissions. Valid values: RW (default) and RO.</p>
             * 
             * <strong>example:</strong>
             * <p>RO</p>
             */
            public Builder mountAccess(String mountAccess) {
                this.mountAccess = mountAccess;
                return this;
            }

            /**
             * <p>The mount path. Example: /mnt/data/.</p>
             * 
             * <strong>example:</strong>
             * <p>/mnt/data/</p>
             */
            public Builder mountPath(String mountPath) {
                this.mountPath = mountPath;
                return this;
            }

            /**
             * <p>The custom mount property for the custom dataset. Only OSS is supported. Example: {&quot;fs.oss.download.thread.concurrency&quot;:&quot;10&quot;}.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;fs.oss.download.thread.concurrency&quot;:&quot;10&quot;}</p>
             */
            public Builder options(String options) {
                this.options = options;
                return this;
            }

            /**
             * <p>The storage path, including the endpoint. This parameter is mutually exclusive with DataSourceId. Example: oss://{bucket-name}.oss-{region}-internal.aliyuncs.com/{subPath}/.</p>
             * 
             * <strong>example:</strong>
             * <p>oss://{bucket-name}.oss-{region}-internal.aliyuncs.com/{subPath}/</p>
             */
            public Builder uri(String uri) {
                this.uri = uri;
                return this;
            }

            public DataSources build() {
                return new DataSources(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateImageBuildRequest} extends {@link TeaModel}
     *
     * <p>CreateImageBuildRequest</p>
     */
    public static class BuildConfig extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("BuildType")
        @com.aliyun.core.annotation.Validation(required = true)
        private String buildType;

        @com.aliyun.core.annotation.NameInMap("DataSources")
        private java.util.List<DataSources> dataSources;

        @com.aliyun.core.annotation.NameInMap("Dockerfile")
        private String dockerfile;

        @com.aliyun.core.annotation.NameInMap("DockerfilePath")
        private String dockerfilePath;

        @com.aliyun.core.annotation.NameInMap("RegistryAuths")
        private java.util.Map<String, ?> registryAuths;

        private BuildConfig(Builder builder) {
            this.buildType = builder.buildType;
            this.dataSources = builder.dataSources;
            this.dockerfile = builder.dockerfile;
            this.dockerfilePath = builder.dockerfilePath;
            this.registryAuths = builder.registryAuths;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static BuildConfig create() {
            return builder().build();
        }

        /**
         * @return buildType
         */
        public String getBuildType() {
            return this.buildType;
        }

        /**
         * @return dataSources
         */
        public java.util.List<DataSources> getDataSources() {
            return this.dataSources;
        }

        /**
         * @return dockerfile
         */
        public String getDockerfile() {
            return this.dockerfile;
        }

        /**
         * @return dockerfilePath
         */
        public String getDockerfilePath() {
            return this.dockerfilePath;
        }

        /**
         * @return registryAuths
         */
        public java.util.Map<String, ?> getRegistryAuths() {
            return this.registryAuths;
        }

        public static final class Builder {
            private String buildType; 
            private java.util.List<DataSources> dataSources; 
            private String dockerfile; 
            private String dockerfilePath; 
            private java.util.Map<String, ?> registryAuths; 

            private Builder() {
            } 

            private Builder(BuildConfig model) {
                this.buildType = model.buildType;
                this.dataSources = model.dataSources;
                this.dockerfile = model.dockerfile;
                this.dockerfilePath = model.dockerfilePath;
                this.registryAuths = model.registryAuths;
            } 

            /**
             * <p>The build type. Valid values:</p>
             * <ul>
             * <li><strong>PackageInstallation</strong>: Installs software packages based on a specified image.</li>
             * <li><strong>CustomDockerfile</strong>: Uses a custom Dockerfile.</li>
             * </ul>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>PackageInstallation</p>
             */
            public Builder buildType(String buildType) {
                this.buildType = buildType;
                return this;
            }

            /**
             * <p>The list of data sources.</p>
             */
            public Builder dataSources(java.util.List<DataSources> dataSources) {
                this.dataSources = dataSources;
                return this;
            }

            /**
             * <p>The content of the Dockerfile to be built.</p>
             * 
             * <strong>example:</strong>
             * <p>FROM ubuntu:18:04
             * RUN pip3 install numpy==1.19.5</p>
             */
            public Builder dockerfile(String dockerfile) {
                this.dockerfile = dockerfile;
                return this;
            }

            /**
             * <p>The Dockerfile path, which is a relative path to the mounted context path. Example: docker/Dockerfile. If the mount path is /mnt/data/, the file is located at /mnt/data/docker/Dockerfile.</p>
             * 
             * <strong>example:</strong>
             * <p>docker/Dockerfile</p>
             */
            public Builder dockerfilePath(String dockerfilePath) {
                this.dockerfilePath = dockerfilePath;
                return this;
            }

            /**
             * <p>The authentication information for a private image registry. You can specify the authentication information for an ACR image registry that does not belong to the current user. Format: {&quot;user_registry_domain&quot;:{&quot;Auth&quot;:&quot;base64 encoded auth&quot;}}.</p>
             * 
             * <strong>example:</strong>
             * <p>{
             *   &quot;user-test-registry-vpc.cn-wulanchabu.cr.aliyuncs.com&quot;: {
             *     &quot;Auth&quot;: &quot;dXNlcjp0ZXN0&quot;
             *   }
             * }</p>
             */
            public Builder registryAuths(java.util.Map<String, ?> registryAuths) {
                this.registryAuths = registryAuths;
                return this;
            }

            public BuildConfig build() {
                return new BuildConfig(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateImageBuildRequest} extends {@link TeaModel}
     *
     * <p>CreateImageBuildRequest</p>
     */
    public static class Labels extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Key")
        private String key;

        @com.aliyun.core.annotation.NameInMap("Value")
        private String value;

        private Labels(Builder builder) {
            this.key = builder.key;
            this.value = builder.value;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Labels create() {
            return builder().build();
        }

        /**
         * @return key
         */
        public String getKey() {
            return this.key;
        }

        /**
         * @return value
         */
        public String getValue() {
            return this.value;
        }

        public static final class Builder {
            private String key; 
            private String value; 

            private Builder() {
            } 

            private Builder(Labels model) {
                this.key = model.key;
                this.value = model.value;
            } 

            /**
             * <p>The key of the image label.</p>
             * 
             * <strong>example:</strong>
             * <p>key1</p>
             */
            public Builder key(String key) {
                this.key = key;
                return this;
            }

            /**
             * <p>The value of the image label.</p>
             * 
             * <strong>example:</strong>
             * <p>value1</p>
             */
            public Builder value(String value) {
                this.value = value;
                return this;
            }

            public Labels build() {
                return new Labels(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateImageBuildRequest} extends {@link TeaModel}
     *
     * <p>CreateImageBuildRequest</p>
     */
    public static class Image extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("Labels")
        private java.util.List<Labels> labels;

        @com.aliyun.core.annotation.NameInMap("Name")
        @com.aliyun.core.annotation.Validation(required = true)
        private String name;

        @com.aliyun.core.annotation.NameInMap("Uri")
        @com.aliyun.core.annotation.Validation(required = true)
        private String uri;

        private Image(Builder builder) {
            this.description = builder.description;
            this.labels = builder.labels;
            this.name = builder.name;
            this.uri = builder.uri;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Image create() {
            return builder().build();
        }

        /**
         * @return description
         */
        public String getDescription() {
            return this.description;
        }

        /**
         * @return labels
         */
        public java.util.List<Labels> getLabels() {
            return this.labels;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return uri
         */
        public String getUri() {
            return this.uri;
        }

        public static final class Builder {
            private String description; 
            private java.util.List<Labels> labels; 
            private String name; 
            private String uri; 

            private Builder() {
            } 

            private Builder(Image model) {
                this.description = model.description;
                this.labels = model.labels;
                this.name = model.name;
                this.uri = model.uri;
            } 

            /**
             * <p>The image description.</p>
             * 
             * <strong>example:</strong>
             * <p>Build test image</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>The image labels.</p>
             */
            public Builder labels(java.util.List<Labels> labels) {
                this.labels = labels;
                return this;
            }

            /**
             * <p>The naming rules are as follows:</p>
             * <ul>
             * <li>The name must be 1 to 50 characters in length.</li>
             * <li>The name can contain lowercase letters, digits, and hyphens (-), and must start with a letter.</li>
             * <li>The name must be unique within the same workspace.</li>
             * </ul>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>test-v1</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The image URI.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>user-test-registry-vpc.cn-wulanchabu.cr.aliyuncs.com/pai-test/pai-test:test-v1</p>
             */
            public Builder uri(String uri) {
                this.uri = uri;
                return this;
            }

            public Image build() {
                return new Image(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateImageBuildRequest} extends {@link TeaModel}
     *
     * <p>CreateImageBuildRequest</p>
     */
    public static class ResourceConfig extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("CPU")
        private String CPU;

        @com.aliyun.core.annotation.NameInMap("Memory")
        private String memory;

        private ResourceConfig(Builder builder) {
            this.CPU = builder.CPU;
            this.memory = builder.memory;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ResourceConfig create() {
            return builder().build();
        }

        /**
         * @return CPU
         */
        public String getCPU() {
            return this.CPU;
        }

        /**
         * @return memory
         */
        public String getMemory() {
            return this.memory;
        }

        public static final class Builder {
            private String CPU; 
            private String memory; 

            private Builder() {
            } 

            private Builder(ResourceConfig model) {
                this.CPU = model.CPU;
                this.memory = model.memory;
            } 

            /**
             * <p>The number of CPU cores.</p>
             * 
             * <strong>example:</strong>
             * <p>4</p>
             */
            public Builder CPU(String CPU) {
                this.CPU = CPU;
                return this;
            }

            /**
             * <p>The memory capacity.</p>
             * 
             * <strong>example:</strong>
             * <p>8Gi</p>
             */
            public Builder memory(String memory) {
                this.memory = memory;
                return this;
            }

            public ResourceConfig build() {
                return new ResourceConfig(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateImageBuildRequest} extends {@link TeaModel}
     *
     * <p>CreateImageBuildRequest</p>
     */
    public static class Resource extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("EcsSpec")
        private String ecsSpec;

        @com.aliyun.core.annotation.NameInMap("ResourceConfig")
        private ResourceConfig resourceConfig;

        @com.aliyun.core.annotation.NameInMap("ResourceId")
        private String resourceId;

        @com.aliyun.core.annotation.NameInMap("ResourceType")
        private String resourceType;

        private Resource(Builder builder) {
            this.ecsSpec = builder.ecsSpec;
            this.resourceConfig = builder.resourceConfig;
            this.resourceId = builder.resourceId;
            this.resourceType = builder.resourceType;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Resource create() {
            return builder().build();
        }

        /**
         * @return ecsSpec
         */
        public String getEcsSpec() {
            return this.ecsSpec;
        }

        /**
         * @return resourceConfig
         */
        public ResourceConfig getResourceConfig() {
            return this.resourceConfig;
        }

        /**
         * @return resourceId
         */
        public String getResourceId() {
            return this.resourceId;
        }

        /**
         * @return resourceType
         */
        public String getResourceType() {
            return this.resourceType;
        }

        public static final class Builder {
            private String ecsSpec; 
            private ResourceConfig resourceConfig; 
            private String resourceId; 
            private String resourceType; 

            private Builder() {
            } 

            private Builder(Resource model) {
                this.ecsSpec = model.ecsSpec;
                this.resourceConfig = model.resourceConfig;
                this.resourceId = model.resourceId;
                this.resourceType = model.resourceType;
            } 

            /**
             * <p>The pay-as-you-go resource specification. This parameter is required when you use a public resource group.</p>
             * 
             * <strong>example:</strong>
             * <p>ecs.c6.large</p>
             */
            public Builder ecsSpec(String ecsSpec) {
                this.ecsSpec = ecsSpec;
                return this;
            }

            /**
             * <p>The resource configuration. This parameter is required when you use subscription resources and must be left empty when you use a public resource group.</p>
             */
            public Builder resourceConfig(ResourceConfig resourceConfig) {
                this.resourceConfig = resourceConfig;
                return this;
            }

            /**
             * <p>The resource quota ID. This parameter applies only to subscription resources. Do not set this parameter when you use pay-as-you-go resources.</p>
             * 
             * <strong>example:</strong>
             * <p>quotaadzoqup693z</p>
             */
            public Builder resourceId(String resourceId) {
                this.resourceId = resourceId;
                return this;
            }

            /**
             * <p>The subscription resource type. Only Lingjun resources are supported. This parameter is required when you use subscription resources.</p>
             * 
             * <strong>example:</strong>
             * <p>Lingjun</p>
             */
            public Builder resourceType(String resourceType) {
                this.resourceType = resourceType;
                return this;
            }

            public Resource build() {
                return new Resource(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateImageBuildRequest} extends {@link TeaModel}
     *
     * <p>CreateImageBuildRequest</p>
     */
    public static class TargetRegistry extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("InstanceId")
        private String instanceId;

        @com.aliyun.core.annotation.NameInMap("Type")
        @com.aliyun.core.annotation.Validation(required = true)
        private String type;

        private TargetRegistry(Builder builder) {
            this.instanceId = builder.instanceId;
            this.type = builder.type;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static TargetRegistry create() {
            return builder().build();
        }

        /**
         * @return instanceId
         */
        public String getInstanceId() {
            return this.instanceId;
        }

        /**
         * @return type
         */
        public String getType() {
            return this.type;
        }

        public static final class Builder {
            private String instanceId; 
            private String type; 

            private Builder() {
            } 

            private Builder(TargetRegistry model) {
                this.instanceId = model.instanceId;
                this.type = model.type;
            } 

            /**
             * <p>The image service instance ID. This parameter is required when you use ACR as the image service.</p>
             * 
             * <strong>example:</strong>
             * <p>cri-**abcd</p>
             */
            public Builder instanceId(String instanceId) {
                this.instanceId = instanceId;
                return this;
            }

            /**
             * <p>Only ACR Enterprise Edition is supported as the target image service.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>AcrEnterprise</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            public TargetRegistry build() {
                return new TargetRegistry(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateImageBuildRequest} extends {@link TeaModel}
     *
     * <p>CreateImageBuildRequest</p>
     */
    public static class UserVpc extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("DefaultRoute")
        private String defaultRoute;

        @com.aliyun.core.annotation.NameInMap("ExtendedCidrs")
        private java.util.List<String> extendedCidrs;

        @com.aliyun.core.annotation.NameInMap("SecurityGroupId")
        private String securityGroupId;

        @com.aliyun.core.annotation.NameInMap("SwitchId")
        private String switchId;

        @com.aliyun.core.annotation.NameInMap("VpcId")
        private String vpcId;

        private UserVpc(Builder builder) {
            this.defaultRoute = builder.defaultRoute;
            this.extendedCidrs = builder.extendedCidrs;
            this.securityGroupId = builder.securityGroupId;
            this.switchId = builder.switchId;
            this.vpcId = builder.vpcId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static UserVpc create() {
            return builder().build();
        }

        /**
         * @return defaultRoute
         */
        public String getDefaultRoute() {
            return this.defaultRoute;
        }

        /**
         * @return extendedCidrs
         */
        public java.util.List<String> getExtendedCidrs() {
            return this.extendedCidrs;
        }

        /**
         * @return securityGroupId
         */
        public String getSecurityGroupId() {
            return this.securityGroupId;
        }

        /**
         * @return switchId
         */
        public String getSwitchId() {
            return this.switchId;
        }

        /**
         * @return vpcId
         */
        public String getVpcId() {
            return this.vpcId;
        }

        public static final class Builder {
            private String defaultRoute; 
            private java.util.List<String> extendedCidrs; 
            private String securityGroupId; 
            private String switchId; 
            private String vpcId; 

            private Builder() {
            } 

            private Builder(UserVpc model) {
                this.defaultRoute = model.defaultRoute;
                this.extendedCidrs = model.extendedCidrs;
                this.securityGroupId = model.securityGroupId;
                this.switchId = model.switchId;
                this.vpcId = model.vpcId;
            } 

            /**
             * <p>The default routing.</p>
             * <ul>
             * <li>eth1: Uses the user elastic network interfaces (ENIs) as the network interface controller (NIC) to access external networks through a private NAT gateway. For the specific configuration method, refer to <a href="https://www.alibabacloud.com/help/en/pai/user-guide/configure-a-dsw-instance-to-access-the-internet-through-a-private-nat-gateway">Configure a DSW instance to access the Internet through a private NAT gateway</a>.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>eth1</p>
             */
            public Builder defaultRoute(String defaultRoute) {
                this.defaultRoute = defaultRoute;
                return this;
            }

            /**
             * <p>The extended CIDR blocks.</p>
             * <ul>
             * <li>If the vSwitch ID is empty, this parameter is optional and the system automatically retrieves all CIDR blocks under the VPC.</li>
             * <li>If the vSwitch ID is not empty, this parameter is required. We recommend that you specify all CIDR blocks under the VPC.</li>
             * </ul>
             */
            public Builder extendedCidrs(java.util.List<String> extendedCidrs) {
                this.extendedCidrs = extendedCidrs;
                return this;
            }

            /**
             * <p>The security group ID. This parameter is required when you specify the VPC configuration.</p>
             * 
             * <strong>example:</strong>
             * <p>sg-abcdef**</p>
             */
            public Builder securityGroupId(String securityGroupId) {
                this.securityGroupId = securityGroupId;
                return this;
            }

            /**
             * <p>The vSwitch ID. This parameter is optional.</p>
             * 
             * <strong>example:</strong>
             * <p>vs-abcdef**</p>
             */
            public Builder switchId(String switchId) {
                this.switchId = switchId;
                return this;
            }

            /**
             * <p>The VPC ID. When the build task accesses an ACR Enterprise Edition instance, you must specify a VPC that is added to the access control list of the ACR instance.</p>
             * 
             * <strong>example:</strong>
             * <p>vpc-abcdef**</p>
             */
            public Builder vpcId(String vpcId) {
                this.vpcId = vpcId;
                return this;
            }

            public UserVpc build() {
                return new UserVpc(this);
            } 

        } 

    }
}
