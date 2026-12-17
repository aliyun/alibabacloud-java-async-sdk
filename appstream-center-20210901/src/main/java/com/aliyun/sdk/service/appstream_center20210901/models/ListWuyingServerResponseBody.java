// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.appstream_center20210901.models;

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
 * {@link ListWuyingServerResponseBody} extends {@link TeaModel}
 *
 * <p>ListWuyingServerResponseBody</p>
 */
public class ListWuyingServerResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("PageNumber")
    private Integer pageNumber;

    @com.aliyun.core.annotation.NameInMap("PageSize")
    private Integer pageSize;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("TotalCount")
    private Integer totalCount;

    @com.aliyun.core.annotation.NameInMap("WuyingServerList")
    private java.util.List<WuyingServerList> wuyingServerList;

    private ListWuyingServerResponseBody(Builder builder) {
        this.pageNumber = builder.pageNumber;
        this.pageSize = builder.pageSize;
        this.requestId = builder.requestId;
        this.totalCount = builder.totalCount;
        this.wuyingServerList = builder.wuyingServerList;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListWuyingServerResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return pageNumber
     */
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    /**
     * @return pageSize
     */
    public Integer getPageSize() {
        return this.pageSize;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return totalCount
     */
    public Integer getTotalCount() {
        return this.totalCount;
    }

    /**
     * @return wuyingServerList
     */
    public java.util.List<WuyingServerList> getWuyingServerList() {
        return this.wuyingServerList;
    }

    public static final class Builder {
        private Integer pageNumber; 
        private Integer pageSize; 
        private String requestId; 
        private Integer totalCount; 
        private java.util.List<WuyingServerList> wuyingServerList; 

        private Builder() {
        } 

        private Builder(ListWuyingServerResponseBody model) {
            this.pageNumber = model.pageNumber;
            this.pageSize = model.pageSize;
            this.requestId = model.requestId;
            this.totalCount = model.totalCount;
            this.wuyingServerList = model.wuyingServerList;
        } 

        /**
         * <p>The page number.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder pageNumber(Integer pageNumber) {
            this.pageNumber = pageNumber;
            return this;
        }

        /**
         * <p>The page size.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder pageSize(Integer pageSize) {
            this.pageSize = pageSize;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>1CBAFFAB-B697-4049-A9B1-67E1FC5F****</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The total count.</p>
         * 
         * <strong>example:</strong>
         * <p>15</p>
         */
        public Builder totalCount(Integer totalCount) {
            this.totalCount = totalCount;
            return this;
        }

        /**
         * <p>The list of workstation information.</p>
         */
        public Builder wuyingServerList(java.util.List<WuyingServerList> wuyingServerList) {
            this.wuyingServerList = wuyingServerList;
            return this;
        }

        public ListWuyingServerResponseBody build() {
            return new ListWuyingServerResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListWuyingServerResponseBody} extends {@link TeaModel}
     *
     * <p>ListWuyingServerResponseBody</p>
     */
    public static class DataDisk extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("DataDiskCategory")
        private String dataDiskCategory;

        @com.aliyun.core.annotation.NameInMap("DataDiskId")
        private String dataDiskId;

        @com.aliyun.core.annotation.NameInMap("DataDiskNo")
        private String dataDiskNo;

        @com.aliyun.core.annotation.NameInMap("DataDiskPerformanceLevel")
        private String dataDiskPerformanceLevel;

        @com.aliyun.core.annotation.NameInMap("DataDiskSize")
        private Integer dataDiskSize;

        private DataDisk(Builder builder) {
            this.dataDiskCategory = builder.dataDiskCategory;
            this.dataDiskId = builder.dataDiskId;
            this.dataDiskNo = builder.dataDiskNo;
            this.dataDiskPerformanceLevel = builder.dataDiskPerformanceLevel;
            this.dataDiskSize = builder.dataDiskSize;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static DataDisk create() {
            return builder().build();
        }

        /**
         * @return dataDiskCategory
         */
        public String getDataDiskCategory() {
            return this.dataDiskCategory;
        }

        /**
         * @return dataDiskId
         */
        public String getDataDiskId() {
            return this.dataDiskId;
        }

        /**
         * @return dataDiskNo
         */
        public String getDataDiskNo() {
            return this.dataDiskNo;
        }

        /**
         * @return dataDiskPerformanceLevel
         */
        public String getDataDiskPerformanceLevel() {
            return this.dataDiskPerformanceLevel;
        }

        /**
         * @return dataDiskSize
         */
        public Integer getDataDiskSize() {
            return this.dataDiskSize;
        }

        public static final class Builder {
            private String dataDiskCategory; 
            private String dataDiskId; 
            private String dataDiskNo; 
            private String dataDiskPerformanceLevel; 
            private Integer dataDiskSize; 

            private Builder() {
            } 

            private Builder(DataDisk model) {
                this.dataDiskCategory = model.dataDiskCategory;
                this.dataDiskId = model.dataDiskId;
                this.dataDiskNo = model.dataDiskNo;
                this.dataDiskPerformanceLevel = model.dataDiskPerformanceLevel;
                this.dataDiskSize = model.dataDiskSize;
            } 

            /**
             * <p>The data cloud disk category.</p>
             * 
             * <strong>example:</strong>
             * <p>cloud_auto</p>
             */
            public Builder dataDiskCategory(String dataDiskCategory) {
                this.dataDiskCategory = dataDiskCategory;
                return this;
            }

            /**
             * <p>The data cloud disk ID.</p>
             * 
             * <strong>example:</strong>
             * <p>d-bp1234567890abcde</p>
             */
            public Builder dataDiskId(String dataDiskId) {
                this.dataDiskId = dataDiskId;
                return this;
            }

            /**
             * <p>The data cloud disk sequence number.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder dataDiskNo(String dataDiskNo) {
                this.dataDiskNo = dataDiskNo;
                return this;
            }

            /**
             * <p>The data cloud disk performance level.</p>
             * 
             * <strong>example:</strong>
             * <p>PL0</p>
             */
            public Builder dataDiskPerformanceLevel(String dataDiskPerformanceLevel) {
                this.dataDiskPerformanceLevel = dataDiskPerformanceLevel;
                return this;
            }

            /**
             * <p>The data cloud disk size in GB.</p>
             * 
             * <strong>example:</strong>
             * <p>200</p>
             */
            public Builder dataDiskSize(Integer dataDiskSize) {
                this.dataDiskSize = dataDiskSize;
                return this;
            }

            public DataDisk build() {
                return new DataDisk(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListWuyingServerResponseBody} extends {@link TeaModel}
     *
     * <p>ListWuyingServerResponseBody</p>
     */
    public static class InstanceInfoList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("InstanceId")
        private String instanceId;

        @com.aliyun.core.annotation.NameInMap("NetworkInterfaceId")
        private String networkInterfaceId;

        private InstanceInfoList(Builder builder) {
            this.instanceId = builder.instanceId;
            this.networkInterfaceId = builder.networkInterfaceId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static InstanceInfoList create() {
            return builder().build();
        }

        /**
         * @return instanceId
         */
        public String getInstanceId() {
            return this.instanceId;
        }

        /**
         * @return networkInterfaceId
         */
        public String getNetworkInterfaceId() {
            return this.networkInterfaceId;
        }

        public static final class Builder {
            private String instanceId; 
            private String networkInterfaceId; 

            private Builder() {
            } 

            private Builder(InstanceInfoList model) {
                this.instanceId = model.instanceId;
                this.networkInterfaceId = model.networkInterfaceId;
            } 

            /**
             * <p>The instance ID.</p>
             * 
             * <strong>example:</strong>
             * <p>p-0ceitx****c5</p>
             */
            public Builder instanceId(String instanceId) {
                this.instanceId = instanceId;
                return this;
            }

            /**
             * <p>The ID of the elastic network interface (ENI).</p>
             * 
             * <strong>example:</strong>
             * <p>eni-uf65b****dfnt3wb</p>
             */
            public Builder networkInterfaceId(String networkInterfaceId) {
                this.networkInterfaceId = networkInterfaceId;
                return this;
            }

            public InstanceInfoList build() {
                return new InstanceInfoList(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListWuyingServerResponseBody} extends {@link TeaModel}
     *
     * <p>ListWuyingServerResponseBody</p>
     */
    public static class PrivateIpSets extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Primary")
        private Boolean primary;

        @com.aliyun.core.annotation.NameInMap("PrivateIpAddress")
        private String privateIpAddress;

        private PrivateIpSets(Builder builder) {
            this.primary = builder.primary;
            this.privateIpAddress = builder.privateIpAddress;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static PrivateIpSets create() {
            return builder().build();
        }

        /**
         * @return primary
         */
        public Boolean getPrimary() {
            return this.primary;
        }

        /**
         * @return privateIpAddress
         */
        public String getPrivateIpAddress() {
            return this.privateIpAddress;
        }

        public static final class Builder {
            private Boolean primary; 
            private String privateIpAddress; 

            private Builder() {
            } 

            private Builder(PrivateIpSets model) {
                this.primary = model.primary;
                this.privateIpAddress = model.privateIpAddress;
            } 

            /**
             * <p>Indicates whether the IP address is the primary private IP address. A value of true indicates the primary private IP address, and a value of false indicates a secondary private IP address.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder primary(Boolean primary) {
                this.primary = primary;
                return this;
            }

            /**
             * <p>The private IP address.</p>
             * 
             * <strong>example:</strong>
             * <p>10.0.0.1</p>
             */
            public Builder privateIpAddress(String privateIpAddress) {
                this.privateIpAddress = privateIpAddress;
                return this;
            }

            public PrivateIpSets build() {
                return new PrivateIpSets(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListWuyingServerResponseBody} extends {@link TeaModel}
     *
     * <p>ListWuyingServerResponseBody</p>
     */
    public static class ServerInstanceTypeInfo extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Cpu")
        private String cpu;

        @com.aliyun.core.annotation.NameInMap("Gpu")
        private String gpu;

        @com.aliyun.core.annotation.NameInMap("GpuMemory")
        private Integer gpuMemory;

        @com.aliyun.core.annotation.NameInMap("GpuSpec")
        private String gpuSpec;

        @com.aliyun.core.annotation.NameInMap("Memory")
        private Integer memory;

        @com.aliyun.core.annotation.NameInMap("ServerInstanceType")
        private String serverInstanceType;

        private ServerInstanceTypeInfo(Builder builder) {
            this.cpu = builder.cpu;
            this.gpu = builder.gpu;
            this.gpuMemory = builder.gpuMemory;
            this.gpuSpec = builder.gpuSpec;
            this.memory = builder.memory;
            this.serverInstanceType = builder.serverInstanceType;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ServerInstanceTypeInfo create() {
            return builder().build();
        }

        /**
         * @return cpu
         */
        public String getCpu() {
            return this.cpu;
        }

        /**
         * @return gpu
         */
        public String getGpu() {
            return this.gpu;
        }

        /**
         * @return gpuMemory
         */
        public Integer getGpuMemory() {
            return this.gpuMemory;
        }

        /**
         * @return gpuSpec
         */
        public String getGpuSpec() {
            return this.gpuSpec;
        }

        /**
         * @return memory
         */
        public Integer getMemory() {
            return this.memory;
        }

        /**
         * @return serverInstanceType
         */
        public String getServerInstanceType() {
            return this.serverInstanceType;
        }

        public static final class Builder {
            private String cpu; 
            private String gpu; 
            private Integer gpuMemory; 
            private String gpuSpec; 
            private Integer memory; 
            private String serverInstanceType; 

            private Builder() {
            } 

            private Builder(ServerInstanceTypeInfo model) {
                this.cpu = model.cpu;
                this.gpu = model.gpu;
                this.gpuMemory = model.gpuMemory;
                this.gpuSpec = model.gpuSpec;
                this.memory = model.memory;
                this.serverInstanceType = model.serverInstanceType;
            } 

            /**
             * <p>The number of vCPUs.</p>
             * 
             * <strong>example:</strong>
             * <p>96</p>
             */
            public Builder cpu(String cpu) {
                this.cpu = cpu;
                return this;
            }

            /**
             * <p>The number of GPUs.</p>
             * 
             * <strong>example:</strong>
             * <p>4</p>
             */
            public Builder gpu(String gpu) {
                this.gpu = gpu;
                return this;
            }

            /**
             * <p>The GPU memory size in MB.</p>
             * 
             * <strong>example:</strong>
             * <p>196608</p>
             */
            public Builder gpuMemory(Integer gpuMemory) {
                this.gpuMemory = gpuMemory;
                return this;
            }

            /**
             * <p>The GPU specifications.</p>
             * 
             * <strong>example:</strong>
             * <p>NVIDIA T4</p>
             */
            public Builder gpuSpec(String gpuSpec) {
                this.gpuSpec = gpuSpec;
                return this;
            }

            /**
             * <p>The memory size in MB.</p>
             * 
             * <strong>example:</strong>
             * <p>393216</p>
             */
            public Builder memory(Integer memory) {
                this.memory = memory;
                return this;
            }

            /**
             * <p>The workstation specification.</p>
             * 
             * <strong>example:</strong>
             * <p>eds.proworkstation_flagship_elite_ne.96c384g.192g4x</p>
             */
            public Builder serverInstanceType(String serverInstanceType) {
                this.serverInstanceType = serverInstanceType;
                return this;
            }

            public ServerInstanceTypeInfo build() {
                return new ServerInstanceTypeInfo(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListWuyingServerResponseBody} extends {@link TeaModel}
     *
     * <p>ListWuyingServerResponseBody</p>
     */
    public static class ServerModelInfo extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("InferenceEngine")
        private String inferenceEngine;

        @com.aliyun.core.annotation.NameInMap("InputModalities")
        private java.util.List<String> inputModalities;

        @com.aliyun.core.annotation.NameInMap("MaxModelLen")
        private Long maxModelLen;

        @com.aliyun.core.annotation.NameInMap("MaxNumSeqs")
        private Integer maxNumSeqs;

        @com.aliyun.core.annotation.NameInMap("ModelAccessMethod")
        private String modelAccessMethod;

        @com.aliyun.core.annotation.NameInMap("ModelId")
        private String modelId;

        @com.aliyun.core.annotation.NameInMap("ModelName")
        private String modelName;

        @com.aliyun.core.annotation.NameInMap("ModelServiceInferenceStatus")
        private String modelServiceInferenceStatus;

        @com.aliyun.core.annotation.NameInMap("OutputModalities")
        private java.util.List<String> outputModalities;

        @com.aliyun.core.annotation.NameInMap("RunConfig")
        private java.util.Map<String, ?> runConfig;

        @com.aliyun.core.annotation.NameInMap("ServedModelName")
        private String servedModelName;

        private ServerModelInfo(Builder builder) {
            this.inferenceEngine = builder.inferenceEngine;
            this.inputModalities = builder.inputModalities;
            this.maxModelLen = builder.maxModelLen;
            this.maxNumSeqs = builder.maxNumSeqs;
            this.modelAccessMethod = builder.modelAccessMethod;
            this.modelId = builder.modelId;
            this.modelName = builder.modelName;
            this.modelServiceInferenceStatus = builder.modelServiceInferenceStatus;
            this.outputModalities = builder.outputModalities;
            this.runConfig = builder.runConfig;
            this.servedModelName = builder.servedModelName;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ServerModelInfo create() {
            return builder().build();
        }

        /**
         * @return inferenceEngine
         */
        public String getInferenceEngine() {
            return this.inferenceEngine;
        }

        /**
         * @return inputModalities
         */
        public java.util.List<String> getInputModalities() {
            return this.inputModalities;
        }

        /**
         * @return maxModelLen
         */
        public Long getMaxModelLen() {
            return this.maxModelLen;
        }

        /**
         * @return maxNumSeqs
         */
        public Integer getMaxNumSeqs() {
            return this.maxNumSeqs;
        }

        /**
         * @return modelAccessMethod
         */
        public String getModelAccessMethod() {
            return this.modelAccessMethod;
        }

        /**
         * @return modelId
         */
        public String getModelId() {
            return this.modelId;
        }

        /**
         * @return modelName
         */
        public String getModelName() {
            return this.modelName;
        }

        /**
         * @return modelServiceInferenceStatus
         */
        public String getModelServiceInferenceStatus() {
            return this.modelServiceInferenceStatus;
        }

        /**
         * @return outputModalities
         */
        public java.util.List<String> getOutputModalities() {
            return this.outputModalities;
        }

        /**
         * @return runConfig
         */
        public java.util.Map<String, ?> getRunConfig() {
            return this.runConfig;
        }

        /**
         * @return servedModelName
         */
        public String getServedModelName() {
            return this.servedModelName;
        }

        public static final class Builder {
            private String inferenceEngine; 
            private java.util.List<String> inputModalities; 
            private Long maxModelLen; 
            private Integer maxNumSeqs; 
            private String modelAccessMethod; 
            private String modelId; 
            private String modelName; 
            private String modelServiceInferenceStatus; 
            private java.util.List<String> outputModalities; 
            private java.util.Map<String, ?> runConfig; 
            private String servedModelName; 

            private Builder() {
            } 

            private Builder(ServerModelInfo model) {
                this.inferenceEngine = model.inferenceEngine;
                this.inputModalities = model.inputModalities;
                this.maxModelLen = model.maxModelLen;
                this.maxNumSeqs = model.maxNumSeqs;
                this.modelAccessMethod = model.modelAccessMethod;
                this.modelId = model.modelId;
                this.modelName = model.modelName;
                this.modelServiceInferenceStatus = model.modelServiceInferenceStatus;
                this.outputModalities = model.outputModalities;
                this.runConfig = model.runConfig;
                this.servedModelName = model.servedModelName;
            } 

            /**
             * <p>The default inference engine in the deployment configuration.</p>
             * 
             * <strong>example:</strong>
             * <p>vLLM</p>
             */
            public Builder inferenceEngine(String inferenceEngine) {
                this.inferenceEngine = inferenceEngine;
                return this;
            }

            /**
             * <p>The list of model input modalities.</p>
             * 
             * <strong>example:</strong>
             * <p>[&quot;text&quot;]</p>
             */
            public Builder inputModalities(java.util.List<String> inputModalities) {
                this.inputModalities = inputModalities;
                return this;
            }

            /**
             * <p>The maximum context length in the runtime configuration, measured in tokens.</p>
             * 
             * <strong>example:</strong>
             * <p>16384</p>
             */
            public Builder maxModelLen(Long maxModelLen) {
                this.maxModelLen = maxModelLen;
                return this;
            }

            /**
             * <p>The maximum concurrency in the runtime configuration.</p>
             * 
             * <strong>example:</strong>
             * <p>4</p>
             */
            public Builder maxNumSeqs(Integer maxNumSeqs) {
                this.maxNumSeqs = maxNumSeqs;
                return this;
            }

            /**
             * <p>The model access method. Valid values: Normal for standard access and Lan for LAN access.</p>
             * 
             * <strong>example:</strong>
             * <p>Lan</p>
             */
            public Builder modelAccessMethod(String modelAccessMethod) {
                this.modelAccessMethod = modelAccessMethod;
                return this;
            }

            /**
             * <p>The ID of the real model associated with the workspace.</p>
             * 
             * <strong>example:</strong>
             * <p>demo-model</p>
             */
            public Builder modelId(String modelId) {
                this.modelId = modelId;
                return this;
            }

            /**
             * <p>The display name of the model.</p>
             * 
             * <strong>example:</strong>
             * <p>Sample model</p>
             */
            public Builder modelName(String modelName) {
                this.modelName = modelName;
                return this;
            }

            /**
             * <p>The model service inference status reported by the unique persistent session of the workspace. This field is omitted when no status is available.</p>
             * 
             * <strong>example:</strong>
             * <p>Running</p>
             */
            public Builder modelServiceInferenceStatus(String modelServiceInferenceStatus) {
                this.modelServiceInferenceStatus = modelServiceInferenceStatus;
                return this;
            }

            /**
             * <p>The list of model output modalities.</p>
             * 
             * <strong>example:</strong>
             * <p>[&quot;text&quot;]</p>
             */
            public Builder outputModalities(java.util.List<String> outputModalities) {
                this.outputModalities = outputModalities;
                return this;
            }

            /**
             * <p>The model runtime parameters saved during workspace creation. The key names and JSON value types are returned based on the purchased specifications.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;serviceType&quot;:&quot;ref2va&quot;,&quot;steps&quot;:20}</p>
             */
            public Builder runConfig(java.util.Map<String, ?> runConfig) {
                this.runConfig = runConfig;
                return this;
            }

            /**
             * <p>The custom model ID used when accessing the model service.</p>
             * 
             * <strong>example:</strong>
             * <p>demo-model</p>
             */
            public Builder servedModelName(String servedModelName) {
                this.servedModelName = servedModelName;
                return this;
            }

            public ServerModelInfo build() {
                return new ServerModelInfo(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListWuyingServerResponseBody} extends {@link TeaModel}
     *
     * <p>ListWuyingServerResponseBody</p>
     */
    public static class Sessions extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ResourceSessionStartTime")
        private String resourceSessionStartTime;

        @com.aliyun.core.annotation.NameInMap("UserId")
        private String userId;

        private Sessions(Builder builder) {
            this.resourceSessionStartTime = builder.resourceSessionStartTime;
            this.userId = builder.userId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Sessions create() {
            return builder().build();
        }

        /**
         * @return resourceSessionStartTime
         */
        public String getResourceSessionStartTime() {
            return this.resourceSessionStartTime;
        }

        /**
         * @return userId
         */
        public String getUserId() {
            return this.userId;
        }

        public static final class Builder {
            private String resourceSessionStartTime; 
            private String userId; 

            private Builder() {
            } 

            private Builder(Sessions model) {
                this.resourceSessionStartTime = model.resourceSessionStartTime;
                this.userId = model.userId;
            } 

            /**
             * <p>The start time of the session in ISO 8601 format.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-01-01T08:00:00Z</p>
             */
            public Builder resourceSessionStartTime(String resourceSessionStartTime) {
                this.resourceSessionStartTime = resourceSessionStartTime;
                return this;
            }

            /**
             * <p>The user ID.</p>
             * 
             * <strong>example:</strong>
             * <p>user1</p>
             */
            public Builder userId(String userId) {
                this.userId = userId;
                return this;
            }

            public Sessions build() {
                return new Sessions(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListWuyingServerResponseBody} extends {@link TeaModel}
     *
     * <p>ListWuyingServerResponseBody</p>
     */
    public static class WuyingServerList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AddVirtualNodePoolStatus")
        private String addVirtualNodePoolStatus;

        @com.aliyun.core.annotation.NameInMap("AliUid")
        private Long aliUid;

        @com.aliyun.core.annotation.NameInMap("Bandwidth")
        private Integer bandwidth;

        @com.aliyun.core.annotation.NameInMap("BizRegionId")
        private String bizRegionId;

        @com.aliyun.core.annotation.NameInMap("ChargeType")
        private String chargeType;

        @com.aliyun.core.annotation.NameInMap("CreateTime")
        private String createTime;

        @com.aliyun.core.annotation.NameInMap("DataDisk")
        private java.util.List<DataDisk> dataDisk;

        @com.aliyun.core.annotation.NameInMap("EniPrivateIpAddressQuantity")
        private Integer eniPrivateIpAddressQuantity;

        @com.aliyun.core.annotation.NameInMap("ErdmaStatus")
        private String erdmaStatus;

        @com.aliyun.core.annotation.NameInMap("ExpiredTime")
        private String expiredTime;

        @com.aliyun.core.annotation.NameInMap("FotaVersion")
        private String fotaVersion;

        @com.aliyun.core.annotation.NameInMap("ImageId")
        private String imageId;

        @com.aliyun.core.annotation.NameInMap("ImageName")
        private String imageName;

        @com.aliyun.core.annotation.NameInMap("InstanceInfoList")
        private java.util.List<InstanceInfoList> instanceInfoList;

        @com.aliyun.core.annotation.NameInMap("MaxPrice")
        private Float maxPrice;

        @com.aliyun.core.annotation.NameInMap("NetworkInterfaceIp")
        private String networkInterfaceIp;

        @com.aliyun.core.annotation.NameInMap("OfficeSiteId")
        private String officeSiteId;

        @com.aliyun.core.annotation.NameInMap("OfficeSiteName")
        private String officeSiteName;

        @com.aliyun.core.annotation.NameInMap("OfficeSiteType")
        private String officeSiteType;

        @com.aliyun.core.annotation.NameInMap("OsType")
        private String osType;

        @com.aliyun.core.annotation.NameInMap("PolicyGroupIdList")
        private java.util.List<String> policyGroupIdList;

        @com.aliyun.core.annotation.NameInMap("PrivateIpSets")
        private java.util.List<PrivateIpSets> privateIpSets;

        @com.aliyun.core.annotation.NameInMap("ResourceSessionStatus")
        private String resourceSessionStatus;

        @com.aliyun.core.annotation.NameInMap("SecurityGroupIds")
        private java.util.List<String> securityGroupIds;

        @com.aliyun.core.annotation.NameInMap("ServerInstanceTypeInfo")
        private ServerInstanceTypeInfo serverInstanceTypeInfo;

        @com.aliyun.core.annotation.NameInMap("ServerModelInfo")
        private ServerModelInfo serverModelInfo;

        @com.aliyun.core.annotation.NameInMap("Sessions")
        private java.util.List<Sessions> sessions;

        @com.aliyun.core.annotation.NameInMap("Status")
        private String status;

        @com.aliyun.core.annotation.NameInMap("SubPayType")
        private String subPayType;

        @com.aliyun.core.annotation.NameInMap("SupportASP")
        private Boolean supportASP;

        @com.aliyun.core.annotation.NameInMap("SystemDiskCategory")
        private String systemDiskCategory;

        @com.aliyun.core.annotation.NameInMap("SystemDiskId")
        private String systemDiskId;

        @com.aliyun.core.annotation.NameInMap("SystemDiskPerformanceLevel")
        private String systemDiskPerformanceLevel;

        @com.aliyun.core.annotation.NameInMap("SystemDiskSize")
        private Integer systemDiskSize;

        @com.aliyun.core.annotation.NameInMap("TimerGroupId")
        private String timerGroupId;

        @com.aliyun.core.annotation.NameInMap("Users")
        private java.util.List<String> users;

        @com.aliyun.core.annotation.NameInMap("VirtualKubeletIp")
        private String virtualKubeletIp;

        @com.aliyun.core.annotation.NameInMap("VirtualNodePoolId")
        private String virtualNodePoolId;

        @com.aliyun.core.annotation.NameInMap("VkUpgradeNeeded")
        private Boolean vkUpgradeNeeded;

        @com.aliyun.core.annotation.NameInMap("VkVersion")
        private String vkVersion;

        @com.aliyun.core.annotation.NameInMap("WuyingServerId")
        private String wuyingServerId;

        @com.aliyun.core.annotation.NameInMap("WuyingServerName")
        private String wuyingServerName;

        @com.aliyun.core.annotation.NameInMap("ZoneId")
        private String zoneId;

        private WuyingServerList(Builder builder) {
            this.addVirtualNodePoolStatus = builder.addVirtualNodePoolStatus;
            this.aliUid = builder.aliUid;
            this.bandwidth = builder.bandwidth;
            this.bizRegionId = builder.bizRegionId;
            this.chargeType = builder.chargeType;
            this.createTime = builder.createTime;
            this.dataDisk = builder.dataDisk;
            this.eniPrivateIpAddressQuantity = builder.eniPrivateIpAddressQuantity;
            this.erdmaStatus = builder.erdmaStatus;
            this.expiredTime = builder.expiredTime;
            this.fotaVersion = builder.fotaVersion;
            this.imageId = builder.imageId;
            this.imageName = builder.imageName;
            this.instanceInfoList = builder.instanceInfoList;
            this.maxPrice = builder.maxPrice;
            this.networkInterfaceIp = builder.networkInterfaceIp;
            this.officeSiteId = builder.officeSiteId;
            this.officeSiteName = builder.officeSiteName;
            this.officeSiteType = builder.officeSiteType;
            this.osType = builder.osType;
            this.policyGroupIdList = builder.policyGroupIdList;
            this.privateIpSets = builder.privateIpSets;
            this.resourceSessionStatus = builder.resourceSessionStatus;
            this.securityGroupIds = builder.securityGroupIds;
            this.serverInstanceTypeInfo = builder.serverInstanceTypeInfo;
            this.serverModelInfo = builder.serverModelInfo;
            this.sessions = builder.sessions;
            this.status = builder.status;
            this.subPayType = builder.subPayType;
            this.supportASP = builder.supportASP;
            this.systemDiskCategory = builder.systemDiskCategory;
            this.systemDiskId = builder.systemDiskId;
            this.systemDiskPerformanceLevel = builder.systemDiskPerformanceLevel;
            this.systemDiskSize = builder.systemDiskSize;
            this.timerGroupId = builder.timerGroupId;
            this.users = builder.users;
            this.virtualKubeletIp = builder.virtualKubeletIp;
            this.virtualNodePoolId = builder.virtualNodePoolId;
            this.vkUpgradeNeeded = builder.vkUpgradeNeeded;
            this.vkVersion = builder.vkVersion;
            this.wuyingServerId = builder.wuyingServerId;
            this.wuyingServerName = builder.wuyingServerName;
            this.zoneId = builder.zoneId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static WuyingServerList create() {
            return builder().build();
        }

        /**
         * @return addVirtualNodePoolStatus
         */
        public String getAddVirtualNodePoolStatus() {
            return this.addVirtualNodePoolStatus;
        }

        /**
         * @return aliUid
         */
        public Long getAliUid() {
            return this.aliUid;
        }

        /**
         * @return bandwidth
         */
        public Integer getBandwidth() {
            return this.bandwidth;
        }

        /**
         * @return bizRegionId
         */
        public String getBizRegionId() {
            return this.bizRegionId;
        }

        /**
         * @return chargeType
         */
        public String getChargeType() {
            return this.chargeType;
        }

        /**
         * @return createTime
         */
        public String getCreateTime() {
            return this.createTime;
        }

        /**
         * @return dataDisk
         */
        public java.util.List<DataDisk> getDataDisk() {
            return this.dataDisk;
        }

        /**
         * @return eniPrivateIpAddressQuantity
         */
        public Integer getEniPrivateIpAddressQuantity() {
            return this.eniPrivateIpAddressQuantity;
        }

        /**
         * @return erdmaStatus
         */
        public String getErdmaStatus() {
            return this.erdmaStatus;
        }

        /**
         * @return expiredTime
         */
        public String getExpiredTime() {
            return this.expiredTime;
        }

        /**
         * @return fotaVersion
         */
        public String getFotaVersion() {
            return this.fotaVersion;
        }

        /**
         * @return imageId
         */
        public String getImageId() {
            return this.imageId;
        }

        /**
         * @return imageName
         */
        public String getImageName() {
            return this.imageName;
        }

        /**
         * @return instanceInfoList
         */
        public java.util.List<InstanceInfoList> getInstanceInfoList() {
            return this.instanceInfoList;
        }

        /**
         * @return maxPrice
         */
        public Float getMaxPrice() {
            return this.maxPrice;
        }

        /**
         * @return networkInterfaceIp
         */
        public String getNetworkInterfaceIp() {
            return this.networkInterfaceIp;
        }

        /**
         * @return officeSiteId
         */
        public String getOfficeSiteId() {
            return this.officeSiteId;
        }

        /**
         * @return officeSiteName
         */
        public String getOfficeSiteName() {
            return this.officeSiteName;
        }

        /**
         * @return officeSiteType
         */
        public String getOfficeSiteType() {
            return this.officeSiteType;
        }

        /**
         * @return osType
         */
        public String getOsType() {
            return this.osType;
        }

        /**
         * @return policyGroupIdList
         */
        public java.util.List<String> getPolicyGroupIdList() {
            return this.policyGroupIdList;
        }

        /**
         * @return privateIpSets
         */
        public java.util.List<PrivateIpSets> getPrivateIpSets() {
            return this.privateIpSets;
        }

        /**
         * @return resourceSessionStatus
         */
        public String getResourceSessionStatus() {
            return this.resourceSessionStatus;
        }

        /**
         * @return securityGroupIds
         */
        public java.util.List<String> getSecurityGroupIds() {
            return this.securityGroupIds;
        }

        /**
         * @return serverInstanceTypeInfo
         */
        public ServerInstanceTypeInfo getServerInstanceTypeInfo() {
            return this.serverInstanceTypeInfo;
        }

        /**
         * @return serverModelInfo
         */
        public ServerModelInfo getServerModelInfo() {
            return this.serverModelInfo;
        }

        /**
         * @return sessions
         */
        public java.util.List<Sessions> getSessions() {
            return this.sessions;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        /**
         * @return subPayType
         */
        public String getSubPayType() {
            return this.subPayType;
        }

        /**
         * @return supportASP
         */
        public Boolean getSupportASP() {
            return this.supportASP;
        }

        /**
         * @return systemDiskCategory
         */
        public String getSystemDiskCategory() {
            return this.systemDiskCategory;
        }

        /**
         * @return systemDiskId
         */
        public String getSystemDiskId() {
            return this.systemDiskId;
        }

        /**
         * @return systemDiskPerformanceLevel
         */
        public String getSystemDiskPerformanceLevel() {
            return this.systemDiskPerformanceLevel;
        }

        /**
         * @return systemDiskSize
         */
        public Integer getSystemDiskSize() {
            return this.systemDiskSize;
        }

        /**
         * @return timerGroupId
         */
        public String getTimerGroupId() {
            return this.timerGroupId;
        }

        /**
         * @return users
         */
        public java.util.List<String> getUsers() {
            return this.users;
        }

        /**
         * @return virtualKubeletIp
         */
        public String getVirtualKubeletIp() {
            return this.virtualKubeletIp;
        }

        /**
         * @return virtualNodePoolId
         */
        public String getVirtualNodePoolId() {
            return this.virtualNodePoolId;
        }

        /**
         * @return vkUpgradeNeeded
         */
        public Boolean getVkUpgradeNeeded() {
            return this.vkUpgradeNeeded;
        }

        /**
         * @return vkVersion
         */
        public String getVkVersion() {
            return this.vkVersion;
        }

        /**
         * @return wuyingServerId
         */
        public String getWuyingServerId() {
            return this.wuyingServerId;
        }

        /**
         * @return wuyingServerName
         */
        public String getWuyingServerName() {
            return this.wuyingServerName;
        }

        /**
         * @return zoneId
         */
        public String getZoneId() {
            return this.zoneId;
        }

        public static final class Builder {
            private String addVirtualNodePoolStatus; 
            private Long aliUid; 
            private Integer bandwidth; 
            private String bizRegionId; 
            private String chargeType; 
            private String createTime; 
            private java.util.List<DataDisk> dataDisk; 
            private Integer eniPrivateIpAddressQuantity; 
            private String erdmaStatus; 
            private String expiredTime; 
            private String fotaVersion; 
            private String imageId; 
            private String imageName; 
            private java.util.List<InstanceInfoList> instanceInfoList; 
            private Float maxPrice; 
            private String networkInterfaceIp; 
            private String officeSiteId; 
            private String officeSiteName; 
            private String officeSiteType; 
            private String osType; 
            private java.util.List<String> policyGroupIdList; 
            private java.util.List<PrivateIpSets> privateIpSets; 
            private String resourceSessionStatus; 
            private java.util.List<String> securityGroupIds; 
            private ServerInstanceTypeInfo serverInstanceTypeInfo; 
            private ServerModelInfo serverModelInfo; 
            private java.util.List<Sessions> sessions; 
            private String status; 
            private String subPayType; 
            private Boolean supportASP; 
            private String systemDiskCategory; 
            private String systemDiskId; 
            private String systemDiskPerformanceLevel; 
            private Integer systemDiskSize; 
            private String timerGroupId; 
            private java.util.List<String> users; 
            private String virtualKubeletIp; 
            private String virtualNodePoolId; 
            private Boolean vkUpgradeNeeded; 
            private String vkVersion; 
            private String wuyingServerId; 
            private String wuyingServerName; 
            private String zoneId; 

            private Builder() {
            } 

            private Builder(WuyingServerList model) {
                this.addVirtualNodePoolStatus = model.addVirtualNodePoolStatus;
                this.aliUid = model.aliUid;
                this.bandwidth = model.bandwidth;
                this.bizRegionId = model.bizRegionId;
                this.chargeType = model.chargeType;
                this.createTime = model.createTime;
                this.dataDisk = model.dataDisk;
                this.eniPrivateIpAddressQuantity = model.eniPrivateIpAddressQuantity;
                this.erdmaStatus = model.erdmaStatus;
                this.expiredTime = model.expiredTime;
                this.fotaVersion = model.fotaVersion;
                this.imageId = model.imageId;
                this.imageName = model.imageName;
                this.instanceInfoList = model.instanceInfoList;
                this.maxPrice = model.maxPrice;
                this.networkInterfaceIp = model.networkInterfaceIp;
                this.officeSiteId = model.officeSiteId;
                this.officeSiteName = model.officeSiteName;
                this.officeSiteType = model.officeSiteType;
                this.osType = model.osType;
                this.policyGroupIdList = model.policyGroupIdList;
                this.privateIpSets = model.privateIpSets;
                this.resourceSessionStatus = model.resourceSessionStatus;
                this.securityGroupIds = model.securityGroupIds;
                this.serverInstanceTypeInfo = model.serverInstanceTypeInfo;
                this.serverModelInfo = model.serverModelInfo;
                this.sessions = model.sessions;
                this.status = model.status;
                this.subPayType = model.subPayType;
                this.supportASP = model.supportASP;
                this.systemDiskCategory = model.systemDiskCategory;
                this.systemDiskId = model.systemDiskId;
                this.systemDiskPerformanceLevel = model.systemDiskPerformanceLevel;
                this.systemDiskSize = model.systemDiskSize;
                this.timerGroupId = model.timerGroupId;
                this.users = model.users;
                this.virtualKubeletIp = model.virtualKubeletIp;
                this.virtualNodePoolId = model.virtualNodePoolId;
                this.vkUpgradeNeeded = model.vkUpgradeNeeded;
                this.vkVersion = model.vkVersion;
                this.wuyingServerId = model.wuyingServerId;
                this.wuyingServerName = model.wuyingServerName;
                this.zoneId = model.zoneId;
            } 

            /**
             * <p>The status of adding the instance to a virtual node pool.</p>
             * 
             * <strong>example:</strong>
             * <p>Added</p>
             */
            public Builder addVirtualNodePoolStatus(String addVirtualNodePoolStatus) {
                this.addVirtualNodePoolStatus = addVirtualNodePoolStatus;
                return this;
            }

            /**
             * <p>The tenant UID.</p>
             * 
             * <strong>example:</strong>
             * <p>1234567890123456</p>
             */
            public Builder aliUid(Long aliUid) {
                this.aliUid = aliUid;
                return this;
            }

            /**
             * <p>The bandwidth in Mbps.</p>
             * 
             * <strong>example:</strong>
             * <p>10</p>
             */
            public Builder bandwidth(Integer bandwidth) {
                this.bandwidth = bandwidth;
                return this;
            }

            /**
             * <p>The region ID.</p>
             * 
             * <strong>example:</strong>
             * <p>cn-hangzhou</p>
             */
            public Builder bizRegionId(String bizRegionId) {
                this.bizRegionId = bizRegionId;
                return this;
            }

            /**
             * <p>The billing method.</p>
             * 
             * <strong>example:</strong>
             * <p>PrePaid</p>
             */
            public Builder chargeType(String chargeType) {
                this.chargeType = chargeType;
                return this;
            }

            /**
             * <p>The creation time in ISO 8601 format.</p>
             * 
             * <strong>example:</strong>
             * <p>2025-08-02T16:52:11.000+00:00</p>
             */
            public Builder createTime(String createTime) {
                this.createTime = createTime;
                return this;
            }

            /**
             * <p>The list of data cloud disks.</p>
             */
            public Builder dataDisk(java.util.List<DataDisk> dataDisk) {
                this.dataDisk = dataDisk;
                return this;
            }

            /**
             * <p>The maximum number of private IP addresses per elastic network interface (ENI), including the primary IP address.</p>
             * 
             * <strong>example:</strong>
             * <p>10</p>
             */
            public Builder eniPrivateIpAddressQuantity(Integer eniPrivateIpAddressQuantity) {
                this.eniPrivateIpAddressQuantity = eniPrivateIpAddressQuantity;
                return this;
            }

            /**
             * <p>The eRDMA activation status. Valid values: disabled, enabling, enabled, and failed.</p>
             * 
             * <strong>example:</strong>
             * <p>enabled</p>
             */
            public Builder erdmaStatus(String erdmaStatus) {
                this.erdmaStatus = erdmaStatus;
                return this;
            }

            /**
             * <p>The expiration time in ISO 8601 format.</p>
             * 
             * <strong>example:</strong>
             * <p>2025-09-03T16:00:00.000+00:00</p>
             */
            public Builder expiredTime(String expiredTime) {
                this.expiredTime = expiredTime;
                return this;
            }

            /**
             * <p>The FOTA version.</p>
             * 
             * <strong>example:</strong>
             * <p>2.0.0</p>
             */
            public Builder fotaVersion(String fotaVersion) {
                this.fotaVersion = fotaVersion;
                return this;
            }

            /**
             * <p>The image ID.</p>
             * 
             * <strong>example:</strong>
             * <p>imgc-06****oagaev</p>
             */
            public Builder imageId(String imageId) {
                this.imageId = imageId;
                return this;
            }

            /**
             * <p>The image name.</p>
             * 
             * <strong>example:</strong>
             * <p>Alibaba Cloud Linux 3.2104 LTS 64-bit</p>
             */
            public Builder imageName(String imageName) {
                this.imageName = imageName;
                return this;
            }

            /**
             * <p>The list of workspace instances.</p>
             */
            public Builder instanceInfoList(java.util.List<InstanceInfoList> instanceInfoList) {
                this.instanceInfoList = instanceInfoList;
                return this;
            }

            /**
             * <p>The maximum price for a spot instance.</p>
             * 
             * <strong>example:</strong>
             * <p>0.5</p>
             */
            public Builder maxPrice(Float maxPrice) {
                this.maxPrice = maxPrice;
                return this;
            }

            /**
             * <p>The internal IP address.</p>
             * 
             * <strong>example:</strong>
             * <p>10.80.21.149</p>
             */
            public Builder networkInterfaceIp(String networkInterfaceIp) {
                this.networkInterfaceIp = networkInterfaceIp;
                return this;
            }

            /**
             * <p>The office network ID.</p>
             * 
             * <strong>example:</strong>
             * <p>cn-hangzhou+dir-1b****ayv2</p>
             */
            public Builder officeSiteId(String officeSiteId) {
                this.officeSiteId = officeSiteId;
                return this;
            }

            /**
             * <p>The office network name.</p>
             * 
             * <strong>example:</strong>
             * <p>exampleOfficeSite</p>
             */
            public Builder officeSiteName(String officeSiteName) {
                this.officeSiteName = officeSiteName;
                return this;
            }

            /**
             * <p>The office network type.</p>
             * 
             * <strong>example:</strong>
             * <p>SIMPLE</p>
             */
            public Builder officeSiteType(String officeSiteType) {
                this.officeSiteType = officeSiteType;
                return this;
            }

            /**
             * <p>The operating system type.</p>
             * 
             * <strong>example:</strong>
             * <p>Linux</p>
             */
            public Builder osType(String osType) {
                this.osType = osType;
                return this;
            }

            /**
             * <p>The list of policy group IDs.</p>
             */
            public Builder policyGroupIdList(java.util.List<String> policyGroupIdList) {
                this.policyGroupIdList = policyGroupIdList;
                return this;
            }

            /**
             * <p>The set of private IP addresses, including the primary and secondary IP addresses.</p>
             */
            public Builder privateIpSets(java.util.List<PrivateIpSets> privateIpSets) {
                this.privateIpSets = privateIpSets;
                return this;
            }

            /**
             * <p>The status of the resource session.</p>
             * 
             * <strong>example:</strong>
             * <p>Connected</p>
             */
            public Builder resourceSessionStatus(String resourceSessionStatus) {
                this.resourceSessionStatus = resourceSessionStatus;
                return this;
            }

            /**
             * <p>The list of security group IDs.</p>
             */
            public Builder securityGroupIds(java.util.List<String> securityGroupIds) {
                this.securityGroupIds = securityGroupIds;
                return this;
            }

            /**
             * <p>The instance specifications.</p>
             */
            public Builder serverInstanceTypeInfo(ServerInstanceTypeInfo serverInstanceTypeInfo) {
                this.serverInstanceTypeInfo = serverInstanceTypeInfo;
                return this;
            }

            /**
             * <p>The model workspace information. This parameter is returned when a real model ID is configured for the delivery group.</p>
             */
            public Builder serverModelInfo(ServerModelInfo serverModelInfo) {
                this.serverModelInfo = serverModelInfo;
                return this;
            }

            /**
             * <p>The list of sessions.</p>
             */
            public Builder sessions(java.util.List<Sessions> sessions) {
                this.sessions = sessions;
                return this;
            }

            /**
             * <p>The workstation status.</p>
             * 
             * <strong>example:</strong>
             * <p>RUNNING</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * <p>The sub-payment method.</p>
             * 
             * <strong>example:</strong>
             * <p>spot</p>
             */
            public Builder subPayType(String subPayType) {
                this.subPayType = subPayType;
                return this;
            }

            /**
             * <p>Whether ASP streaming connection is supported.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder supportASP(Boolean supportASP) {
                this.supportASP = supportASP;
                return this;
            }

            /**
             * <p>The system cloud disk category.</p>
             * 
             * <strong>example:</strong>
             * <p>cloud_auto</p>
             */
            public Builder systemDiskCategory(String systemDiskCategory) {
                this.systemDiskCategory = systemDiskCategory;
                return this;
            }

            /**
             * <p>The ID of the system cloud disk.</p>
             * 
             * <strong>example:</strong>
             * <p>d-bp1234567890abcde</p>
             */
            public Builder systemDiskId(String systemDiskId) {
                this.systemDiskId = systemDiskId;
                return this;
            }

            /**
             * <p>The system cloud disk performance level.</p>
             * 
             * <strong>example:</strong>
             * <p>PL0</p>
             */
            public Builder systemDiskPerformanceLevel(String systemDiskPerformanceLevel) {
                this.systemDiskPerformanceLevel = systemDiskPerformanceLevel;
                return this;
            }

            /**
             * <p>The system cloud disk size in GB.</p>
             * 
             * <strong>example:</strong>
             * <p>100</p>
             */
            public Builder systemDiskSize(Integer systemDiskSize) {
                this.systemDiskSize = systemDiskSize;
                return this;
            }

            /**
             * <p>The ID of the scheduled task group.</p>
             * 
             * <strong>example:</strong>
             * <p>tg-bp1234567890abcde</p>
             */
            public Builder timerGroupId(String timerGroupId) {
                this.timerGroupId = timerGroupId;
                return this;
            }

            /**
             * <p>The list of authorized users.</p>
             */
            public Builder users(java.util.List<String> users) {
                this.users = users;
                return this;
            }

            /**
             * <p>The IP address of the Virtual Kubelet node.</p>
             * 
             * <strong>example:</strong>
             * <p>10.0.0.100</p>
             */
            public Builder virtualKubeletIp(String virtualKubeletIp) {
                this.virtualKubeletIp = virtualKubeletIp;
                return this;
            }

            /**
             * <p>The virtual node pool ID.</p>
             * 
             * <strong>example:</strong>
             * <p>vnp-bp1234567890abcde</p>
             */
            public Builder virtualNodePoolId(String virtualNodePoolId) {
                this.virtualNodePoolId = virtualNodePoolId;
                return this;
            }

            /**
             * <p>Indicates whether a Virtual Kubelet upgrade is required.</p>
             */
            public Builder vkUpgradeNeeded(Boolean vkUpgradeNeeded) {
                this.vkUpgradeNeeded = vkUpgradeNeeded;
                return this;
            }

            /**
             * <p>The Virtual Kubelet version.</p>
             * 
             * <strong>example:</strong>
             * <p>1.0.0</p>
             */
            public Builder vkVersion(String vkVersion) {
                this.vkVersion = vkVersion;
                return this;
            }

            /**
             * <p>The workstation ID.</p>
             * 
             * <strong>example:</strong>
             * <p>ws-0byd****8wn2lwi</p>
             */
            public Builder wuyingServerId(String wuyingServerId) {
                this.wuyingServerId = wuyingServerId;
                return this;
            }

            /**
             * <p>The workstation name.</p>
             * 
             * <strong>example:</strong>
             * <p>exampleServerName</p>
             */
            public Builder wuyingServerName(String wuyingServerName) {
                this.wuyingServerName = wuyingServerName;
                return this;
            }

            /**
             * <p>The zone ID.</p>
             * 
             * <strong>example:</strong>
             * <p>cn-hangzhou-h</p>
             */
            public Builder zoneId(String zoneId) {
                this.zoneId = zoneId;
                return this;
            }

            public WuyingServerList build() {
                return new WuyingServerList(this);
            } 

        } 

    }
}
