// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.adbai20250812.models;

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
 * {@link CreateEmbodiedAIPlatformRequest} extends {@link RequestModel}
 *
 * <p>CreateEmbodiedAIPlatformRequest</p>
 */
public class CreateEmbodiedAIPlatformRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DBClusterId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String DBClusterId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DeviceCount")
    private Integer deviceCount;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("EnableLakeCache")
    private Boolean enableLakeCache;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("LakeCacheCapacityTB")
    private Long lakeCacheCapacityTB;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PlatformName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String platformName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RayConfig")
    private RayConfig rayConfig;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RayTrainConfig")
    private RayTrainConfig rayTrainConfig;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RegionId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("WebserverSpecName")
    private String webserverSpecName;

    private CreateEmbodiedAIPlatformRequest(Builder builder) {
        super(builder);
        this.DBClusterId = builder.DBClusterId;
        this.deviceCount = builder.deviceCount;
        this.enableLakeCache = builder.enableLakeCache;
        this.lakeCacheCapacityTB = builder.lakeCacheCapacityTB;
        this.platformName = builder.platformName;
        this.rayConfig = builder.rayConfig;
        this.rayTrainConfig = builder.rayTrainConfig;
        this.regionId = builder.regionId;
        this.webserverSpecName = builder.webserverSpecName;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateEmbodiedAIPlatformRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return DBClusterId
     */
    public String getDBClusterId() {
        return this.DBClusterId;
    }

    /**
     * @return deviceCount
     */
    public Integer getDeviceCount() {
        return this.deviceCount;
    }

    /**
     * @return enableLakeCache
     */
    public Boolean getEnableLakeCache() {
        return this.enableLakeCache;
    }

    /**
     * @return lakeCacheCapacityTB
     */
    public Long getLakeCacheCapacityTB() {
        return this.lakeCacheCapacityTB;
    }

    /**
     * @return platformName
     */
    public String getPlatformName() {
        return this.platformName;
    }

    /**
     * @return rayConfig
     */
    public RayConfig getRayConfig() {
        return this.rayConfig;
    }

    /**
     * @return rayTrainConfig
     */
    public RayTrainConfig getRayTrainConfig() {
        return this.rayTrainConfig;
    }

    /**
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    /**
     * @return webserverSpecName
     */
    public String getWebserverSpecName() {
        return this.webserverSpecName;
    }

    public static final class Builder extends Request.Builder<CreateEmbodiedAIPlatformRequest, Builder> {
        private String DBClusterId; 
        private Integer deviceCount; 
        private Boolean enableLakeCache; 
        private Long lakeCacheCapacityTB; 
        private String platformName; 
        private RayConfig rayConfig; 
        private RayTrainConfig rayTrainConfig; 
        private String regionId; 
        private String webserverSpecName; 

        private Builder() {
            super();
        } 

        private Builder(CreateEmbodiedAIPlatformRequest request) {
            super(request);
            this.DBClusterId = request.DBClusterId;
            this.deviceCount = request.deviceCount;
            this.enableLakeCache = request.enableLakeCache;
            this.lakeCacheCapacityTB = request.lakeCacheCapacityTB;
            this.platformName = request.platformName;
            this.rayConfig = request.rayConfig;
            this.rayTrainConfig = request.rayTrainConfig;
            this.regionId = request.regionId;
            this.webserverSpecName = request.webserverSpecName;
        } 

        /**
         * <p>The cluster ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>amv-bp11q28kvl688****</p>
         */
        public Builder DBClusterId(String DBClusterId) {
            this.putQueryParameter("DBClusterId", DBClusterId);
            this.DBClusterId = DBClusterId;
            return this;
        }

        /**
         * <p>The number of embodied devices.</p>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        public Builder deviceCount(Integer deviceCount) {
            this.putQueryParameter("DeviceCount", deviceCount);
            this.deviceCount = deviceCount;
            return this;
        }

        /**
         * <p>Specifies whether to enable LakeCache acceleration.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder enableLakeCache(Boolean enableLakeCache) {
            this.putQueryParameter("EnableLakeCache", enableLakeCache);
            this.enableLakeCache = enableLakeCache;
            return this;
        }

        /**
         * <p>The cluster capacity when LakeCache acceleration is enabled.</p>
         * 
         * <strong>example:</strong>
         * <p>8</p>
         */
        public Builder lakeCacheCapacityTB(Long lakeCacheCapacityTB) {
            this.putQueryParameter("LakeCacheCapacityTB", lakeCacheCapacityTB);
            this.lakeCacheCapacityTB = lakeCacheCapacityTB;
            return this;
        }

        /**
         * <p>The name of the embodied intelligence multimodal data platform.</p>
         * <blockquote>
         * <p>It must consist of lowercase letters, digits, and underscores. It must start with a letter and end with a letter or digit. It can be up to 16 characters in length.</p>
         * </blockquote>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>platform1</p>
         */
        public Builder platformName(String platformName) {
            this.putQueryParameter("PlatformName", platformName);
            this.platformName = platformName;
            return this;
        }

        /**
         * <p>The Ray specification information of the platform.</p>
         */
        public Builder rayConfig(RayConfig rayConfig) {
            String rayConfigShrink = shrink(rayConfig, "RayConfig", "json");
            this.putQueryParameter("RayConfig", rayConfigShrink);
            this.rayConfig = rayConfig;
            return this;
        }

        /**
         * <p>The development and training resource configuration.</p>
         */
        public Builder rayTrainConfig(RayTrainConfig rayTrainConfig) {
            String rayTrainConfigShrink = shrink(rayTrainConfig, "RayTrainConfig", "json");
            this.putQueryParameter("RayTrainConfig", rayTrainConfigShrink);
            this.rayTrainConfig = rayTrainConfig;
            return this;
        }

        /**
         * <p>The region ID.</p>
         * <blockquote>
         * <p>You can call the DescribeRegions operation to query the region ID of a specified Data Lakehouse Edition cluster.</p>
         * </blockquote>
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
         * <p>The Webserver specification of the platform.</p>
         * 
         * <strong>example:</strong>
         * <p>large</p>
         */
        public Builder webserverSpecName(String webserverSpecName) {
            this.putQueryParameter("WebserverSpecName", webserverSpecName);
            this.webserverSpecName = webserverSpecName;
            return this;
        }

        @Override
        public CreateEmbodiedAIPlatformRequest build() {
            return new CreateEmbodiedAIPlatformRequest(this);
        } 

    } 

    /**
     * 
     * {@link CreateEmbodiedAIPlatformRequest} extends {@link TeaModel}
     *
     * <p>CreateEmbodiedAIPlatformRequest</p>
     */
    public static class WorkerGroups extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AllocateUnit")
        private String allocateUnit;

        @com.aliyun.core.annotation.NameInMap("GroupName")
        private String groupName;

        @com.aliyun.core.annotation.NameInMap("MaxWorkerQuantity")
        private Integer maxWorkerQuantity;

        @com.aliyun.core.annotation.NameInMap("MinWorkerQuantity")
        private Integer minWorkerQuantity;

        @com.aliyun.core.annotation.NameInMap("WorkerDiskCapacity")
        private String workerDiskCapacity;

        @com.aliyun.core.annotation.NameInMap("WorkerSpecName")
        private String workerSpecName;

        @com.aliyun.core.annotation.NameInMap("WorkerSpecType")
        private String workerSpecType;

        private WorkerGroups(Builder builder) {
            this.allocateUnit = builder.allocateUnit;
            this.groupName = builder.groupName;
            this.maxWorkerQuantity = builder.maxWorkerQuantity;
            this.minWorkerQuantity = builder.minWorkerQuantity;
            this.workerDiskCapacity = builder.workerDiskCapacity;
            this.workerSpecName = builder.workerSpecName;
            this.workerSpecType = builder.workerSpecType;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static WorkerGroups create() {
            return builder().build();
        }

        /**
         * @return allocateUnit
         */
        public String getAllocateUnit() {
            return this.allocateUnit;
        }

        /**
         * @return groupName
         */
        public String getGroupName() {
            return this.groupName;
        }

        /**
         * @return maxWorkerQuantity
         */
        public Integer getMaxWorkerQuantity() {
            return this.maxWorkerQuantity;
        }

        /**
         * @return minWorkerQuantity
         */
        public Integer getMinWorkerQuantity() {
            return this.minWorkerQuantity;
        }

        /**
         * @return workerDiskCapacity
         */
        public String getWorkerDiskCapacity() {
            return this.workerDiskCapacity;
        }

        /**
         * @return workerSpecName
         */
        public String getWorkerSpecName() {
            return this.workerSpecName;
        }

        /**
         * @return workerSpecType
         */
        public String getWorkerSpecType() {
            return this.workerSpecType;
        }

        public static final class Builder {
            private String allocateUnit; 
            private String groupName; 
            private Integer maxWorkerQuantity; 
            private Integer minWorkerQuantity; 
            private String workerDiskCapacity; 
            private String workerSpecName; 
            private String workerSpecType; 

            private Builder() {
            } 

            private Builder(WorkerGroups model) {
                this.allocateUnit = model.allocateUnit;
                this.groupName = model.groupName;
                this.maxWorkerQuantity = model.maxWorkerQuantity;
                this.minWorkerQuantity = model.minWorkerQuantity;
                this.workerDiskCapacity = model.workerDiskCapacity;
                this.workerSpecName = model.workerSpecName;
                this.workerSpecType = model.workerSpecType;
            } 

            /**
             * <p>The allocation unit.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder allocateUnit(String allocateUnit) {
                this.allocateUnit = allocateUnit;
                return this;
            }

            /**
             * <p>The name of the worker group.</p>
             * 
             * <strong>example:</strong>
             * <p>test</p>
             */
            public Builder groupName(String groupName) {
                this.groupName = groupName;
                return this;
            }

            /**
             * <p>The maximum number of workers.</p>
             * 
             * <strong>example:</strong>
             * <p>2</p>
             */
            public Builder maxWorkerQuantity(Integer maxWorkerQuantity) {
                this.maxWorkerQuantity = maxWorkerQuantity;
                return this;
            }

            /**
             * <p>The minimum number of workers.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder minWorkerQuantity(Integer minWorkerQuantity) {
                this.minWorkerQuantity = minWorkerQuantity;
                return this;
            }

            /**
             * <p>The disk size of the worker node.</p>
             * 
             * <strong>example:</strong>
             * <p>100G</p>
             */
            public Builder workerDiskCapacity(String workerDiskCapacity) {
                this.workerDiskCapacity = workerDiskCapacity;
                return this;
            }

            /**
             * <p>The worker node specifications.</p>
             * 
             * <strong>example:</strong>
             * <p>xlarge</p>
             */
            public Builder workerSpecName(String workerSpecName) {
                this.workerSpecName = workerSpecName;
                return this;
            }

            /**
             * <p>The resource type of the worker node.</p>
             * 
             * <strong>example:</strong>
             * <p>CPU</p>
             */
            public Builder workerSpecType(String workerSpecType) {
                this.workerSpecType = workerSpecType;
                return this;
            }

            public WorkerGroups build() {
                return new WorkerGroups(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateEmbodiedAIPlatformRequest} extends {@link TeaModel}
     *
     * <p>CreateEmbodiedAIPlatformRequest</p>
     */
    public static class RayConfig extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Category")
        private String category;

        @com.aliyun.core.annotation.NameInMap("HeadSpec")
        private String headSpec;

        @com.aliyun.core.annotation.NameInMap("WorkerGroups")
        private java.util.List<WorkerGroups> workerGroups;

        private RayConfig(Builder builder) {
            this.category = builder.category;
            this.headSpec = builder.headSpec;
            this.workerGroups = builder.workerGroups;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static RayConfig create() {
            return builder().build();
        }

        /**
         * @return category
         */
        public String getCategory() {
            return this.category;
        }

        /**
         * @return headSpec
         */
        public String getHeadSpec() {
            return this.headSpec;
        }

        /**
         * @return workerGroups
         */
        public java.util.List<WorkerGroups> getWorkerGroups() {
            return this.workerGroups;
        }

        public static final class Builder {
            private String category; 
            private String headSpec; 
            private java.util.List<WorkerGroups> workerGroups; 

            private Builder() {
            } 

            private Builder(RayConfig model) {
                this.category = model.category;
                this.headSpec = model.headSpec;
                this.workerGroups = model.workerGroups;
            } 

            /**
             * <p>The type of the Ray cluster. Valid values:</p>
             * <ul>
             * <li><p>BASIC: Basic type, non-high-availability.</p>
             * </li>
             * <li><p>HIGH_AVAILABILITY: High-availability type.</p>
             * </li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>BASIC</p>
             */
            public Builder category(String category) {
                this.category = category;
                return this;
            }

            /**
             * <p>The head node specifications.</p>
             * 
             * <strong>example:</strong>
             * <p>xlarge</p>
             */
            public Builder headSpec(String headSpec) {
                this.headSpec = headSpec;
                return this;
            }

            /**
             * <p>The list of Ray worker group configuration information.</p>
             */
            public Builder workerGroups(java.util.List<WorkerGroups> workerGroups) {
                this.workerGroups = workerGroups;
                return this;
            }

            public RayConfig build() {
                return new RayConfig(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateEmbodiedAIPlatformRequest} extends {@link TeaModel}
     *
     * <p>CreateEmbodiedAIPlatformRequest</p>
     */
    public static class GpuSpecs extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AllocateUnit")
        private String allocateUnit;

        @com.aliyun.core.annotation.NameInMap("Count")
        private Long count;

        @com.aliyun.core.annotation.NameInMap("SpecName")
        private String specName;

        private GpuSpecs(Builder builder) {
            this.allocateUnit = builder.allocateUnit;
            this.count = builder.count;
            this.specName = builder.specName;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static GpuSpecs create() {
            return builder().build();
        }

        /**
         * @return allocateUnit
         */
        public String getAllocateUnit() {
            return this.allocateUnit;
        }

        /**
         * @return count
         */
        public Long getCount() {
            return this.count;
        }

        /**
         * @return specName
         */
        public String getSpecName() {
            return this.specName;
        }

        public static final class Builder {
            private String allocateUnit; 
            private Long count; 
            private String specName; 

            private Builder() {
            } 

            private Builder(GpuSpecs model) {
                this.allocateUnit = model.allocateUnit;
                this.count = model.count;
                this.specName = model.specName;
            } 

            /**
             * <p>The allocation unit.</p>
             * 
             * <strong>example:</strong>
             * <p>&quot;1&quot;</p>
             */
            public Builder allocateUnit(String allocateUnit) {
                this.allocateUnit = allocateUnit;
                return this;
            }

            /**
             * <p>The number of GPUs.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder count(Long count) {
                this.count = count;
                return this;
            }

            /**
             * <p>The GPU model.</p>
             * 
             * <strong>example:</strong>
             * <p>ADB.MLGrand.4</p>
             */
            public Builder specName(String specName) {
                this.specName = specName;
                return this;
            }

            public GpuSpecs build() {
                return new GpuSpecs(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateEmbodiedAIPlatformRequest} extends {@link TeaModel}
     *
     * <p>CreateEmbodiedAIPlatformRequest</p>
     */
    public static class AcrConfig extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("InstanceId")
        private String instanceId;

        @com.aliyun.core.annotation.NameInMap("Namespaces")
        private java.util.List<String> namespaces;

        @com.aliyun.core.annotation.NameInMap("Registry")
        private String registry;

        private AcrConfig(Builder builder) {
            this.instanceId = builder.instanceId;
            this.namespaces = builder.namespaces;
            this.registry = builder.registry;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static AcrConfig create() {
            return builder().build();
        }

        /**
         * @return instanceId
         */
        public String getInstanceId() {
            return this.instanceId;
        }

        /**
         * @return namespaces
         */
        public java.util.List<String> getNamespaces() {
            return this.namespaces;
        }

        /**
         * @return registry
         */
        public String getRegistry() {
            return this.registry;
        }

        public static final class Builder {
            private String instanceId; 
            private java.util.List<String> namespaces; 
            private String registry; 

            private Builder() {
            } 

            private Builder(AcrConfig model) {
                this.instanceId = model.instanceId;
                this.namespaces = model.namespaces;
                this.registry = model.registry;
            } 

            /**
             * <p>The instance ID of the image repository.</p>
             * 
             * <strong>example:</strong>
             * <p>cri-***</p>
             */
            public Builder instanceId(String instanceId) {
                this.instanceId = instanceId;
                return this;
            }

            /**
             * <p>The list of namespaces.</p>
             */
            public Builder namespaces(java.util.List<String> namespaces) {
                this.namespaces = namespaces;
                return this;
            }

            /**
             * <p>The address of the image repository instance.</p>
             * 
             * <strong>example:</strong>
             * <p>example-vpc.example-region.cr.aliyuncs.com</p>
             */
            public Builder registry(String registry) {
                this.registry = registry;
                return this;
            }

            public AcrConfig build() {
                return new AcrConfig(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateEmbodiedAIPlatformRequest} extends {@link TeaModel}
     *
     * <p>CreateEmbodiedAIPlatformRequest</p>
     */
    public static class TerminalConfig extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AcrConfig")
        private AcrConfig acrConfig;

        private TerminalConfig(Builder builder) {
            this.acrConfig = builder.acrConfig;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static TerminalConfig create() {
            return builder().build();
        }

        /**
         * @return acrConfig
         */
        public AcrConfig getAcrConfig() {
            return this.acrConfig;
        }

        public static final class Builder {
            private AcrConfig acrConfig; 

            private Builder() {
            } 

            private Builder(TerminalConfig model) {
                this.acrConfig = model.acrConfig;
            } 

            /**
             * <p>The image repository configuration.</p>
             */
            public Builder acrConfig(AcrConfig acrConfig) {
                this.acrConfig = acrConfig;
                return this;
            }

            public TerminalConfig build() {
                return new TerminalConfig(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateEmbodiedAIPlatformRequest} extends {@link TeaModel}
     *
     * <p>CreateEmbodiedAIPlatformRequest</p>
     */
    public static class RayTrainConfig extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("CpuAcu")
        private Long cpuAcu;

        @com.aliyun.core.annotation.NameInMap("GpuSpecs")
        private java.util.List<GpuSpecs> gpuSpecs;

        @com.aliyun.core.annotation.NameInMap("TerminalConfig")
        private TerminalConfig terminalConfig;

        private RayTrainConfig(Builder builder) {
            this.cpuAcu = builder.cpuAcu;
            this.gpuSpecs = builder.gpuSpecs;
            this.terminalConfig = builder.terminalConfig;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static RayTrainConfig create() {
            return builder().build();
        }

        /**
         * @return cpuAcu
         */
        public Long getCpuAcu() {
            return this.cpuAcu;
        }

        /**
         * @return gpuSpecs
         */
        public java.util.List<GpuSpecs> getGpuSpecs() {
            return this.gpuSpecs;
        }

        /**
         * @return terminalConfig
         */
        public TerminalConfig getTerminalConfig() {
            return this.terminalConfig;
        }

        public static final class Builder {
            private Long cpuAcu; 
            private java.util.List<GpuSpecs> gpuSpecs; 
            private TerminalConfig terminalConfig; 

            private Builder() {
            } 

            private Builder(RayTrainConfig model) {
                this.cpuAcu = model.cpuAcu;
                this.gpuSpecs = model.gpuSpecs;
                this.terminalConfig = model.terminalConfig;
            } 

            /**
             * <p>The number of CPU ACUs to purchase.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder cpuAcu(Long cpuAcu) {
                this.cpuAcu = cpuAcu;
                return this;
            }

            /**
             * <p>The list of GPU models to purchase.</p>
             */
            public Builder gpuSpecs(java.util.List<GpuSpecs> gpuSpecs) {
                this.gpuSpecs = gpuSpecs;
                return this;
            }

            /**
             * <p>The development machine configuration.</p>
             */
            public Builder terminalConfig(TerminalConfig terminalConfig) {
                this.terminalConfig = terminalConfig;
                return this;
            }

            public RayTrainConfig build() {
                return new RayTrainConfig(this);
            } 

        } 

    }
}
