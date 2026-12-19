// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.paistudio20220112.models;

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
 * {@link GetQuotaWorkloadDiagnosisResponseBody} extends {@link TeaModel}
 *
 * <p>GetQuotaWorkloadDiagnosisResponseBody</p>
 */
public class GetQuotaWorkloadDiagnosisResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Diagnosis")
    private Diagnosis diagnosis;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("SchedulingDiagnosis")
    private SchedulingDiagnosis schedulingDiagnosis;

    private GetQuotaWorkloadDiagnosisResponseBody(Builder builder) {
        this.diagnosis = builder.diagnosis;
        this.requestId = builder.requestId;
        this.schedulingDiagnosis = builder.schedulingDiagnosis;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetQuotaWorkloadDiagnosisResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return diagnosis
     */
    public Diagnosis getDiagnosis() {
        return this.diagnosis;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return schedulingDiagnosis
     */
    public SchedulingDiagnosis getSchedulingDiagnosis() {
        return this.schedulingDiagnosis;
    }

    public static final class Builder {
        private Diagnosis diagnosis; 
        private String requestId; 
        private SchedulingDiagnosis schedulingDiagnosis; 

        private Builder() {
        } 

        private Builder(GetQuotaWorkloadDiagnosisResponseBody model) {
            this.diagnosis = model.diagnosis;
            this.requestId = model.requestId;
            this.schedulingDiagnosis = model.schedulingDiagnosis;
        } 

        /**
         * <p>The diagnostic information.</p>
         */
        public Builder diagnosis(Diagnosis diagnosis) {
            this.diagnosis = diagnosis;
            return this;
        }

        /**
         * <p>Id of the request</p>
         * 
         * <strong>example:</strong>
         * <p>18D5A1C6-14B8-545E-8408-0A7DDB4C6B5E</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The scheduling diagnostic information.</p>
         */
        public Builder schedulingDiagnosis(SchedulingDiagnosis schedulingDiagnosis) {
            this.schedulingDiagnosis = schedulingDiagnosis;
            return this;
        }

        public GetQuotaWorkloadDiagnosisResponseBody build() {
            return new GetQuotaWorkloadDiagnosisResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetQuotaWorkloadDiagnosisResponseBody} extends {@link TeaModel}
     *
     * <p>GetQuotaWorkloadDiagnosisResponseBody</p>
     */
    public static class ResourceDiagnosis extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AncestorQuotaLimit")
        private ResourceDiagnosisDetail ancestorQuotaLimit;

        @com.aliyun.core.annotation.NameInMap("QueueStrategyLimit")
        private ResourceDiagnosisDetail queueStrategyLimit;

        @com.aliyun.core.annotation.NameInMap("SelfQuotaLimit")
        private ResourceDiagnosisDetail selfQuotaLimit;

        @com.aliyun.core.annotation.NameInMap("UserLimit")
        private ResourceDiagnosisDetail userLimit;

        private ResourceDiagnosis(Builder builder) {
            this.ancestorQuotaLimit = builder.ancestorQuotaLimit;
            this.queueStrategyLimit = builder.queueStrategyLimit;
            this.selfQuotaLimit = builder.selfQuotaLimit;
            this.userLimit = builder.userLimit;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ResourceDiagnosis create() {
            return builder().build();
        }

        /**
         * @return ancestorQuotaLimit
         */
        public ResourceDiagnosisDetail getAncestorQuotaLimit() {
            return this.ancestorQuotaLimit;
        }

        /**
         * @return queueStrategyLimit
         */
        public ResourceDiagnosisDetail getQueueStrategyLimit() {
            return this.queueStrategyLimit;
        }

        /**
         * @return selfQuotaLimit
         */
        public ResourceDiagnosisDetail getSelfQuotaLimit() {
            return this.selfQuotaLimit;
        }

        /**
         * @return userLimit
         */
        public ResourceDiagnosisDetail getUserLimit() {
            return this.userLimit;
        }

        public static final class Builder {
            private ResourceDiagnosisDetail ancestorQuotaLimit; 
            private ResourceDiagnosisDetail queueStrategyLimit; 
            private ResourceDiagnosisDetail selfQuotaLimit; 
            private ResourceDiagnosisDetail userLimit; 

            private Builder() {
            } 

            private Builder(ResourceDiagnosis model) {
                this.ancestorQuotaLimit = model.ancestorQuotaLimit;
                this.queueStrategyLimit = model.queueStrategyLimit;
                this.selfQuotaLimit = model.selfQuotaLimit;
                this.userLimit = model.userLimit;
            } 

            /**
             * AncestorQuotaLimit.
             */
            public Builder ancestorQuotaLimit(ResourceDiagnosisDetail ancestorQuotaLimit) {
                this.ancestorQuotaLimit = ancestorQuotaLimit;
                return this;
            }

            /**
             * QueueStrategyLimit.
             */
            public Builder queueStrategyLimit(ResourceDiagnosisDetail queueStrategyLimit) {
                this.queueStrategyLimit = queueStrategyLimit;
                return this;
            }

            /**
             * SelfQuotaLimit.
             */
            public Builder selfQuotaLimit(ResourceDiagnosisDetail selfQuotaLimit) {
                this.selfQuotaLimit = selfQuotaLimit;
                return this;
            }

            /**
             * UserLimit.
             */
            public Builder userLimit(ResourceDiagnosisDetail userLimit) {
                this.userLimit = userLimit;
                return this;
            }

            public ResourceDiagnosis build() {
                return new ResourceDiagnosis(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetQuotaWorkloadDiagnosisResponseBody} extends {@link TeaModel}
     *
     * <p>GetQuotaWorkloadDiagnosisResponseBody</p>
     */
    public static class DiagnosisSchedulingDiagnosis extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AvailableNodeNames")
        private java.util.List<String> availableNodeNames;

        @com.aliyun.core.annotation.NameInMap("SchedulableNum")
        private Integer schedulableNum;

        @com.aliyun.core.annotation.NameInMap("TaskNum")
        private Integer taskNum;

        @com.aliyun.core.annotation.NameInMap("TotalNodes")
        private java.util.List<NodeSnapshot> totalNodes;

        @com.aliyun.core.annotation.NameInMap("UnschedulableNodes")
        private java.util.List<UnschedulableNodeDetail> unschedulableNodes;

        private DiagnosisSchedulingDiagnosis(Builder builder) {
            this.availableNodeNames = builder.availableNodeNames;
            this.schedulableNum = builder.schedulableNum;
            this.taskNum = builder.taskNum;
            this.totalNodes = builder.totalNodes;
            this.unschedulableNodes = builder.unschedulableNodes;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static DiagnosisSchedulingDiagnosis create() {
            return builder().build();
        }

        /**
         * @return availableNodeNames
         */
        public java.util.List<String> getAvailableNodeNames() {
            return this.availableNodeNames;
        }

        /**
         * @return schedulableNum
         */
        public Integer getSchedulableNum() {
            return this.schedulableNum;
        }

        /**
         * @return taskNum
         */
        public Integer getTaskNum() {
            return this.taskNum;
        }

        /**
         * @return totalNodes
         */
        public java.util.List<NodeSnapshot> getTotalNodes() {
            return this.totalNodes;
        }

        /**
         * @return unschedulableNodes
         */
        public java.util.List<UnschedulableNodeDetail> getUnschedulableNodes() {
            return this.unschedulableNodes;
        }

        public static final class Builder {
            private java.util.List<String> availableNodeNames; 
            private Integer schedulableNum; 
            private Integer taskNum; 
            private java.util.List<NodeSnapshot> totalNodes; 
            private java.util.List<UnschedulableNodeDetail> unschedulableNodes; 

            private Builder() {
            } 

            private Builder(DiagnosisSchedulingDiagnosis model) {
                this.availableNodeNames = model.availableNodeNames;
                this.schedulableNum = model.schedulableNum;
                this.taskNum = model.taskNum;
                this.totalNodes = model.totalNodes;
                this.unschedulableNodes = model.unschedulableNodes;
            } 

            /**
             * AvailableNodeNames.
             */
            public Builder availableNodeNames(java.util.List<String> availableNodeNames) {
                this.availableNodeNames = availableNodeNames;
                return this;
            }

            /**
             * SchedulableNum.
             */
            public Builder schedulableNum(Integer schedulableNum) {
                this.schedulableNum = schedulableNum;
                return this;
            }

            /**
             * TaskNum.
             */
            public Builder taskNum(Integer taskNum) {
                this.taskNum = taskNum;
                return this;
            }

            /**
             * TotalNodes.
             */
            public Builder totalNodes(java.util.List<NodeSnapshot> totalNodes) {
                this.totalNodes = totalNodes;
                return this;
            }

            /**
             * UnschedulableNodes.
             */
            public Builder unschedulableNodes(java.util.List<UnschedulableNodeDetail> unschedulableNodes) {
                this.unschedulableNodes = unschedulableNodes;
                return this;
            }

            public DiagnosisSchedulingDiagnosis build() {
                return new DiagnosisSchedulingDiagnosis(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetQuotaWorkloadDiagnosisResponseBody} extends {@link TeaModel}
     *
     * <p>GetQuotaWorkloadDiagnosisResponseBody</p>
     */
    public static class Diagnosis extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ResourceDiagnosis")
        private ResourceDiagnosis resourceDiagnosis;

        @com.aliyun.core.annotation.NameInMap("SchedulingDiagnosis")
        private DiagnosisSchedulingDiagnosis schedulingDiagnosis;

        @com.aliyun.core.annotation.NameInMap("WorkloadId")
        private String workloadId;

        private Diagnosis(Builder builder) {
            this.resourceDiagnosis = builder.resourceDiagnosis;
            this.schedulingDiagnosis = builder.schedulingDiagnosis;
            this.workloadId = builder.workloadId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Diagnosis create() {
            return builder().build();
        }

        /**
         * @return resourceDiagnosis
         */
        public ResourceDiagnosis getResourceDiagnosis() {
            return this.resourceDiagnosis;
        }

        /**
         * @return schedulingDiagnosis
         */
        public DiagnosisSchedulingDiagnosis getSchedulingDiagnosis() {
            return this.schedulingDiagnosis;
        }

        /**
         * @return workloadId
         */
        public String getWorkloadId() {
            return this.workloadId;
        }

        public static final class Builder {
            private ResourceDiagnosis resourceDiagnosis; 
            private DiagnosisSchedulingDiagnosis schedulingDiagnosis; 
            private String workloadId; 

            private Builder() {
            } 

            private Builder(Diagnosis model) {
                this.resourceDiagnosis = model.resourceDiagnosis;
                this.schedulingDiagnosis = model.schedulingDiagnosis;
                this.workloadId = model.workloadId;
            } 

            /**
             * <p>The resource diagnostic information.</p>
             */
            public Builder resourceDiagnosis(ResourceDiagnosis resourceDiagnosis) {
                this.resourceDiagnosis = resourceDiagnosis;
                return this;
            }

            /**
             * <p>The scheduling diagnostic information.</p>
             */
            public Builder schedulingDiagnosis(DiagnosisSchedulingDiagnosis schedulingDiagnosis) {
                this.schedulingDiagnosis = schedulingDiagnosis;
                return this;
            }

            /**
             * <p>The workload ID.</p>
             * 
             * <strong>example:</strong>
             * <p>dlc123434555</p>
             */
            public Builder workloadId(String workloadId) {
                this.workloadId = workloadId;
                return this;
            }

            public Diagnosis build() {
                return new Diagnosis(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetQuotaWorkloadDiagnosisResponseBody} extends {@link TeaModel}
     *
     * <p>GetQuotaWorkloadDiagnosisResponseBody</p>
     */
    public static class SchedulingDiagnosis extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AvailableNodeNames")
        private java.util.List<String> availableNodeNames;

        @com.aliyun.core.annotation.NameInMap("SchedulableNum")
        private Integer schedulableNum;

        @com.aliyun.core.annotation.NameInMap("TaskNum")
        private Integer taskNum;

        @com.aliyun.core.annotation.NameInMap("TotalNodes")
        private java.util.List<NodeSnapshot> totalNodes;

        @com.aliyun.core.annotation.NameInMap("UnschedulableNodes")
        private java.util.List<UnschedulableNodeDetail> unschedulableNodes;

        private SchedulingDiagnosis(Builder builder) {
            this.availableNodeNames = builder.availableNodeNames;
            this.schedulableNum = builder.schedulableNum;
            this.taskNum = builder.taskNum;
            this.totalNodes = builder.totalNodes;
            this.unschedulableNodes = builder.unschedulableNodes;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static SchedulingDiagnosis create() {
            return builder().build();
        }

        /**
         * @return availableNodeNames
         */
        public java.util.List<String> getAvailableNodeNames() {
            return this.availableNodeNames;
        }

        /**
         * @return schedulableNum
         */
        public Integer getSchedulableNum() {
            return this.schedulableNum;
        }

        /**
         * @return taskNum
         */
        public Integer getTaskNum() {
            return this.taskNum;
        }

        /**
         * @return totalNodes
         */
        public java.util.List<NodeSnapshot> getTotalNodes() {
            return this.totalNodes;
        }

        /**
         * @return unschedulableNodes
         */
        public java.util.List<UnschedulableNodeDetail> getUnschedulableNodes() {
            return this.unschedulableNodes;
        }

        public static final class Builder {
            private java.util.List<String> availableNodeNames; 
            private Integer schedulableNum; 
            private Integer taskNum; 
            private java.util.List<NodeSnapshot> totalNodes; 
            private java.util.List<UnschedulableNodeDetail> unschedulableNodes; 

            private Builder() {
            } 

            private Builder(SchedulingDiagnosis model) {
                this.availableNodeNames = model.availableNodeNames;
                this.schedulableNum = model.schedulableNum;
                this.taskNum = model.taskNum;
                this.totalNodes = model.totalNodes;
                this.unschedulableNodes = model.unschedulableNodes;
            } 

            /**
             * <p>The names of available nodes.</p>
             */
            public Builder availableNodeNames(java.util.List<String> availableNodeNames) {
                this.availableNodeNames = availableNodeNames;
                return this;
            }

            /**
             * <p>The number of schedulable instances.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder schedulableNum(Integer schedulableNum) {
                this.schedulableNum = schedulableNum;
                return this;
            }

            /**
             * <p>The number of instances.</p>
             * 
             * <strong>example:</strong>
             * <p>2</p>
             */
            public Builder taskNum(Integer taskNum) {
                this.taskNum = taskNum;
                return this;
            }

            /**
             * <p>The information about all nodes.</p>
             */
            public Builder totalNodes(java.util.List<NodeSnapshot> totalNodes) {
                this.totalNodes = totalNodes;
                return this;
            }

            /**
             * <p>The information about unschedulable nodes.</p>
             */
            public Builder unschedulableNodes(java.util.List<UnschedulableNodeDetail> unschedulableNodes) {
                this.unschedulableNodes = unschedulableNodes;
                return this;
            }

            public SchedulingDiagnosis build() {
                return new SchedulingDiagnosis(this);
            } 

        } 

    }
}
