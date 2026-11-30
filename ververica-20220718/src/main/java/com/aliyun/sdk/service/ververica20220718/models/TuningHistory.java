// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.ververica20220718.models;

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
 * {@link TuningHistory} extends {@link TeaModel}
 *
 * <p>TuningHistory</p>
 */
public class TuningHistory extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("actionType")
    private String actionType;

    @com.aliyun.core.annotation.NameInMap("annotations")
    private java.util.Map<String, String> annotations;

    @com.aliyun.core.annotation.NameInMap("deploymentName")
    private String deploymentName;

    @com.aliyun.core.annotation.NameInMap("isHotUpdate")
    private Boolean isHotUpdate;

    @com.aliyun.core.annotation.NameInMap("jobId")
    private String jobId;

    @com.aliyun.core.annotation.NameInMap("newResourceSetting")
    private NewResourceSetting newResourceSetting;

    @com.aliyun.core.annotation.NameInMap("oldResourceSetting")
    private OldResourceSetting oldResourceSetting;

    @com.aliyun.core.annotation.NameInMap("triggerTime")
    private Long triggerTime;

    @com.aliyun.core.annotation.NameInMap("tuningId")
    private String tuningId;

    @com.aliyun.core.annotation.NameInMap("tuningMessage")
    private String tuningMessage;

    @com.aliyun.core.annotation.NameInMap("tuningState")
    private String tuningState;

    private TuningHistory(Builder builder) {
        this.actionType = builder.actionType;
        this.annotations = builder.annotations;
        this.deploymentName = builder.deploymentName;
        this.isHotUpdate = builder.isHotUpdate;
        this.jobId = builder.jobId;
        this.newResourceSetting = builder.newResourceSetting;
        this.oldResourceSetting = builder.oldResourceSetting;
        this.triggerTime = builder.triggerTime;
        this.tuningId = builder.tuningId;
        this.tuningMessage = builder.tuningMessage;
        this.tuningState = builder.tuningState;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static TuningHistory create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return actionType
     */
    public String getActionType() {
        return this.actionType;
    }

    /**
     * @return annotations
     */
    public java.util.Map<String, String> getAnnotations() {
        return this.annotations;
    }

    /**
     * @return deploymentName
     */
    public String getDeploymentName() {
        return this.deploymentName;
    }

    /**
     * @return isHotUpdate
     */
    public Boolean getIsHotUpdate() {
        return this.isHotUpdate;
    }

    /**
     * @return jobId
     */
    public String getJobId() {
        return this.jobId;
    }

    /**
     * @return newResourceSetting
     */
    public NewResourceSetting getNewResourceSetting() {
        return this.newResourceSetting;
    }

    /**
     * @return oldResourceSetting
     */
    public OldResourceSetting getOldResourceSetting() {
        return this.oldResourceSetting;
    }

    /**
     * @return triggerTime
     */
    public Long getTriggerTime() {
        return this.triggerTime;
    }

    /**
     * @return tuningId
     */
    public String getTuningId() {
        return this.tuningId;
    }

    /**
     * @return tuningMessage
     */
    public String getTuningMessage() {
        return this.tuningMessage;
    }

    /**
     * @return tuningState
     */
    public String getTuningState() {
        return this.tuningState;
    }

    public static final class Builder {
        private String actionType; 
        private java.util.Map<String, String> annotations; 
        private String deploymentName; 
        private Boolean isHotUpdate; 
        private String jobId; 
        private NewResourceSetting newResourceSetting; 
        private OldResourceSetting oldResourceSetting; 
        private Long triggerTime; 
        private String tuningId; 
        private String tuningMessage; 
        private String tuningState; 

        private Builder() {
        } 

        private Builder(TuningHistory model) {
            this.actionType = model.actionType;
            this.annotations = model.annotations;
            this.deploymentName = model.deploymentName;
            this.isHotUpdate = model.isHotUpdate;
            this.jobId = model.jobId;
            this.newResourceSetting = model.newResourceSetting;
            this.oldResourceSetting = model.oldResourceSetting;
            this.triggerTime = model.triggerTime;
            this.tuningId = model.tuningId;
            this.tuningMessage = model.tuningMessage;
            this.tuningState = model.tuningState;
        } 

        /**
         * <p>The action type. Valid values:</p>
         * <ul>
         * <li>SCALE_UP_PARALLELISM: scales up parallelism.</li>
         * <li>SCALE_DOWN_PARALLELISM: scales down parallelism.</li>
         * <li>SCALE_UP_MEMORY: scales up memory.</li>
         * <li>RESTART: restarts the job.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>SCALE_UP_PARALLELISM</p>
         */
        public Builder actionType(String actionType) {
            this.actionType = actionType;
            return this;
        }

        /**
         * <p>The additional annotations.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;k&quot;:&quot;v&quot;}</p>
         */
        public Builder annotations(java.util.Map<String, String> annotations) {
            this.annotations = annotations;
            return this;
        }

        /**
         * <p>The full path name of the deployment.</p>
         * 
         * <strong>example:</strong>
         * <p>namespaces/ns-xxx/deployments/6aa0d4d1-xxxx-xxxx-xxxx-xxxxxxxxxxxx</p>
         */
        public Builder deploymentName(String deploymentName) {
            this.deploymentName = deploymentName;
            return this;
        }

        /**
         * <p>Indicates whether this is a hot update. A value of true indicates that the change takes effect without restarting the job. A value of false indicates that the job must be restarted.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder isHotUpdate(Boolean isHotUpdate) {
            this.isHotUpdate = isHotUpdate;
            return this;
        }

        /**
         * <p>The ID of the associated job.</p>
         * 
         * <strong>example:</strong>
         * <p>b462c053-xxxx-xxxx-xxxx-xxxxxxxxxxxx</p>
         */
        public Builder jobId(String jobId) {
            this.jobId = jobId;
            return this;
        }

        /**
         * <p>The resource configuration after tuning. This value may be null if the tuning failed.</p>
         */
        public Builder newResourceSetting(NewResourceSetting newResourceSetting) {
            this.newResourceSetting = newResourceSetting;
            return this;
        }

        /**
         * <p>The resource configuration before tuning.</p>
         */
        public Builder oldResourceSetting(OldResourceSetting oldResourceSetting) {
            this.oldResourceSetting = oldResourceSetting;
            return this;
        }

        /**
         * <p>The trigger timestamp in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1718270936000</p>
         */
        public Builder triggerTime(Long triggerTime) {
            this.triggerTime = triggerTime;
            return this;
        }

        /**
         * <p>The UUID of the tuning record.</p>
         * 
         * <strong>example:</strong>
         * <p>06d81ae2-xxxx-xxxx-xxxx-xxxxxxxxxxxx</p>
         */
        public Builder tuningId(String tuningId) {
            this.tuningId = tuningId;
            return this;
        }

        /**
         * <p>The tuning message. This is an internationalized, human-readable string that is not recommended for programmatic parsing.</p>
         * 
         * <strong>example:</strong>
         * <p>Scale up parallelism from 2 to 4</p>
         */
        public Builder tuningMessage(String tuningMessage) {
            this.tuningMessage = tuningMessage;
            return this;
        }

        /**
         * <p>The tuning state. Valid values:</p>
         * <ul>
         * <li>SUCCESS: The tuning succeeded.</li>
         * <li>FAILED: The tuning failed.</li>
         * <li>EXECUTING: The tuning is in progress.</li>
         * <li>TERMINATED: The tuning was terminated.</li>
         * <li>FAILED_WITH_ROLLBACK_SUCCESS: The tuning failed but the rollback succeeded.</li>
         * <li>FAILED_WITH_ROLLBACK_FAILED: The tuning failed and the rollback also failed.</li>
         * <li>FAILED_WITH_RESOURCE_LACK: The tuning failed due to insufficient resources.</li>
         * <li>FAILED_WITH_SAME_RESOURCE_SETTING: The tuning failed because the resource configuration did not change.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>SUCCESS</p>
         */
        public Builder tuningState(String tuningState) {
            this.tuningState = tuningState;
            return this;
        }

        public TuningHistory build() {
            return new TuningHistory(this);
        } 

    } 

    /**
     * 
     * {@link TuningHistory} extends {@link TeaModel}
     *
     * <p>TuningHistory</p>
     */
    public static class NewResourceSetting extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("cpu")
        private Double cpu;

        @com.aliyun.core.annotation.NameInMap("memory")
        private String memory;

        @com.aliyun.core.annotation.NameInMap("parallelism")
        private Integer parallelism;

        private NewResourceSetting(Builder builder) {
            this.cpu = builder.cpu;
            this.memory = builder.memory;
            this.parallelism = builder.parallelism;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static NewResourceSetting create() {
            return builder().build();
        }

        /**
         * @return cpu
         */
        public Double getCpu() {
            return this.cpu;
        }

        /**
         * @return memory
         */
        public String getMemory() {
            return this.memory;
        }

        /**
         * @return parallelism
         */
        public Integer getParallelism() {
            return this.parallelism;
        }

        public static final class Builder {
            private Double cpu; 
            private String memory; 
            private Integer parallelism; 

            private Builder() {
            } 

            private Builder(NewResourceSetting model) {
                this.cpu = model.cpu;
                this.memory = model.memory;
                this.parallelism = model.parallelism;
            } 

            /**
             * <p>The number of CPU cores per TaskManager.</p>
             * 
             * <strong>example:</strong>
             * <p>1.0</p>
             */
            public Builder cpu(Double cpu) {
                this.cpu = cpu;
                return this;
            }

            /**
             * <p>The memory per TaskManager, in a format such as 4 Gi.</p>
             * 
             * <strong>example:</strong>
             * <p>2 Gi</p>
             */
            public Builder memory(String memory) {
                this.memory = memory;
                return this;
            }

            /**
             * <p>The parallelism.</p>
             * 
             * <strong>example:</strong>
             * <p>4</p>
             */
            public Builder parallelism(Integer parallelism) {
                this.parallelism = parallelism;
                return this;
            }

            public NewResourceSetting build() {
                return new NewResourceSetting(this);
            } 

        } 

    }
    /**
     * 
     * {@link TuningHistory} extends {@link TeaModel}
     *
     * <p>TuningHistory</p>
     */
    public static class OldResourceSetting extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("cpu")
        private Double cpu;

        @com.aliyun.core.annotation.NameInMap("memory")
        private String memory;

        @com.aliyun.core.annotation.NameInMap("parallelism")
        private Integer parallelism;

        private OldResourceSetting(Builder builder) {
            this.cpu = builder.cpu;
            this.memory = builder.memory;
            this.parallelism = builder.parallelism;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static OldResourceSetting create() {
            return builder().build();
        }

        /**
         * @return cpu
         */
        public Double getCpu() {
            return this.cpu;
        }

        /**
         * @return memory
         */
        public String getMemory() {
            return this.memory;
        }

        /**
         * @return parallelism
         */
        public Integer getParallelism() {
            return this.parallelism;
        }

        public static final class Builder {
            private Double cpu; 
            private String memory; 
            private Integer parallelism; 

            private Builder() {
            } 

            private Builder(OldResourceSetting model) {
                this.cpu = model.cpu;
                this.memory = model.memory;
                this.parallelism = model.parallelism;
            } 

            /**
             * <p>The number of CPU cores per TaskManager.</p>
             * 
             * <strong>example:</strong>
             * <p>1.0</p>
             */
            public Builder cpu(Double cpu) {
                this.cpu = cpu;
                return this;
            }

            /**
             * <p>The memory per TaskManager, in a format such as 4 Gi.</p>
             * 
             * <strong>example:</strong>
             * <p>2 Gi</p>
             */
            public Builder memory(String memory) {
                this.memory = memory;
                return this;
            }

            /**
             * <p>The parallelism.</p>
             * 
             * <strong>example:</strong>
             * <p>2</p>
             */
            public Builder parallelism(Integer parallelism) {
                this.parallelism = parallelism;
                return this;
            }

            public OldResourceSetting build() {
                return new OldResourceSetting(this);
            } 

        } 

    }
}
