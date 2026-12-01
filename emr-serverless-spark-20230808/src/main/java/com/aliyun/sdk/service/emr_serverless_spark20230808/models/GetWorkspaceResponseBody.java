// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.emr_serverless_spark20230808.models;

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
 * {@link GetWorkspaceResponseBody} extends {@link TeaModel}
 *
 * <p>GetWorkspaceResponseBody</p>
 */
public class GetWorkspaceResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("workspace")
    private Workspace workspace;

    private GetWorkspaceResponseBody(Builder builder) {
        this.requestId = builder.requestId;
        this.workspace = builder.workspace;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetWorkspaceResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return workspace
     */
    public Workspace getWorkspace() {
        return this.workspace;
    }

    public static final class Builder {
        private String requestId; 
        private Workspace workspace; 

        private Builder() {
        } 

        private Builder(GetWorkspaceResponseBody model) {
            this.requestId = model.requestId;
            this.workspace = model.workspace;
        } 

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>DD6B1B2A-5837-5237-ABE4-FF0C8944****</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The workspace object.</p>
         */
        public Builder workspace(Workspace workspace) {
            this.workspace = workspace;
            return this;
        }

        public GetWorkspaceResponseBody build() {
            return new GetWorkspaceResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetWorkspaceResponseBody} extends {@link TeaModel}
     *
     * <p>GetWorkspaceResponseBody</p>
     */
    public static class Features extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("fineGrainedAuthz")
        private Boolean fineGrainedAuthz;

        @com.aliyun.core.annotation.NameInMap("systemComponentMetering")
        private Boolean systemComponentMetering;

        private Features(Builder builder) {
            this.fineGrainedAuthz = builder.fineGrainedAuthz;
            this.systemComponentMetering = builder.systemComponentMetering;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Features create() {
            return builder().build();
        }

        /**
         * @return fineGrainedAuthz
         */
        public Boolean getFineGrainedAuthz() {
            return this.fineGrainedAuthz;
        }

        /**
         * @return systemComponentMetering
         */
        public Boolean getSystemComponentMetering() {
            return this.systemComponentMetering;
        }

        public static final class Builder {
            private Boolean fineGrainedAuthz; 
            private Boolean systemComponentMetering; 

            private Builder() {
            } 

            private Builder(Features model) {
                this.fineGrainedAuthz = model.fineGrainedAuthz;
                this.systemComponentMetering = model.systemComponentMetering;
            } 

            /**
             * <p>Specifies whether fine-grained access control is enabled for the workspace.</p>
             */
            public Builder fineGrainedAuthz(Boolean fineGrainedAuthz) {
                this.fineGrainedAuthz = fineGrainedAuthz;
                return this;
            }

            /**
             * <p>Specifies whether system components are metered at a fixed 2 CUs.</p>
             */
            public Builder systemComponentMetering(Boolean systemComponentMetering) {
                this.systemComponentMetering = systemComponentMetering;
                return this;
            }

            public Features build() {
                return new Features(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetWorkspaceResponseBody} extends {@link TeaModel}
     *
     * <p>GetWorkspaceResponseBody</p>
     */
    public static class PrePaidQuota extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("allocatedResource")
        private String allocatedResource;

        @com.aliyun.core.annotation.NameInMap("autoRenewal")
        private Boolean autoRenewal;

        @com.aliyun.core.annotation.NameInMap("createTime")
        private Long createTime;

        @com.aliyun.core.annotation.NameInMap("expireTime")
        private Long expireTime;

        @com.aliyun.core.annotation.NameInMap("instanceId")
        private String instanceId;

        @com.aliyun.core.annotation.NameInMap("maxResource")
        private String maxResource;

        @com.aliyun.core.annotation.NameInMap("orderId")
        private String orderId;

        @com.aliyun.core.annotation.NameInMap("paymentStatus")
        private String paymentStatus;

        @com.aliyun.core.annotation.NameInMap("usedResource")
        private String usedResource;

        private PrePaidQuota(Builder builder) {
            this.allocatedResource = builder.allocatedResource;
            this.autoRenewal = builder.autoRenewal;
            this.createTime = builder.createTime;
            this.expireTime = builder.expireTime;
            this.instanceId = builder.instanceId;
            this.maxResource = builder.maxResource;
            this.orderId = builder.orderId;
            this.paymentStatus = builder.paymentStatus;
            this.usedResource = builder.usedResource;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static PrePaidQuota create() {
            return builder().build();
        }

        /**
         * @return allocatedResource
         */
        public String getAllocatedResource() {
            return this.allocatedResource;
        }

        /**
         * @return autoRenewal
         */
        public Boolean getAutoRenewal() {
            return this.autoRenewal;
        }

        /**
         * @return createTime
         */
        public Long getCreateTime() {
            return this.createTime;
        }

        /**
         * @return expireTime
         */
        public Long getExpireTime() {
            return this.expireTime;
        }

        /**
         * @return instanceId
         */
        public String getInstanceId() {
            return this.instanceId;
        }

        /**
         * @return maxResource
         */
        public String getMaxResource() {
            return this.maxResource;
        }

        /**
         * @return orderId
         */
        public String getOrderId() {
            return this.orderId;
        }

        /**
         * @return paymentStatus
         */
        public String getPaymentStatus() {
            return this.paymentStatus;
        }

        /**
         * @return usedResource
         */
        public String getUsedResource() {
            return this.usedResource;
        }

        public static final class Builder {
            private String allocatedResource; 
            private Boolean autoRenewal; 
            private Long createTime; 
            private Long expireTime; 
            private String instanceId; 
            private String maxResource; 
            private String orderId; 
            private String paymentStatus; 
            private String usedResource; 

            private Builder() {
            } 

            private Builder(PrePaidQuota model) {
                this.allocatedResource = model.allocatedResource;
                this.autoRenewal = model.autoRenewal;
                this.createTime = model.createTime;
                this.expireTime = model.expireTime;
                this.instanceId = model.instanceId;
                this.maxResource = model.maxResource;
                this.orderId = model.orderId;
                this.paymentStatus = model.paymentStatus;
                this.usedResource = model.usedResource;
            } 

            /**
             * <p>The amount of resources currently allocated.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;cu&quot;: 100}</p>
             */
            public Builder allocatedResource(String allocatedResource) {
                this.allocatedResource = allocatedResource;
                return this;
            }

            /**
             * <p>Specifies whether auto-renewal is enabled for the resource.</p>
             * <ul>
             * <li>true: Auto-renewal is enabled. The resource is automatically renewed upon expiration.</li>
             * <li>false: Auto-renewal is disabled. The resource is stopped upon expiration.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>False</p>
             */
            public Builder autoRenewal(Boolean autoRenewal) {
                this.autoRenewal = autoRenewal;
                return this;
            }

            /**
             * <p>The time when the workspace was created. The value is a UNIX timestamp in milliseconds.</p>
             * 
             * <strong>example:</strong>
             * <p>1791802817000</p>
             */
            public Builder createTime(Long createTime) {
                this.createTime = createTime;
                return this;
            }

            /**
             * <p>The expiration time of the GPU subscription quota. The value is a UNIX timestamp in milliseconds.</p>
             * 
             * <strong>example:</strong>
             * <p>1779768979586</p>
             */
            public Builder expireTime(Long expireTime) {
                this.expireTime = expireTime;
                return this;
            }

            /**
             * <p>The instance ID.</p>
             * 
             * <strong>example:</strong>
             * <p>ray-df0tghlhat1776wy-klbifz8l</p>
             */
            public Builder instanceId(String instanceId) {
                this.instanceId = instanceId;
                return this;
            }

            /**
             * <p>The maximum amount of resources that can be used.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;cu&quot;: 100}</p>
             */
            public Builder maxResource(String maxResource) {
                this.maxResource = maxResource;
                return this;
            }

            /**
             * <p>The order ID.</p>
             * 
             * <strong>example:</strong>
             * <p>298581757170384</p>
             */
            public Builder orderId(String orderId) {
                this.orderId = orderId;
                return this;
            }

            /**
             * <p>The order status.</p>
             * 
             * <strong>example:</strong>
             * <p>NORMAL</p>
             */
            public Builder paymentStatus(String paymentStatus) {
                this.paymentStatus = paymentStatus;
                return this;
            }

            /**
             * <p>The amount of resources currently used.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;cu&quot;: 50}</p>
             */
            public Builder usedResource(String usedResource) {
                this.usedResource = usedResource;
                return this;
            }

            public PrePaidQuota build() {
                return new PrePaidQuota(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetWorkspaceResponseBody} extends {@link TeaModel}
     *
     * <p>GetWorkspaceResponseBody</p>
     */
    public static class PrePaidQuotaGpu extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("autoRenewal")
        private Boolean autoRenewal;

        @com.aliyun.core.annotation.NameInMap("cpuCoreCount")
        private String cpuCoreCount;

        @com.aliyun.core.annotation.NameInMap("createTime")
        private Long createTime;

        @com.aliyun.core.annotation.NameInMap("expireTime")
        private Long expireTime;

        @com.aliyun.core.annotation.NameInMap("gpuAmount")
        private Integer gpuAmount;

        @com.aliyun.core.annotation.NameInMap("gpuMachineNum")
        private Integer gpuMachineNum;

        @com.aliyun.core.annotation.NameInMap("gpuMemorySize")
        private Long gpuMemorySize;

        @com.aliyun.core.annotation.NameInMap("gpuNum")
        private Integer gpuNum;

        @com.aliyun.core.annotation.NameInMap("gpuSpec")
        private String gpuSpec;

        @com.aliyun.core.annotation.NameInMap("instanceId")
        private String instanceId;

        @com.aliyun.core.annotation.NameInMap("instanceTypeFamily")
        private String instanceTypeFamily;

        @com.aliyun.core.annotation.NameInMap("instanceTypeId")
        private String instanceTypeId;

        @com.aliyun.core.annotation.NameInMap("memorySize")
        private String memorySize;

        @com.aliyun.core.annotation.NameInMap("orderId")
        private String orderId;

        @com.aliyun.core.annotation.NameInMap("paymentStatus")
        private String paymentStatus;

        private PrePaidQuotaGpu(Builder builder) {
            this.autoRenewal = builder.autoRenewal;
            this.cpuCoreCount = builder.cpuCoreCount;
            this.createTime = builder.createTime;
            this.expireTime = builder.expireTime;
            this.gpuAmount = builder.gpuAmount;
            this.gpuMachineNum = builder.gpuMachineNum;
            this.gpuMemorySize = builder.gpuMemorySize;
            this.gpuNum = builder.gpuNum;
            this.gpuSpec = builder.gpuSpec;
            this.instanceId = builder.instanceId;
            this.instanceTypeFamily = builder.instanceTypeFamily;
            this.instanceTypeId = builder.instanceTypeId;
            this.memorySize = builder.memorySize;
            this.orderId = builder.orderId;
            this.paymentStatus = builder.paymentStatus;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static PrePaidQuotaGpu create() {
            return builder().build();
        }

        /**
         * @return autoRenewal
         */
        public Boolean getAutoRenewal() {
            return this.autoRenewal;
        }

        /**
         * @return cpuCoreCount
         */
        public String getCpuCoreCount() {
            return this.cpuCoreCount;
        }

        /**
         * @return createTime
         */
        public Long getCreateTime() {
            return this.createTime;
        }

        /**
         * @return expireTime
         */
        public Long getExpireTime() {
            return this.expireTime;
        }

        /**
         * @return gpuAmount
         */
        public Integer getGpuAmount() {
            return this.gpuAmount;
        }

        /**
         * @return gpuMachineNum
         */
        public Integer getGpuMachineNum() {
            return this.gpuMachineNum;
        }

        /**
         * @return gpuMemorySize
         */
        public Long getGpuMemorySize() {
            return this.gpuMemorySize;
        }

        /**
         * @return gpuNum
         */
        public Integer getGpuNum() {
            return this.gpuNum;
        }

        /**
         * @return gpuSpec
         */
        public String getGpuSpec() {
            return this.gpuSpec;
        }

        /**
         * @return instanceId
         */
        public String getInstanceId() {
            return this.instanceId;
        }

        /**
         * @return instanceTypeFamily
         */
        public String getInstanceTypeFamily() {
            return this.instanceTypeFamily;
        }

        /**
         * @return instanceTypeId
         */
        public String getInstanceTypeId() {
            return this.instanceTypeId;
        }

        /**
         * @return memorySize
         */
        public String getMemorySize() {
            return this.memorySize;
        }

        /**
         * @return orderId
         */
        public String getOrderId() {
            return this.orderId;
        }

        /**
         * @return paymentStatus
         */
        public String getPaymentStatus() {
            return this.paymentStatus;
        }

        public static final class Builder {
            private Boolean autoRenewal; 
            private String cpuCoreCount; 
            private Long createTime; 
            private Long expireTime; 
            private Integer gpuAmount; 
            private Integer gpuMachineNum; 
            private Long gpuMemorySize; 
            private Integer gpuNum; 
            private String gpuSpec; 
            private String instanceId; 
            private String instanceTypeFamily; 
            private String instanceTypeId; 
            private String memorySize; 
            private String orderId; 
            private String paymentStatus; 

            private Builder() {
            } 

            private Builder(PrePaidQuotaGpu model) {
                this.autoRenewal = model.autoRenewal;
                this.cpuCoreCount = model.cpuCoreCount;
                this.createTime = model.createTime;
                this.expireTime = model.expireTime;
                this.gpuAmount = model.gpuAmount;
                this.gpuMachineNum = model.gpuMachineNum;
                this.gpuMemorySize = model.gpuMemorySize;
                this.gpuNum = model.gpuNum;
                this.gpuSpec = model.gpuSpec;
                this.instanceId = model.instanceId;
                this.instanceTypeFamily = model.instanceTypeFamily;
                this.instanceTypeId = model.instanceTypeId;
                this.memorySize = model.memorySize;
                this.orderId = model.orderId;
                this.paymentStatus = model.paymentStatus;
            } 

            /**
             * <p>Specifies whether auto-renewal is enabled.</p>
             * 
             * <strong>example:</strong>
             * <p>False</p>
             */
            public Builder autoRenewal(Boolean autoRenewal) {
                this.autoRenewal = autoRenewal;
                return this;
            }

            /**
             * <p>The number of CPU cores.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder cpuCoreCount(String cpuCoreCount) {
                this.cpuCoreCount = cpuCoreCount;
                return this;
            }

            /**
             * <p>The creation time.</p>
             * 
             * <strong>example:</strong>
             * <p>1782292672000</p>
             */
            public Builder createTime(Long createTime) {
                this.createTime = createTime;
                return this;
            }

            /**
             * <p>The expiration time.</p>
             * 
             * <strong>example:</strong>
             * <p>1782292772000</p>
             */
            public Builder expireTime(Long expireTime) {
                this.expireTime = expireTime;
                return this;
            }

            /**
             * <p>The number of GPUs.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder gpuAmount(Integer gpuAmount) {
                this.gpuAmount = gpuAmount;
                return this;
            }

            /**
             * <p>The number of GPU instances.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder gpuMachineNum(Integer gpuMachineNum) {
                this.gpuMachineNum = gpuMachineNum;
                return this;
            }

            /**
             * <p>The GPU memory size.</p>
             * 
             * <strong>example:</strong>
             * <p>4096</p>
             */
            public Builder gpuMemorySize(Long gpuMemorySize) {
                this.gpuMemorySize = gpuMemorySize;
                return this;
            }

            /**
             * <p>The number of GPU instances.</p>
             * 
             * <strong>example:</strong>
             * <p>8</p>
             */
            public Builder gpuNum(Integer gpuNum) {
                this.gpuNum = gpuNum;
                return this;
            }

            /**
             * <p>The GPU instance type.</p>
             * 
             * <strong>example:</strong>
             * <p>ecs.gn7i-c8g1.2xlarge</p>
             */
            public Builder gpuSpec(String gpuSpec) {
                this.gpuSpec = gpuSpec;
                return this;
            }

            /**
             * <p>The instance ID.</p>
             * 
             * <strong>example:</strong>
             * <p>w-xxxxxx-quota-gpu-xxxx</p>
             */
            public Builder instanceId(String instanceId) {
                this.instanceId = instanceId;
                return this;
            }

            /**
             * <p>The instance family.</p>
             * 
             * <strong>example:</strong>
             * <p>ecs.g5</p>
             */
            public Builder instanceTypeFamily(String instanceTypeFamily) {
                this.instanceTypeFamily = instanceTypeFamily;
                return this;
            }

            /**
             * <p>The instance type ID.</p>
             * 
             * <strong>example:</strong>
             * <p>ecs.g5.small</p>
             */
            public Builder instanceTypeId(String instanceTypeId) {
                this.instanceTypeId = instanceTypeId;
                return this;
            }

            /**
             * <p>The memory size.</p>
             * 
             * <strong>example:</strong>
             * <p>4096</p>
             */
            public Builder memorySize(String memorySize) {
                this.memorySize = memorySize;
                return this;
            }

            /**
             * <p>The order ID.</p>
             * 
             * <strong>example:</strong>
             * <p>2345634254</p>
             */
            public Builder orderId(String orderId) {
                this.orderId = orderId;
                return this;
            }

            /**
             * <p>The order status.</p>
             * 
             * <strong>example:</strong>
             * <p>NORMAL</p>
             */
            public Builder paymentStatus(String paymentStatus) {
                this.paymentStatus = paymentStatus;
                return this;
            }

            public PrePaidQuotaGpu build() {
                return new PrePaidQuotaGpu(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetWorkspaceResponseBody} extends {@link TeaModel}
     *
     * <p>GetWorkspaceResponseBody</p>
     */
    public static class StateChangeReason extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("code")
        private String code;

        @com.aliyun.core.annotation.NameInMap("message")
        private String message;

        private StateChangeReason(Builder builder) {
            this.code = builder.code;
            this.message = builder.message;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static StateChangeReason create() {
            return builder().build();
        }

        /**
         * @return code
         */
        public String getCode() {
            return this.code;
        }

        /**
         * @return message
         */
        public String getMessage() {
            return this.message;
        }

        public static final class Builder {
            private String code; 
            private String message; 

            private Builder() {
            } 

            private Builder(StateChangeReason model) {
                this.code = model.code;
                this.message = model.message;
            } 

            /**
             * <p>The error code.</p>
             * 
             * <strong>example:</strong>
             * <p>1000000</p>
             */
            public Builder code(String code) {
                this.code = code;
                return this;
            }

            /**
             * <p>The status information of the node pod.</p>
             * 
             * <strong>example:</strong>
             * <p>ok</p>
             */
            public Builder message(String message) {
                this.message = message;
                return this;
            }

            public StateChangeReason build() {
                return new StateChangeReason(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetWorkspaceResponseBody} extends {@link TeaModel}
     *
     * <p>GetWorkspaceResponseBody</p>
     */
    public static class Tags extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("tagKey")
        private String tagKey;

        @com.aliyun.core.annotation.NameInMap("tagValue")
        private String tagValue;

        private Tags(Builder builder) {
            this.tagKey = builder.tagKey;
            this.tagValue = builder.tagValue;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Tags create() {
            return builder().build();
        }

        /**
         * @return tagKey
         */
        public String getTagKey() {
            return this.tagKey;
        }

        /**
         * @return tagValue
         */
        public String getTagValue() {
            return this.tagValue;
        }

        public static final class Builder {
            private String tagKey; 
            private String tagValue; 

            private Builder() {
            } 

            private Builder(Tags model) {
                this.tagKey = model.tagKey;
                this.tagValue = model.tagValue;
            } 

            /**
             * <p>The tag key.</p>
             * 
             * <strong>example:</strong>
             * <p>[&quot;COST&quot;]</p>
             */
            public Builder tagKey(String tagKey) {
                this.tagKey = tagKey;
                return this;
            }

            /**
             * <p>The tag value.</p>
             * 
             * <strong>example:</strong>
             * <p>3d775731-9ec1-4fe2-a00d-061d51fce677</p>
             */
            public Builder tagValue(String tagValue) {
                this.tagValue = tagValue;
                return this;
            }

            public Tags build() {
                return new Tags(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetWorkspaceResponseBody} extends {@link TeaModel}
     *
     * <p>GetWorkspaceResponseBody</p>
     */
    public static class Workspace extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("autoRenew")
        private Boolean autoRenew;

        @com.aliyun.core.annotation.NameInMap("autoRenewPeriod")
        private Integer autoRenewPeriod;

        @com.aliyun.core.annotation.NameInMap("autoRenewPeriodUnit")
        private String autoRenewPeriodUnit;

        @com.aliyun.core.annotation.NameInMap("createTime")
        private Long createTime;

        @com.aliyun.core.annotation.NameInMap("dlfCatalogId")
        private String dlfCatalogId;

        @com.aliyun.core.annotation.NameInMap("dlfType")
        private String dlfType;

        @com.aliyun.core.annotation.NameInMap("duration")
        private Integer duration;

        @com.aliyun.core.annotation.NameInMap("endTime")
        private Long endTime;

        @com.aliyun.core.annotation.NameInMap("failReason")
        private String failReason;

        @com.aliyun.core.annotation.NameInMap("features")
        private Features features;

        @com.aliyun.core.annotation.NameInMap("gpuSpec")
        private java.util.List<String> gpuSpec;

        @com.aliyun.core.annotation.NameInMap("ipWhiteList")
        private java.util.List<String> ipWhiteList;

        @com.aliyun.core.annotation.NameInMap("paymentDurationUnit")
        private String paymentDurationUnit;

        @com.aliyun.core.annotation.NameInMap("paymentStatus")
        private String paymentStatus;

        @com.aliyun.core.annotation.NameInMap("paymentType")
        private String paymentType;

        @com.aliyun.core.annotation.NameInMap("prePaidQuota")
        private PrePaidQuota prePaidQuota;

        @com.aliyun.core.annotation.NameInMap("prePaidQuotaGpu")
        private java.util.List<PrePaidQuotaGpu> prePaidQuotaGpu;

        @com.aliyun.core.annotation.NameInMap("ramRoleName")
        private String ramRoleName;

        @com.aliyun.core.annotation.NameInMap("regionId")
        private String regionId;

        @com.aliyun.core.annotation.NameInMap("releaseType")
        private String releaseType;

        @com.aliyun.core.annotation.NameInMap("resourceGroupId")
        private String resourceGroupId;

        @com.aliyun.core.annotation.NameInMap("resourceOwnerId")
        private String resourceOwnerId;

        @com.aliyun.core.annotation.NameInMap("resourceSpec")
        private String resourceSpec;

        @com.aliyun.core.annotation.NameInMap("stateChangeReason")
        private StateChangeReason stateChangeReason;

        @com.aliyun.core.annotation.NameInMap("storage")
        private String storage;

        @com.aliyun.core.annotation.NameInMap("tags")
        private java.util.List<Tags> tags;

        @com.aliyun.core.annotation.NameInMap("workspaceId")
        private String workspaceId;

        @com.aliyun.core.annotation.NameInMap("workspaceName")
        private String workspaceName;

        @com.aliyun.core.annotation.NameInMap("workspaceStatus")
        private String workspaceStatus;

        private Workspace(Builder builder) {
            this.autoRenew = builder.autoRenew;
            this.autoRenewPeriod = builder.autoRenewPeriod;
            this.autoRenewPeriodUnit = builder.autoRenewPeriodUnit;
            this.createTime = builder.createTime;
            this.dlfCatalogId = builder.dlfCatalogId;
            this.dlfType = builder.dlfType;
            this.duration = builder.duration;
            this.endTime = builder.endTime;
            this.failReason = builder.failReason;
            this.features = builder.features;
            this.gpuSpec = builder.gpuSpec;
            this.ipWhiteList = builder.ipWhiteList;
            this.paymentDurationUnit = builder.paymentDurationUnit;
            this.paymentStatus = builder.paymentStatus;
            this.paymentType = builder.paymentType;
            this.prePaidQuota = builder.prePaidQuota;
            this.prePaidQuotaGpu = builder.prePaidQuotaGpu;
            this.ramRoleName = builder.ramRoleName;
            this.regionId = builder.regionId;
            this.releaseType = builder.releaseType;
            this.resourceGroupId = builder.resourceGroupId;
            this.resourceOwnerId = builder.resourceOwnerId;
            this.resourceSpec = builder.resourceSpec;
            this.stateChangeReason = builder.stateChangeReason;
            this.storage = builder.storage;
            this.tags = builder.tags;
            this.workspaceId = builder.workspaceId;
            this.workspaceName = builder.workspaceName;
            this.workspaceStatus = builder.workspaceStatus;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Workspace create() {
            return builder().build();
        }

        /**
         * @return autoRenew
         */
        public Boolean getAutoRenew() {
            return this.autoRenew;
        }

        /**
         * @return autoRenewPeriod
         */
        public Integer getAutoRenewPeriod() {
            return this.autoRenewPeriod;
        }

        /**
         * @return autoRenewPeriodUnit
         */
        public String getAutoRenewPeriodUnit() {
            return this.autoRenewPeriodUnit;
        }

        /**
         * @return createTime
         */
        public Long getCreateTime() {
            return this.createTime;
        }

        /**
         * @return dlfCatalogId
         */
        public String getDlfCatalogId() {
            return this.dlfCatalogId;
        }

        /**
         * @return dlfType
         */
        public String getDlfType() {
            return this.dlfType;
        }

        /**
         * @return duration
         */
        public Integer getDuration() {
            return this.duration;
        }

        /**
         * @return endTime
         */
        public Long getEndTime() {
            return this.endTime;
        }

        /**
         * @return failReason
         */
        public String getFailReason() {
            return this.failReason;
        }

        /**
         * @return features
         */
        public Features getFeatures() {
            return this.features;
        }

        /**
         * @return gpuSpec
         */
        public java.util.List<String> getGpuSpec() {
            return this.gpuSpec;
        }

        /**
         * @return ipWhiteList
         */
        public java.util.List<String> getIpWhiteList() {
            return this.ipWhiteList;
        }

        /**
         * @return paymentDurationUnit
         */
        public String getPaymentDurationUnit() {
            return this.paymentDurationUnit;
        }

        /**
         * @return paymentStatus
         */
        public String getPaymentStatus() {
            return this.paymentStatus;
        }

        /**
         * @return paymentType
         */
        public String getPaymentType() {
            return this.paymentType;
        }

        /**
         * @return prePaidQuota
         */
        public PrePaidQuota getPrePaidQuota() {
            return this.prePaidQuota;
        }

        /**
         * @return prePaidQuotaGpu
         */
        public java.util.List<PrePaidQuotaGpu> getPrePaidQuotaGpu() {
            return this.prePaidQuotaGpu;
        }

        /**
         * @return ramRoleName
         */
        public String getRamRoleName() {
            return this.ramRoleName;
        }

        /**
         * @return regionId
         */
        public String getRegionId() {
            return this.regionId;
        }

        /**
         * @return releaseType
         */
        public String getReleaseType() {
            return this.releaseType;
        }

        /**
         * @return resourceGroupId
         */
        public String getResourceGroupId() {
            return this.resourceGroupId;
        }

        /**
         * @return resourceOwnerId
         */
        public String getResourceOwnerId() {
            return this.resourceOwnerId;
        }

        /**
         * @return resourceSpec
         */
        public String getResourceSpec() {
            return this.resourceSpec;
        }

        /**
         * @return stateChangeReason
         */
        public StateChangeReason getStateChangeReason() {
            return this.stateChangeReason;
        }

        /**
         * @return storage
         */
        public String getStorage() {
            return this.storage;
        }

        /**
         * @return tags
         */
        public java.util.List<Tags> getTags() {
            return this.tags;
        }

        /**
         * @return workspaceId
         */
        public String getWorkspaceId() {
            return this.workspaceId;
        }

        /**
         * @return workspaceName
         */
        public String getWorkspaceName() {
            return this.workspaceName;
        }

        /**
         * @return workspaceStatus
         */
        public String getWorkspaceStatus() {
            return this.workspaceStatus;
        }

        public static final class Builder {
            private Boolean autoRenew; 
            private Integer autoRenewPeriod; 
            private String autoRenewPeriodUnit; 
            private Long createTime; 
            private String dlfCatalogId; 
            private String dlfType; 
            private Integer duration; 
            private Long endTime; 
            private String failReason; 
            private Features features; 
            private java.util.List<String> gpuSpec; 
            private java.util.List<String> ipWhiteList; 
            private String paymentDurationUnit; 
            private String paymentStatus; 
            private String paymentType; 
            private PrePaidQuota prePaidQuota; 
            private java.util.List<PrePaidQuotaGpu> prePaidQuotaGpu; 
            private String ramRoleName; 
            private String regionId; 
            private String releaseType; 
            private String resourceGroupId; 
            private String resourceOwnerId; 
            private String resourceSpec; 
            private StateChangeReason stateChangeReason; 
            private String storage; 
            private java.util.List<Tags> tags; 
            private String workspaceId; 
            private String workspaceName; 
            private String workspaceStatus; 

            private Builder() {
            } 

            private Builder(Workspace model) {
                this.autoRenew = model.autoRenew;
                this.autoRenewPeriod = model.autoRenewPeriod;
                this.autoRenewPeriodUnit = model.autoRenewPeriodUnit;
                this.createTime = model.createTime;
                this.dlfCatalogId = model.dlfCatalogId;
                this.dlfType = model.dlfType;
                this.duration = model.duration;
                this.endTime = model.endTime;
                this.failReason = model.failReason;
                this.features = model.features;
                this.gpuSpec = model.gpuSpec;
                this.ipWhiteList = model.ipWhiteList;
                this.paymentDurationUnit = model.paymentDurationUnit;
                this.paymentStatus = model.paymentStatus;
                this.paymentType = model.paymentType;
                this.prePaidQuota = model.prePaidQuota;
                this.prePaidQuotaGpu = model.prePaidQuotaGpu;
                this.ramRoleName = model.ramRoleName;
                this.regionId = model.regionId;
                this.releaseType = model.releaseType;
                this.resourceGroupId = model.resourceGroupId;
                this.resourceOwnerId = model.resourceOwnerId;
                this.resourceSpec = model.resourceSpec;
                this.stateChangeReason = model.stateChangeReason;
                this.storage = model.storage;
                this.tags = model.tags;
                this.workspaceId = model.workspaceId;
                this.workspaceName = model.workspaceName;
                this.workspaceStatus = model.workspaceStatus;
            } 

            /**
             * <p>Specifies whether to enable auto-renewal. This parameter is required for subscription resources.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder autoRenew(Boolean autoRenew) {
                this.autoRenew = autoRenew;
                return this;
            }

            /**
             * <p>The auto-renewal duration. This parameter is required for subscription resources.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder autoRenewPeriod(Integer autoRenewPeriod) {
                this.autoRenewPeriod = autoRenewPeriod;
                return this;
            }

            /**
             * <p>The auto-renewal epoch. This parameter is required for subscription resources.</p>
             * 
             * <strong>example:</strong>
             * <p>YEAR, MONTH, WEEK, DAY, HOUR, MINUTE</p>
             */
            public Builder autoRenewPeriodUnit(String autoRenewPeriodUnit) {
                this.autoRenewPeriodUnit = autoRenewPeriodUnit;
                return this;
            }

            /**
             * <p>The time when the workspace was created. The value is a UNIX timestamp in milliseconds.</p>
             * 
             * <strong>example:</strong>
             * <p>1776824869000</p>
             */
            public Builder createTime(Long createTime) {
                this.createTime = createTime;
                return this;
            }

            /**
             * <p>The DLF catalog information.</p>
             * 
             * <strong>example:</strong>
             * <p>default</p>
             */
            public Builder dlfCatalogId(String dlfCatalogId) {
                this.dlfCatalogId = dlfCatalogId;
                return this;
            }

            /**
             * <p>The type of the bound DLF.</p>
             * 
             * <strong>example:</strong>
             * <p>DLF-NEXT</p>
             */
            public Builder dlfType(String dlfType) {
                this.dlfType = dlfType;
                return this;
            }

            /**
             * <p>The subscription duration. This parameter is required for subscription resources.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder duration(Integer duration) {
                this.duration = duration;
                return this;
            }

            /**
             * <p>The time when the workspace was released.</p>
             * 
             * <strong>example:</strong>
             * <p>1786586477000</p>
             */
            public Builder endTime(Long endTime) {
                this.endTime = endTime;
                return this;
            }

            /**
             * <p>The reason for the failure.</p>
             * 
             * <strong>example:</strong>
             * <p>out of stock</p>
             */
            public Builder failReason(String failReason) {
                this.failReason = failReason;
                return this;
            }

            /**
             * <p>The workspace features.</p>
             */
            public Builder features(Features features) {
                this.features = features;
                return this;
            }

            /**
             * <p>The list of GPU instance types.</p>
             */
            public Builder gpuSpec(java.util.List<String> gpuSpec) {
                this.gpuSpec = gpuSpec;
                return this;
            }

            /**
             * <p>The IP whitelist of the workspace.</p>
             */
            public Builder ipWhiteList(java.util.List<String> ipWhiteList) {
                this.ipWhiteList = ipWhiteList;
                return this;
            }

            /**
             * <p>The unit of the subscription period. This parameter is required for subscription resources.</p>
             * 
             * <strong>example:</strong>
             * <p>YEAR, MONTH, WEEK, DAY, HOUR, MINUTE</p>
             */
            public Builder paymentDurationUnit(String paymentDurationUnit) {
                this.paymentDurationUnit = paymentDurationUnit;
                return this;
            }

            /**
             * <p>The payment status.</p>
             * 
             * <strong>example:</strong>
             * <p>PAID/UNPAID</p>
             */
            public Builder paymentStatus(String paymentStatus) {
                this.paymentStatus = paymentStatus;
                return this;
            }

            /**
             * <p>The billing method.</p>
             * 
             * <strong>example:</strong>
             * <p>PayAsYouGo or Subscription</p>
             */
            public Builder paymentType(String paymentType) {
                this.paymentType = paymentType;
                return this;
            }

            /**
             * <p>The information about the upfront resource quota.</p>
             */
            public Builder prePaidQuota(PrePaidQuota prePaidQuota) {
                this.prePaidQuota = prePaidQuota;
                return this;
            }

            /**
             * <p>The list of GPU subscriptions.</p>
             */
            public Builder prePaidQuotaGpu(java.util.List<PrePaidQuotaGpu> prePaidQuotaGpu) {
                this.prePaidQuotaGpu = prePaidQuotaGpu;
                return this;
            }

            /**
             * <p>The name of the RAM role used to execute Spark jobs.</p>
             * 
             * <strong>example:</strong>
             * <p>Aliyun</p>
             */
            public Builder ramRoleName(String ramRoleName) {
                this.ramRoleName = ramRoleName;
                return this;
            }

            /**
             * <p>The region ID.</p>
             * 
             * <strong>example:</strong>
             * <p>cn-beijing</p>
             */
            public Builder regionId(String regionId) {
                this.regionId = regionId;
                return this;
            }

            /**
             * <p>The reason why the workspace was released.</p>
             * 
             * <strong>example:</strong>
             * <p>stable</p>
             */
            public Builder releaseType(String releaseType) {
                this.releaseType = releaseType;
                return this;
            }

            /**
             * <p>The resource group ID.</p>
             * 
             * <strong>example:</strong>
             * <p>rg-aek4f7uj74wdthi</p>
             */
            public Builder resourceGroupId(String resourceGroupId) {
                this.resourceGroupId = resourceGroupId;
                return this;
            }

            /**
             * <p>The UID of the creator.</p>
             * 
             * <strong>example:</strong>
             * <p>13*************</p>
             */
            public Builder resourceOwnerId(String resourceOwnerId) {
                this.resourceOwnerId = resourceOwnerId;
                return this;
            }

            /**
             * <p>The resource specifications.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;cu&quot;: 100}</p>
             */
            public Builder resourceSpec(String resourceSpec) {
                this.resourceSpec = resourceSpec;
                return this;
            }

            /**
             * <p>The information about the workspace status change.</p>
             */
            public Builder stateChangeReason(StateChangeReason stateChangeReason) {
                this.stateChangeReason = stateChangeReason;
                return this;
            }

            /**
             * <p>The OSS path.</p>
             * 
             * <strong>example:</strong>
             * <p>spark-result</p>
             */
            public Builder storage(String storage) {
                this.storage = storage;
                return this;
            }

            /**
             * <p>The tag key.</p>
             */
            public Builder tags(java.util.List<Tags> tags) {
                this.tags = tags;
                return this;
            }

            /**
             * <p>The workspace ID.</p>
             * 
             * <strong>example:</strong>
             * <p>w-******</p>
             */
            public Builder workspaceId(String workspaceId) {
                this.workspaceId = workspaceId;
                return this;
            }

            /**
             * <p>The name of the workspace.</p>
             * 
             * <strong>example:</strong>
             * <p>SparkBatchJobWorkspace-1</p>
             */
            public Builder workspaceName(String workspaceName) {
                this.workspaceName = workspaceName;
                return this;
            }

            /**
             * <p>The status of the workspace.</p>
             * 
             * <strong>example:</strong>
             * <p>STARTING,RUNNING,TERMINATED</p>
             */
            public Builder workspaceStatus(String workspaceStatus) {
                this.workspaceStatus = workspaceStatus;
                return this;
            }

            public Workspace build() {
                return new Workspace(this);
            } 

        } 

    }
}
