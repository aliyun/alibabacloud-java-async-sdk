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
 * {@link CreateWorkspaceQueueRequest} extends {@link RequestModel}
 *
 * <p>CreateWorkspaceQueueRequest</p>
 */
public class CreateWorkspaceQueueRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("description")
    private String description;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("gpuSpec")
    private java.util.List<String> gpuSpec;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("instanceId")
    private String instanceId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("paymentType")
    private String paymentType;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("preheat")
    private Boolean preheat;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("queueCategory")
    private String queueCategory;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("resourceSpec")
    private ResourceSpec resourceSpec;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("workspaceId")
    private String workspaceId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("workspaceQueueName")
    private String workspaceQueueName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("regionId")
    private String regionId;

    private CreateWorkspaceQueueRequest(Builder builder) {
        super(builder);
        this.description = builder.description;
        this.gpuSpec = builder.gpuSpec;
        this.instanceId = builder.instanceId;
        this.paymentType = builder.paymentType;
        this.preheat = builder.preheat;
        this.queueCategory = builder.queueCategory;
        this.resourceSpec = builder.resourceSpec;
        this.workspaceId = builder.workspaceId;
        this.workspaceQueueName = builder.workspaceQueueName;
        this.regionId = builder.regionId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateWorkspaceQueueRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return description
     */
    public String getDescription() {
        return this.description;
    }

    /**
     * @return gpuSpec
     */
    public java.util.List<String> getGpuSpec() {
        return this.gpuSpec;
    }

    /**
     * @return instanceId
     */
    public String getInstanceId() {
        return this.instanceId;
    }

    /**
     * @return paymentType
     */
    public String getPaymentType() {
        return this.paymentType;
    }

    /**
     * @return preheat
     */
    public Boolean getPreheat() {
        return this.preheat;
    }

    /**
     * @return queueCategory
     */
    public String getQueueCategory() {
        return this.queueCategory;
    }

    /**
     * @return resourceSpec
     */
    public ResourceSpec getResourceSpec() {
        return this.resourceSpec;
    }

    /**
     * @return workspaceId
     */
    public String getWorkspaceId() {
        return this.workspaceId;
    }

    /**
     * @return workspaceQueueName
     */
    public String getWorkspaceQueueName() {
        return this.workspaceQueueName;
    }

    /**
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    public static final class Builder extends Request.Builder<CreateWorkspaceQueueRequest, Builder> {
        private String description; 
        private java.util.List<String> gpuSpec; 
        private String instanceId; 
        private String paymentType; 
        private Boolean preheat; 
        private String queueCategory; 
        private ResourceSpec resourceSpec; 
        private String workspaceId; 
        private String workspaceQueueName; 
        private String regionId; 

        private Builder() {
            super();
        } 

        private Builder(CreateWorkspaceQueueRequest request) {
            super(request);
            this.description = request.description;
            this.gpuSpec = request.gpuSpec;
            this.instanceId = request.instanceId;
            this.paymentType = request.paymentType;
            this.preheat = request.preheat;
            this.queueCategory = request.queueCategory;
            this.resourceSpec = request.resourceSpec;
            this.workspaceId = request.workspaceId;
            this.workspaceQueueName = request.workspaceQueueName;
            this.regionId = request.regionId;
        } 

        /**
         * <p>The description.</p>
         * 
         * <strong>example:</strong>
         * <p>Ray Cluster for dev.</p>
         */
        public Builder description(String description) {
            this.putBodyParameter("description", description);
            this.description = description;
            return this;
        }

        /**
         * <p>The list of GPU instance types.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;ecs.gn7i-c16g1.4xlarge&quot;]</p>
         */
        public Builder gpuSpec(java.util.List<String> gpuSpec) {
            this.putBodyParameter("gpuSpec", gpuSpec);
            this.gpuSpec = gpuSpec;
            return this;
        }

        /**
         * <p>The Ray cluster instance ID.</p>
         * 
         * <strong>example:</strong>
         * <p>ray-k7nm8ahl5te4tg91-ey7blpbg</p>
         */
        public Builder instanceId(String instanceId) {
            this.putBodyParameter("instanceId", instanceId);
            this.instanceId = instanceId;
            return this;
        }

        /**
         * <p>The billing method of the instance. Valid values:</p>
         * <ul>
         * <li>PayAsYouGo: pay-as-you-go</li>
         * <li>Pre: subscription</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>PayAsYouGo</p>
         */
        public Builder paymentType(String paymentType) {
            this.putBodyParameter("paymentType", paymentType);
            this.paymentType = paymentType;
            return this;
        }

        /**
         * <p>Specifies whether resource prefetch is enabled.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder preheat(Boolean preheat) {
            this.putBodyParameter("preheat", preheat);
            this.preheat = preheat;
            return this;
        }

        /**
         * <p>The type of the queue, such as CPU or GPU.</p>
         * 
         * <strong>example:</strong>
         * <p>CPU</p>
         */
        public Builder queueCategory(String queueCategory) {
            this.putBodyParameter("queueCategory", queueCategory);
            this.queueCategory = queueCategory;
            return this;
        }

        /**
         * <p>The resource specifications.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;cu&quot;:20,&quot;maxCu&quot;:50,&quot;exclusive&quot;:true,&quot;minCu&quot;:10}</p>
         */
        public Builder resourceSpec(ResourceSpec resourceSpec) {
            this.putBodyParameter("resourceSpec", resourceSpec);
            this.resourceSpec = resourceSpec;
            return this;
        }

        /**
         * <p>The workspace ID.</p>
         * 
         * <strong>example:</strong>
         * <p>w-975bcfda9625****</p>
         */
        public Builder workspaceId(String workspaceId) {
            this.putBodyParameter("workspaceId", workspaceId);
            this.workspaceId = workspaceId;
            return this;
        }

        /**
         * <p>The name of the workspace queue.</p>
         * 
         * <strong>example:</strong>
         * <p>dev_queue</p>
         */
        public Builder workspaceQueueName(String workspaceQueueName) {
            this.putBodyParameter("workspaceQueueName", workspaceQueueName);
            this.workspaceQueueName = workspaceQueueName;
            return this;
        }

        /**
         * <p>The region ID.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        public Builder regionId(String regionId) {
            this.putQueryParameter("regionId", regionId);
            this.regionId = regionId;
            return this;
        }

        @Override
        public CreateWorkspaceQueueRequest build() {
            return new CreateWorkspaceQueueRequest(this);
        } 

    } 

    /**
     * 
     * {@link CreateWorkspaceQueueRequest} extends {@link TeaModel}
     *
     * <p>CreateWorkspaceQueueRequest</p>
     */
    public static class ResourceSpec extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("cu")
        private Long cu;

        @com.aliyun.core.annotation.NameInMap("exclusive")
        private Boolean exclusive;

        @com.aliyun.core.annotation.NameInMap("gpu")
        private Integer gpu;

        @com.aliyun.core.annotation.NameInMap("gpuMachineNum")
        private Integer gpuMachineNum;

        @com.aliyun.core.annotation.NameInMap("maxCu")
        private Long maxCu;

        @com.aliyun.core.annotation.NameInMap("minCu")
        private Integer minCu;

        private ResourceSpec(Builder builder) {
            this.cu = builder.cu;
            this.exclusive = builder.exclusive;
            this.gpu = builder.gpu;
            this.gpuMachineNum = builder.gpuMachineNum;
            this.maxCu = builder.maxCu;
            this.minCu = builder.minCu;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ResourceSpec create() {
            return builder().build();
        }

        /**
         * @return cu
         */
        public Long getCu() {
            return this.cu;
        }

        /**
         * @return exclusive
         */
        public Boolean getExclusive() {
            return this.exclusive;
        }

        /**
         * @return gpu
         */
        public Integer getGpu() {
            return this.gpu;
        }

        /**
         * @return gpuMachineNum
         */
        public Integer getGpuMachineNum() {
            return this.gpuMachineNum;
        }

        /**
         * @return maxCu
         */
        public Long getMaxCu() {
            return this.maxCu;
        }

        /**
         * @return minCu
         */
        public Integer getMinCu() {
            return this.minCu;
        }

        public static final class Builder {
            private Long cu; 
            private Boolean exclusive; 
            private Integer gpu; 
            private Integer gpuMachineNum; 
            private Long maxCu; 
            private Integer minCu; 

            private Builder() {
            } 

            private Builder(ResourceSpec model) {
                this.cu = model.cu;
                this.exclusive = model.exclusive;
                this.gpu = model.gpu;
                this.gpuMachineNum = model.gpuMachineNum;
                this.maxCu = model.maxCu;
                this.minCu = model.minCu;
            } 

            /**
             * <p>The upper limit of workspace resources.</p>
             * 
             * <strong>example:</strong>
             * <p>1000</p>
             */
            public Builder cu(Long cu) {
                this.cu = cu;
                return this;
            }

            /**
             * <p>Specifies whether the CPU sub-queue is declared as exclusive. If set to true, the queue reserves minCu CUs (requires 1 ≤ minCu ≤ cu/maxCu; missing or out-of-bounds values are rejected by the backend with a 400 error), and the corresponding quota is deducted from the minimum quota of the workspace root quota. If set to false or not specified, the minimum quota of the queue is always 0, which is consistent with the historical semantics since version 1.23.0. Only CPU sub-queues participate in this semantics: parent_queue and GPU queues ignore this field, and the minCu value passed for non-exclusive queues is treated as 0. This value is stored in the database as user intent (workspace_queue.exclusive), and the actual reserved capacity is carried by minResource.cpu. The exclusivity flag delivered to the scheduling side is only allowed on the workspace root quota. It is derived by the backend based on whether there is a direct CPU sub-queue declared as exclusive, and is not delivered along with sub-queues.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder exclusive(Boolean exclusive) {
                this.exclusive = exclusive;
                return this;
            }

            /**
             * <p>The number of GPUs.</p>
             * 
             * <strong>example:</strong>
             * <p>100</p>
             */
            public Builder gpu(Integer gpu) {
                this.gpu = gpu;
                return this;
            }

            /**
             * <p>The number of GPU machines. This parameter is valid only for subscription instances.</p>
             * 
             * <strong>example:</strong>
             * <p>8</p>
             */
            public Builder gpuMachineNum(Integer gpuMachineNum) {
                this.gpuMachineNum = gpuMachineNum;
                return this;
            }

            /**
             * <p>The maximum number of CUs.</p>
             * 
             * <strong>example:</strong>
             * <p>4</p>
             */
            public Builder maxCu(Long maxCu) {
                this.maxCu = maxCu;
                return this;
            }

            /**
             * <p>The reserved capacity (minimum CUs) for an exclusive queue. The cu and maxCu parameters still represent the upper limit. This parameter is valid only when exclusive is set to true, and must meet the condition 1 ≤ minCu ≤ cu/maxCu. If exclusive is not set to true, this value is ignored and treated as 0. The minimum quota for non-exclusive queues is always 0.</p>
             * 
             * <strong>example:</strong>
             * <p>10</p>
             */
            public Builder minCu(Integer minCu) {
                this.minCu = minCu;
                return this;
            }

            public ResourceSpec build() {
                return new ResourceSpec(this);
            } 

        } 

    }
}
