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
 * {@link GetImageBuildResponseBody} extends {@link TeaModel}
 *
 * <p>GetImageBuildResponseBody</p>
 */
public class GetImageBuildResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Accessibility")
    private String accessibility;

    @com.aliyun.core.annotation.NameInMap("BuildConfig")
    private BuildConfig buildConfig;

    @com.aliyun.core.annotation.NameInMap("Creator")
    private String creator;

    @com.aliyun.core.annotation.NameInMap("GmtCreateTime")
    private String gmtCreateTime;

    @com.aliyun.core.annotation.NameInMap("GmtModifiedTime")
    private String gmtModifiedTime;

    @com.aliyun.core.annotation.NameInMap("Image")
    private Image image;

    @com.aliyun.core.annotation.NameInMap("ImageBuildId")
    private String imageBuildId;

    @com.aliyun.core.annotation.NameInMap("ImageBuildJobId")
    private String imageBuildJobId;

    @com.aliyun.core.annotation.NameInMap("ImageBuildJobName")
    private String imageBuildJobName;

    @com.aliyun.core.annotation.NameInMap("ImageBuildJobTags")
    private java.util.Map<String, ?> imageBuildJobTags;

    @com.aliyun.core.annotation.NameInMap("ImageId")
    private String imageId;

    @com.aliyun.core.annotation.NameInMap("OverwriteImageTag")
    private Boolean overwriteImageTag;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Resource")
    private Resource resource;

    @com.aliyun.core.annotation.NameInMap("TargetRegistry")
    private TargetRegistry targetRegistry;

    @com.aliyun.core.annotation.NameInMap("UserVpc")
    private UserVpc userVpc;

    @com.aliyun.core.annotation.NameInMap("WorkspaceId")
    private String workspaceId;

    private GetImageBuildResponseBody(Builder builder) {
        this.accessibility = builder.accessibility;
        this.buildConfig = builder.buildConfig;
        this.creator = builder.creator;
        this.gmtCreateTime = builder.gmtCreateTime;
        this.gmtModifiedTime = builder.gmtModifiedTime;
        this.image = builder.image;
        this.imageBuildId = builder.imageBuildId;
        this.imageBuildJobId = builder.imageBuildJobId;
        this.imageBuildJobName = builder.imageBuildJobName;
        this.imageBuildJobTags = builder.imageBuildJobTags;
        this.imageId = builder.imageId;
        this.overwriteImageTag = builder.overwriteImageTag;
        this.requestId = builder.requestId;
        this.resource = builder.resource;
        this.targetRegistry = builder.targetRegistry;
        this.userVpc = builder.userVpc;
        this.workspaceId = builder.workspaceId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetImageBuildResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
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
     * @return creator
     */
    public String getCreator() {
        return this.creator;
    }

    /**
     * @return gmtCreateTime
     */
    public String getGmtCreateTime() {
        return this.gmtCreateTime;
    }

    /**
     * @return gmtModifiedTime
     */
    public String getGmtModifiedTime() {
        return this.gmtModifiedTime;
    }

    /**
     * @return image
     */
    public Image getImage() {
        return this.image;
    }

    /**
     * @return imageBuildId
     */
    public String getImageBuildId() {
        return this.imageBuildId;
    }

    /**
     * @return imageBuildJobId
     */
    public String getImageBuildJobId() {
        return this.imageBuildJobId;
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
     * @return imageId
     */
    public String getImageId() {
        return this.imageId;
    }

    /**
     * @return overwriteImageTag
     */
    public Boolean getOverwriteImageTag() {
        return this.overwriteImageTag;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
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

    public static final class Builder {
        private String accessibility; 
        private BuildConfig buildConfig; 
        private String creator; 
        private String gmtCreateTime; 
        private String gmtModifiedTime; 
        private Image image; 
        private String imageBuildId; 
        private String imageBuildJobId; 
        private String imageBuildJobName; 
        private java.util.Map<String, ?> imageBuildJobTags; 
        private String imageId; 
        private Boolean overwriteImageTag; 
        private String requestId; 
        private Resource resource; 
        private TargetRegistry targetRegistry; 
        private UserVpc userVpc; 
        private String workspaceId; 

        private Builder() {
        } 

        private Builder(GetImageBuildResponseBody model) {
            this.accessibility = model.accessibility;
            this.buildConfig = model.buildConfig;
            this.creator = model.creator;
            this.gmtCreateTime = model.gmtCreateTime;
            this.gmtModifiedTime = model.gmtModifiedTime;
            this.image = model.image;
            this.imageBuildId = model.imageBuildId;
            this.imageBuildJobId = model.imageBuildJobId;
            this.imageBuildJobName = model.imageBuildJobName;
            this.imageBuildJobTags = model.imageBuildJobTags;
            this.imageId = model.imageId;
            this.overwriteImageTag = model.overwriteImageTag;
            this.requestId = model.requestId;
            this.resource = model.resource;
            this.targetRegistry = model.targetRegistry;
            this.userVpc = model.userVpc;
            this.workspaceId = model.workspaceId;
        } 

        /**
         * <p>The visibility of the image build.</p>
         * 
         * <strong>example:</strong>
         * <p>PUBLIC</p>
         */
        public Builder accessibility(String accessibility) {
            this.accessibility = accessibility;
            return this;
        }

        /**
         * <p>The build configuration, which specifies the content of the Dockerfile to be built.
         * BuildType currently supports the following two types:
         *  PackageInstallation: Installs software packages based on a specified image.
         *  CustomDockerfile: Builds an image based on a custom Dockerfile.</p>
         */
        public Builder buildConfig(BuildConfig buildConfig) {
            this.buildConfig = buildConfig;
            return this;
        }

        /**
         * <p>The creator.</p>
         * 
         * <strong>example:</strong>
         * <p>12345678********</p>
         */
        public Builder creator(String creator) {
            this.creator = creator;
            return this;
        }

        /**
         * <p>The creation time.</p>
         * 
         * <strong>example:</strong>
         * <p>2025-11-04T06:22:02.000Z</p>
         */
        public Builder gmtCreateTime(String gmtCreateTime) {
            this.gmtCreateTime = gmtCreateTime;
            return this;
        }

        /**
         * <p>The time when the image build record was last updated, in ISO 8601 format.</p>
         * 
         * <strong>example:</strong>
         * <p>2025-11-04T06:22:02.000Z</p>
         */
        public Builder gmtModifiedTime(String gmtModifiedTime) {
            this.gmtModifiedTime = gmtModifiedTime;
            return this;
        }

        /**
         * <p>The information about the custom image generated by the build, including the image name, description, URI, and labels.</p>
         */
        public Builder image(Image image) {
            this.image = image;
            return this;
        }

        /**
         * <p>The image build ID.</p>
         * 
         * <strong>example:</strong>
         * <p>build-****ks92</p>
         */
        public Builder imageBuildId(String imageBuildId) {
            this.imageBuildId = imageBuildId;
            return this;
        }

        /**
         * <p>The ID of the build task.</p>
         * 
         * <strong>example:</strong>
         * <p>dlc-****ks92</p>
         */
        public Builder imageBuildJobId(String imageBuildJobId) {
            this.imageBuildJobId = imageBuildJobId;
            return this;
        }

        /**
         * <p>The name of the image build task.</p>
         * 
         * <strong>example:</strong>
         * <p>build-my-image</p>
         */
        public Builder imageBuildJobName(String imageBuildJobName) {
            this.imageBuildJobName = imageBuildJobName;
            return this;
        }

        /**
         * <p>The user-defined tags for the image build job.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;labelKey&quot;:&quot;labelValue&quot;}</p>
         */
        public Builder imageBuildJobTags(java.util.Map<String, ?> imageBuildJobTags) {
            this.imageBuildJobTags = imageBuildJobTags;
            return this;
        }

        /**
         * <p>The ID of the custom image generated by the build job in the PAI workspace.</p>
         * 
         * <strong>example:</strong>
         * <p>image-4c62******53uor</p>
         */
        public Builder imageId(String imageId) {
            this.imageId = imageId;
            return this;
        }

        /**
         * <p>Specifies whether to overwrite the image tag.</p>
         */
        public Builder overwriteImageTag(Boolean overwriteImageTag) {
            this.overwriteImageTag = overwriteImageTag;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>681192FB-<strong><strong>-</strong></strong>-****-*****C9E4</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The runtime resources for the build task.</p>
         */
        public Builder resource(Resource resource) {
            this.resource = resource;
            return this;
        }

        /**
         * <p>The target image service configuration.</p>
         */
        public Builder targetRegistry(TargetRegistry targetRegistry) {
            this.targetRegistry = targetRegistry;
            return this;
        }

        /**
         * <p>The user VPC information.</p>
         */
        public Builder userVpc(UserVpc userVpc) {
            this.userVpc = userVpc;
            return this;
        }

        /**
         * <p>The workspace ID.</p>
         * 
         * <strong>example:</strong>
         * <p>12345</p>
         */
        public Builder workspaceId(String workspaceId) {
            this.workspaceId = workspaceId;
            return this;
        }

        public GetImageBuildResponseBody build() {
            return new GetImageBuildResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetImageBuildResponseBody} extends {@link TeaModel}
     *
     * <p>GetImageBuildResponseBody</p>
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
             * <p>The ID of the dataset in the workspace.</p>
             * 
             * <strong>example:</strong>
             * <p>d-************zbs</p>
             */
            public Builder dataSourceId(String dataSourceId) {
                this.dataSourceId = dataSourceId;
                return this;
            }

            /**
             * <p>The version of the dataset. If you specify this parameter, you must also specify DataSourceId.</p>
             * 
             * <strong>example:</strong>
             * <p>v1</p>
             */
            public Builder dataSourceVersion(String dataSourceVersion) {
                this.dataSourceVersion = dataSourceVersion;
                return this;
            }

            /**
             * <p>The read and write permissions for the mounted contextual build content.</p>
             * 
             * <strong>example:</strong>
             * <p>RO</p>
             */
            public Builder mountAccess(String mountAccess) {
                this.mountAccess = mountAccess;
                return this;
            }

            /**
             * <p>The mount path.</p>
             * 
             * <strong>example:</strong>
             * <p>/mnt/data/</p>
             */
            public Builder mountPath(String mountPath) {
                this.mountPath = mountPath;
                return this;
            }

            /**
             * <p>The custom dataset mount property. Currently, only OSS is supported.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;fs.oss.download.thread.concurrency&quot;:&quot;10&quot;}</p>
             */
            public Builder options(String options) {
                this.options = options;
                return this;
            }

            /**
             * <p>The storage path, including the endpoint. This parameter is mutually exclusive with DataSourceId.</p>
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
     * {@link GetImageBuildResponseBody} extends {@link TeaModel}
     *
     * <p>GetImageBuildResponseBody</p>
     */
    public static class BuildConfig extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("BuildType")
        private String buildType;

        @com.aliyun.core.annotation.NameInMap("DataSources")
        private java.util.List<DataSources> dataSources;

        @com.aliyun.core.annotation.NameInMap("Dockerfile")
        private String dockerfile;

        @com.aliyun.core.annotation.NameInMap("DockerfilePath")
        private String dockerfilePath;

        private BuildConfig(Builder builder) {
            this.buildType = builder.buildType;
            this.dataSources = builder.dataSources;
            this.dockerfile = builder.dockerfile;
            this.dockerfilePath = builder.dockerfilePath;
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

        public static final class Builder {
            private String buildType; 
            private java.util.List<DataSources> dataSources; 
            private String dockerfile; 
            private String dockerfilePath; 

            private Builder() {
            } 

            private Builder(BuildConfig model) {
                this.buildType = model.buildType;
                this.dataSources = model.dataSources;
                this.dockerfile = model.dockerfile;
                this.dockerfilePath = model.dockerfilePath;
            } 

            /**
             * <p>The image build method. A value of PackageInstallation indicates that software packages are installed on a specified base image. A value of CustomDockerfile indicates that an image is built by using a custom Dockerfile.</p>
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
             * <p>The content of the Dockerfile.</p>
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
             * <p>The path of the Dockerfile, which is a relative path to the mounted context path.</p>
             * 
             * <strong>example:</strong>
             * <p>docker/Dockerfile</p>
             */
            public Builder dockerfilePath(String dockerfilePath) {
                this.dockerfilePath = dockerfilePath;
                return this;
            }

            public BuildConfig build() {
                return new BuildConfig(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetImageBuildResponseBody} extends {@link TeaModel}
     *
     * <p>GetImageBuildResponseBody</p>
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
             * <p>The key of the image label, which identifies the name of the label.</p>
             * 
             * <strong>example:</strong>
             * <p>key1</p>
             */
            public Builder key(String key) {
                this.key = key;
                return this;
            }

            /**
             * <p>The value of the image label, which corresponds to the key in the same label.</p>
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
     * {@link GetImageBuildResponseBody} extends {@link TeaModel}
     *
     * <p>GetImageBuildResponseBody</p>
     */
    public static class Image extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("Labels")
        private java.util.List<Labels> labels;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("Uri")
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
             * <p>The description of the generated image in the workspace.</p>
             * 
             * <strong>example:</strong>
             * <p>Build test image</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>The list of labels used to tag the image in the workspace. Each label consists of a key and a value.</p>
             */
            public Builder labels(java.util.List<Labels> labels) {
                this.labels = labels;
                return this;
            }

            /**
             * <p>The display name of the generated image in the workspace.</p>
             * 
             * <strong>example:</strong>
             * <p>test-v1</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The full URI of the generated image in the target repository, including the repository domain name, namespace, repository name, and image version label (tag).</p>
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
     * {@link GetImageBuildResponseBody} extends {@link TeaModel}
     *
     * <p>GetImageBuildResponseBody</p>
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
             * <p>The number of CPU cores used by the image build task. For example, 4 indicates 4 cores.</p>
             * 
             * <strong>example:</strong>
             * <p>4</p>
             */
            public Builder CPU(String CPU) {
                this.CPU = CPU;
                return this;
            }

            /**
             * <p>The memory capacity used by the image build task. For example, 8Gi indicates 8 GiB.</p>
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
     * {@link GetImageBuildResponseBody} extends {@link TeaModel}
     *
     * <p>GetImageBuildResponseBody</p>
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
             * <p>The pay-as-you-go resource specification. You do not need to specify this parameter when you use subscription resources.</p>
             * 
             * <strong>example:</strong>
             * <p>ecs.c6.large</p>
             */
            public Builder ecsSpec(String ecsSpec) {
                this.ecsSpec = ecsSpec;
                return this;
            }

            /**
             * <p>The resource configuration. You do not need to specify this parameter when you use pay-as-you-go resources.</p>
             */
            public Builder resourceConfig(ResourceConfig resourceConfig) {
                this.resourceConfig = resourceConfig;
                return this;
            }

            /**
             * <p>The resource quota ID.</p>
             * 
             * <strong>example:</strong>
             * <p>quota123434</p>
             */
            public Builder resourceId(String resourceId) {
                this.resourceId = resourceId;
                return this;
            }

            /**
             * <p>The resource type. Example: Lingjun.</p>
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
     * {@link GetImageBuildResponseBody} extends {@link TeaModel}
     *
     * <p>GetImageBuildResponseBody</p>
     */
    public static class TargetRegistry extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("InstanceId")
        private String instanceId;

        @com.aliyun.core.annotation.NameInMap("Type")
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
             * <p>The ID of the Container Registry (ACR) Enterprise instance that stores the build output.</p>
             * 
             * <strong>example:</strong>
             * <p>cri-**abcd</p>
             */
            public Builder instanceId(String instanceId) {
                this.instanceId = instanceId;
                return this;
            }

            /**
             * <p>The type of the target image service. A value of AcrEnterprise indicates Container Registry (ACR) Enterprise Edition.</p>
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
     * {@link GetImageBuildResponseBody} extends {@link TeaModel}
     *
     * <p>GetImageBuildResponseBody</p>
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
             * <p>The default route network interface egress.</p>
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
             */
            public Builder extendedCidrs(java.util.List<String> extendedCidrs) {
                this.extendedCidrs = extendedCidrs;
                return this;
            }

            /**
             * <p>The security group ID.</p>
             * 
             * <strong>example:</strong>
             * <p>sg-abcdef**</p>
             */
            public Builder securityGroupId(String securityGroupId) {
                this.securityGroupId = securityGroupId;
                return this;
            }

            /**
             * <p>The vSwitch ID.</p>
             * 
             * <strong>example:</strong>
             * <p>vs-abcdef**</p>
             */
            public Builder switchId(String switchId) {
                this.switchId = switchId;
                return this;
            }

            /**
             * <p>The VPC ID.</p>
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
