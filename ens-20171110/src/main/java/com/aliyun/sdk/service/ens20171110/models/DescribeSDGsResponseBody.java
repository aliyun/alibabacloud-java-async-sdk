// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.ens20171110.models;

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
 * {@link DescribeSDGsResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeSDGsResponseBody</p>
 */
public class DescribeSDGsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("SDGs")
    private java.util.List<SDGs> SDGs;

    private DescribeSDGsResponseBody(Builder builder) {
        this.requestId = builder.requestId;
        this.SDGs = builder.SDGs;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeSDGsResponseBody create() {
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
     * @return SDGs
     */
    public java.util.List<SDGs> getSDGs() {
        return this.SDGs;
    }

    public static final class Builder {
        private String requestId; 
        private java.util.List<SDGs> SDGs; 

        private Builder() {
        } 

        private Builder(DescribeSDGsResponseBody model) {
            this.requestId = model.requestId;
            this.SDGs = model.SDGs;
        } 

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>3703C4AC-9396-458C-8F25-1D701334D309</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The list of SDG information.</p>
         */
        public Builder SDGs(java.util.List<SDGs> SDGs) {
            this.SDGs = SDGs;
            return this;
        }

        public DescribeSDGsResponseBody build() {
            return new DescribeSDGsResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link DescribeSDGsResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeSDGsResponseBody</p>
     */
    public static class AvaliableRegionIds extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("CreationTime")
        private String creationTime;

        @com.aliyun.core.annotation.NameInMap("RegionId")
        private String regionId;

        @com.aliyun.core.annotation.NameInMap("SnapshotId")
        private String snapshotId;

        @com.aliyun.core.annotation.NameInMap("Status")
        private String status;

        private AvaliableRegionIds(Builder builder) {
            this.creationTime = builder.creationTime;
            this.regionId = builder.regionId;
            this.snapshotId = builder.snapshotId;
            this.status = builder.status;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static AvaliableRegionIds create() {
            return builder().build();
        }

        /**
         * @return creationTime
         */
        public String getCreationTime() {
            return this.creationTime;
        }

        /**
         * @return regionId
         */
        public String getRegionId() {
            return this.regionId;
        }

        /**
         * @return snapshotId
         */
        public String getSnapshotId() {
            return this.snapshotId;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        public static final class Builder {
            private String creationTime; 
            private String regionId; 
            private String snapshotId; 
            private String status; 

            private Builder() {
            } 

            private Builder(AvaliableRegionIds model) {
                this.creationTime = model.creationTime;
                this.regionId = model.regionId;
                this.snapshotId = model.snapshotId;
                this.status = model.status;
            } 

            /**
             * <p>The time when the SDG was created in the edge zone. The time is in the yyyy-MM-dd HH:mm:ss format.</p>
             * 
             * <strong>example:</strong>
             * <p>2023-02-27 15:13:26</p>
             */
            public Builder creationTime(String creationTime) {
                this.creationTime = creationTime;
                return this;
            }

            /**
             * <p>The edge zone ID.</p>
             * 
             * <strong>example:</strong>
             * <p>cn-hangzhou-26</p>
             */
            public Builder regionId(String regionId) {
                this.regionId = regionId;
                return this;
            }

            /**
             * <p>The snapshot ID.</p>
             * 
             * <strong>example:</strong>
             * <p>mock-clone_snapshot_id</p>
             */
            public Builder snapshotId(String snapshotId) {
                this.snapshotId = snapshotId;
                return this;
            }

            /**
             * <p>The status of the SDG in the edge zone. Valid values:</p>
             * <ul>
             * <li><strong>sdg_making</strong>: Being created.</li>
             * <li><strong>sdg_saving</strong>: Being saved.</li>
             * <li><strong>sdg_copying</strong>: Being synchronized across edge zones.</li>
             * <li><strong>failed</strong>: Creation failed.</li>
             * <li><strong>success</strong>: Creation succeeded.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>success</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            public AvaliableRegionIds build() {
                return new AvaliableRegionIds(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeSDGsResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeSDGsResponseBody</p>
     */
    public static class DeployedInstanceIds extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("CreationTime")
        private String creationTime;

        @com.aliyun.core.annotation.NameInMap("DeploymentType")
        private String deploymentType;

        @com.aliyun.core.annotation.NameInMap("InstanceId")
        private String instanceId;

        @com.aliyun.core.annotation.NameInMap("Status")
        private String status;

        private DeployedInstanceIds(Builder builder) {
            this.creationTime = builder.creationTime;
            this.deploymentType = builder.deploymentType;
            this.instanceId = builder.instanceId;
            this.status = builder.status;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static DeployedInstanceIds create() {
            return builder().build();
        }

        /**
         * @return creationTime
         */
        public String getCreationTime() {
            return this.creationTime;
        }

        /**
         * @return deploymentType
         */
        public String getDeploymentType() {
            return this.deploymentType;
        }

        /**
         * @return instanceId
         */
        public String getInstanceId() {
            return this.instanceId;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        public static final class Builder {
            private String creationTime; 
            private String deploymentType; 
            private String instanceId; 
            private String status; 

            private Builder() {
            } 

            private Builder(DeployedInstanceIds model) {
                this.creationTime = model.creationTime;
                this.deploymentType = model.deploymentType;
                this.instanceId = model.instanceId;
                this.status = model.status;
            } 

            /**
             * <p>The time when the SDG was deployed on the instance. The time is in the yyyy-MM-dd HH:mm:ss format.</p>
             * 
             * <strong>example:</strong>
             * <p>2023-02-27 16:48:43</p>
             */
            public Builder creationTime(String creationTime) {
                this.creationTime = creationTime;
                return this;
            }

            /**
             * <p>The SDG deployment type. Valid values:</p>
             * <ul>
             * <li>common: Common deployment.</li>
             * <li>overlay: Read/write splitting deployment.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>overlay</p>
             */
            public Builder deploymentType(String deploymentType) {
                this.deploymentType = deploymentType;
                return this;
            }

            /**
             * <p>The AIC instance ID.</p>
             * 
             * <strong>example:</strong>
             * <p>aic-5x20dyeos****</p>
             */
            public Builder instanceId(String instanceId) {
                this.instanceId = instanceId;
                return this;
            }

            /**
             * <p>The deployment status. Valid values:</p>
             * <ul>
             * <li><strong>sdg_deploying</strong>: Being deployed.</li>
             * <li><strong>failed</strong>: Deployment failed.</li>
             * <li><strong>success</strong>: Deployment succeeded.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>sdg_deploying</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            public DeployedInstanceIds build() {
                return new DeployedInstanceIds(this);
            } 

        } 

    }
    /**
     * 
     * {@link DescribeSDGsResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeSDGsResponseBody</p>
     */
    public static class SDGs extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AvaliableRegionIds")
        private java.util.List<AvaliableRegionIds> avaliableRegionIds;

        @com.aliyun.core.annotation.NameInMap("BillingCycle")
        private String billingCycle;

        @com.aliyun.core.annotation.NameInMap("BillingType")
        private String billingType;

        @com.aliyun.core.annotation.NameInMap("CreationDiskType")
        private String creationDiskType;

        @com.aliyun.core.annotation.NameInMap("CreationInstanceId")
        private String creationInstanceId;

        @com.aliyun.core.annotation.NameInMap("CreationRegionId")
        private String creationRegionId;

        @com.aliyun.core.annotation.NameInMap("CreationTime")
        private String creationTime;

        @com.aliyun.core.annotation.NameInMap("DeployedInstanceIds")
        private java.util.List<DeployedInstanceIds> deployedInstanceIds;

        @com.aliyun.core.annotation.NameInMap("Description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("ParentSDGId")
        private String parentSDGId;

        @com.aliyun.core.annotation.NameInMap("PerformanceLevel")
        private Long performanceLevel;

        @com.aliyun.core.annotation.NameInMap("SDGId")
        private String SDGId;

        @com.aliyun.core.annotation.NameInMap("Size")
        private Long size;

        @com.aliyun.core.annotation.NameInMap("Status")
        private String status;

        @com.aliyun.core.annotation.NameInMap("UpdateTime")
        private String updateTime;

        private SDGs(Builder builder) {
            this.avaliableRegionIds = builder.avaliableRegionIds;
            this.billingCycle = builder.billingCycle;
            this.billingType = builder.billingType;
            this.creationDiskType = builder.creationDiskType;
            this.creationInstanceId = builder.creationInstanceId;
            this.creationRegionId = builder.creationRegionId;
            this.creationTime = builder.creationTime;
            this.deployedInstanceIds = builder.deployedInstanceIds;
            this.description = builder.description;
            this.parentSDGId = builder.parentSDGId;
            this.performanceLevel = builder.performanceLevel;
            this.SDGId = builder.SDGId;
            this.size = builder.size;
            this.status = builder.status;
            this.updateTime = builder.updateTime;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static SDGs create() {
            return builder().build();
        }

        /**
         * @return avaliableRegionIds
         */
        public java.util.List<AvaliableRegionIds> getAvaliableRegionIds() {
            return this.avaliableRegionIds;
        }

        /**
         * @return billingCycle
         */
        public String getBillingCycle() {
            return this.billingCycle;
        }

        /**
         * @return billingType
         */
        public String getBillingType() {
            return this.billingType;
        }

        /**
         * @return creationDiskType
         */
        public String getCreationDiskType() {
            return this.creationDiskType;
        }

        /**
         * @return creationInstanceId
         */
        public String getCreationInstanceId() {
            return this.creationInstanceId;
        }

        /**
         * @return creationRegionId
         */
        public String getCreationRegionId() {
            return this.creationRegionId;
        }

        /**
         * @return creationTime
         */
        public String getCreationTime() {
            return this.creationTime;
        }

        /**
         * @return deployedInstanceIds
         */
        public java.util.List<DeployedInstanceIds> getDeployedInstanceIds() {
            return this.deployedInstanceIds;
        }

        /**
         * @return description
         */
        public String getDescription() {
            return this.description;
        }

        /**
         * @return parentSDGId
         */
        public String getParentSDGId() {
            return this.parentSDGId;
        }

        /**
         * @return performanceLevel
         */
        public Long getPerformanceLevel() {
            return this.performanceLevel;
        }

        /**
         * @return SDGId
         */
        public String getSDGId() {
            return this.SDGId;
        }

        /**
         * @return size
         */
        public Long getSize() {
            return this.size;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        /**
         * @return updateTime
         */
        public String getUpdateTime() {
            return this.updateTime;
        }

        public static final class Builder {
            private java.util.List<AvaliableRegionIds> avaliableRegionIds; 
            private String billingCycle; 
            private String billingType; 
            private String creationDiskType; 
            private String creationInstanceId; 
            private String creationRegionId; 
            private String creationTime; 
            private java.util.List<DeployedInstanceIds> deployedInstanceIds; 
            private String description; 
            private String parentSDGId; 
            private Long performanceLevel; 
            private String SDGId; 
            private Long size; 
            private String status; 
            private String updateTime; 

            private Builder() {
            } 

            private Builder(SDGs model) {
                this.avaliableRegionIds = model.avaliableRegionIds;
                this.billingCycle = model.billingCycle;
                this.billingType = model.billingType;
                this.creationDiskType = model.creationDiskType;
                this.creationInstanceId = model.creationInstanceId;
                this.creationRegionId = model.creationRegionId;
                this.creationTime = model.creationTime;
                this.deployedInstanceIds = model.deployedInstanceIds;
                this.description = model.description;
                this.parentSDGId = model.parentSDGId;
                this.performanceLevel = model.performanceLevel;
                this.SDGId = model.SDGId;
                this.size = model.size;
                this.status = model.status;
                this.updateTime = model.updateTime;
            } 

            /**
             * <p>The list of available edge zones.</p>
             */
            public Builder avaliableRegionIds(java.util.List<AvaliableRegionIds> avaliableRegionIds) {
                this.avaliableRegionIds = avaliableRegionIds;
                return this;
            }

            /**
             * <p>The billing cycle of the shared disk.</p>
             * 
             * <strong>example:</strong>
             * <p>Hour</p>
             */
            public Builder billingCycle(String billingCycle) {
                this.billingCycle = billingCycle;
                return this;
            }

            /**
             * <p>The billing type.</p>
             * 
             * <strong>example:</strong>
             * <p>Open</p>
             */
            public Builder billingType(String billingType) {
                this.billingType = billingType;
                return this;
            }

            /**
             * <p>The disk type of the source disk used to create the SDG.</p>
             * 
             * <strong>example:</strong>
             * <p>standard</p>
             */
            public Builder creationDiskType(String creationDiskType) {
                this.creationDiskType = creationDiskType;
                return this;
            }

            /**
             * <p>The instance ID used to create the SDG.</p>
             * 
             * <strong>example:</strong>
             * <p>aic-5x20dyeos****</p>
             */
            public Builder creationInstanceId(String creationInstanceId) {
                this.creationInstanceId = creationInstanceId;
                return this;
            }

            /**
             * <p>The ID of the edge zone where the SDG was created.</p>
             * 
             * <strong>example:</strong>
             * <p>cn-hangzhou-26</p>
             */
            public Builder creationRegionId(String creationRegionId) {
                this.creationRegionId = creationRegionId;
                return this;
            }

            /**
             * <p>The time when the SDG was first created. The time is in the yyyy-MM-dd HH:mm:ss format.</p>
             * 
             * <strong>example:</strong>
             * <p>2023-02-27 15:07:21</p>
             */
            public Builder creationTime(String creationTime) {
                this.creationTime = creationTime;
                return this;
            }

            /**
             * <p>The list of deployment status information.</p>
             */
            public Builder deployedInstanceIds(java.util.List<DeployedInstanceIds> deployedInstanceIds) {
                this.deployedInstanceIds = deployedInstanceIds;
                return this;
            }

            /**
             * <p>The description of the SDG.</p>
             * 
             * <strong>example:</strong>
             * <p>Test SDG</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>The ID of the source SDG for incremental creation, which is the <strong>FromSDGId</strong> passed when calling <a href="https://help.aliyun.com/document_detail/608128.html">CreateSDG</a>.</p>
             * 
             * <strong>example:</strong>
             * <p>sdg-xxxxx</p>
             */
            public Builder parentSDGId(String parentSDGId) {
                this.parentSDGId = parentSDGId;
                return this;
            }

            /**
             * <p>The sharing ratio of the SDG.</p>
             * 
             * <strong>example:</strong>
             * <p>100</p>
             */
            public Builder performanceLevel(Long performanceLevel) {
                this.performanceLevel = performanceLevel;
                return this;
            }

            /**
             * <p>The SDG ID.</p>
             * 
             * <strong>example:</strong>
             * <p>sdg-30e1fdba7196bc****</p>
             */
            public Builder SDGId(String SDGId) {
                this.SDGId = SDGId;
                return this;
            }

            /**
             * <p>The size of the SDG. Unit: GB.</p>
             * 
             * <strong>example:</strong>
             * <p>20</p>
             */
            public Builder size(Long size) {
                this.size = size;
                return this;
            }

            /**
             * <p>The creation status of the SDG. Valid values:</p>
             * <ul>
             * <li><strong>sdg_making</strong>: Being created.</li>
             * <li><strong>sdg_saving</strong>: Being saved.</li>
             * <li><strong>failed</strong>: Creation failed.</li>
             * <li><strong>success</strong>: Creation succeeded.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>success</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            /**
             * <p>The last update time of the SDG. The time is in the yyyy-MM-dd HH:mm:ss format.</p>
             * 
             * <strong>example:</strong>
             * <p>2023-02-27 16:04:39</p>
             */
            public Builder updateTime(String updateTime) {
                this.updateTime = updateTime;
                return this;
            }

            public SDGs build() {
                return new SDGs(this);
            } 

        } 

    }
}
