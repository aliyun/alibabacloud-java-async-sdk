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
 * {@link ModifyAIDBClusterModelResponseBody} extends {@link TeaModel}
 *
 * <p>ModifyAIDBClusterModelResponseBody</p>
 */
public class ModifyAIDBClusterModelResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("DryRun")
    private Boolean dryRun;

    @com.aliyun.core.annotation.NameInMap("EnvironmentVariableRemovals")
    private java.util.List<String> environmentVariableRemovals;

    @com.aliyun.core.annotation.NameInMap("EnvironmentVariableUpserts")
    private java.util.Map<String, String> environmentVariableUpserts;

    @com.aliyun.core.annotation.NameInMap("HeadDiffs")
    private java.util.List<HeadDiffs> headDiffs;

    @com.aliyun.core.annotation.NameInMap("ModelType")
    private String modelType;

    @com.aliyun.core.annotation.NameInMap("PreserveHeadPod")
    private Boolean preserveHeadPod;

    @com.aliyun.core.annotation.NameInMap("PreviewSummary")
    private java.util.List<String> previewSummary;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("ServedModelNameChanged")
    private Boolean servedModelNameChanged;

    @com.aliyun.core.annotation.NameInMap("TargetModelName")
    private String targetModelName;

    @com.aliyun.core.annotation.NameInMap("TargetOssPath")
    private String targetOssPath;

    @com.aliyun.core.annotation.NameInMap("TaskId")
    private Integer taskId;

    @com.aliyun.core.annotation.NameInMap("TotalBatches")
    private Long totalBatches;

    @com.aliyun.core.annotation.NameInMap("TotalMsds")
    private Long totalMsds;

    @com.aliyun.core.annotation.NameInMap("UpdateStrategy")
    private String updateStrategy;

    @com.aliyun.core.annotation.NameInMap("Warnings")
    private java.util.List<String> warnings;

    @com.aliyun.core.annotation.NameInMap("WorkerDiffs")
    private java.util.List<WorkerDiffs> workerDiffs;

    private ModifyAIDBClusterModelResponseBody(Builder builder) {
        this.dryRun = builder.dryRun;
        this.environmentVariableRemovals = builder.environmentVariableRemovals;
        this.environmentVariableUpserts = builder.environmentVariableUpserts;
        this.headDiffs = builder.headDiffs;
        this.modelType = builder.modelType;
        this.preserveHeadPod = builder.preserveHeadPod;
        this.previewSummary = builder.previewSummary;
        this.requestId = builder.requestId;
        this.servedModelNameChanged = builder.servedModelNameChanged;
        this.targetModelName = builder.targetModelName;
        this.targetOssPath = builder.targetOssPath;
        this.taskId = builder.taskId;
        this.totalBatches = builder.totalBatches;
        this.totalMsds = builder.totalMsds;
        this.updateStrategy = builder.updateStrategy;
        this.warnings = builder.warnings;
        this.workerDiffs = builder.workerDiffs;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ModifyAIDBClusterModelResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return dryRun
     */
    public Boolean getDryRun() {
        return this.dryRun;
    }

    /**
     * @return environmentVariableRemovals
     */
    public java.util.List<String> getEnvironmentVariableRemovals() {
        return this.environmentVariableRemovals;
    }

    /**
     * @return environmentVariableUpserts
     */
    public java.util.Map<String, String> getEnvironmentVariableUpserts() {
        return this.environmentVariableUpserts;
    }

    /**
     * @return headDiffs
     */
    public java.util.List<HeadDiffs> getHeadDiffs() {
        return this.headDiffs;
    }

    /**
     * @return modelType
     */
    public String getModelType() {
        return this.modelType;
    }

    /**
     * @return preserveHeadPod
     */
    public Boolean getPreserveHeadPod() {
        return this.preserveHeadPod;
    }

    /**
     * @return previewSummary
     */
    public java.util.List<String> getPreviewSummary() {
        return this.previewSummary;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return servedModelNameChanged
     */
    public Boolean getServedModelNameChanged() {
        return this.servedModelNameChanged;
    }

    /**
     * @return targetModelName
     */
    public String getTargetModelName() {
        return this.targetModelName;
    }

    /**
     * @return targetOssPath
     */
    public String getTargetOssPath() {
        return this.targetOssPath;
    }

    /**
     * @return taskId
     */
    public Integer getTaskId() {
        return this.taskId;
    }

    /**
     * @return totalBatches
     */
    public Long getTotalBatches() {
        return this.totalBatches;
    }

    /**
     * @return totalMsds
     */
    public Long getTotalMsds() {
        return this.totalMsds;
    }

    /**
     * @return updateStrategy
     */
    public String getUpdateStrategy() {
        return this.updateStrategy;
    }

    /**
     * @return warnings
     */
    public java.util.List<String> getWarnings() {
        return this.warnings;
    }

    /**
     * @return workerDiffs
     */
    public java.util.List<WorkerDiffs> getWorkerDiffs() {
        return this.workerDiffs;
    }

    public static final class Builder {
        private Boolean dryRun; 
        private java.util.List<String> environmentVariableRemovals; 
        private java.util.Map<String, String> environmentVariableUpserts; 
        private java.util.List<HeadDiffs> headDiffs; 
        private String modelType; 
        private Boolean preserveHeadPod; 
        private java.util.List<String> previewSummary; 
        private String requestId; 
        private Boolean servedModelNameChanged; 
        private String targetModelName; 
        private String targetOssPath; 
        private Integer taskId; 
        private Long totalBatches; 
        private Long totalMsds; 
        private String updateStrategy; 
        private java.util.List<String> warnings; 
        private java.util.List<WorkerDiffs> workerDiffs; 

        private Builder() {
        } 

        private Builder(ModifyAIDBClusterModelResponseBody model) {
            this.dryRun = model.dryRun;
            this.environmentVariableRemovals = model.environmentVariableRemovals;
            this.environmentVariableUpserts = model.environmentVariableUpserts;
            this.headDiffs = model.headDiffs;
            this.modelType = model.modelType;
            this.preserveHeadPod = model.preserveHeadPod;
            this.previewSummary = model.previewSummary;
            this.requestId = model.requestId;
            this.servedModelNameChanged = model.servedModelNameChanged;
            this.targetModelName = model.targetModelName;
            this.targetOssPath = model.targetOssPath;
            this.taskId = model.taskId;
            this.totalBatches = model.totalBatches;
            this.totalMsds = model.totalMsds;
            this.updateStrategy = model.updateStrategy;
            this.warnings = model.warnings;
            this.workerDiffs = model.workerDiffs;
        } 

        /**
         * <p>Indicates whether the request is a dry run.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder dryRun(Boolean dryRun) {
            this.dryRun = dryRun;
            return this;
        }

        /**
         * <p>The list of container environment variable names removed in this change.</p>
         */
        public Builder environmentVariableRemovals(java.util.List<String> environmentVariableRemovals) {
            this.environmentVariableRemovals = environmentVariableRemovals;
            return this;
        }

        /**
         * <p>The container environment variables added or updated in this change. The key is the variable name.</p>
         */
        public Builder environmentVariableUpserts(java.util.Map<String, String> environmentVariableUpserts) {
            this.environmentVariableUpserts = environmentVariableUpserts;
            return this;
        }

        /**
         * <p>The list of fields changed in the head component in this update.</p>
         */
        public Builder headDiffs(java.util.List<HeadDiffs> headDiffs) {
            this.headDiffs = headDiffs;
            return this;
        }

        /**
         * <p>The model type of the instance.</p>
         * 
         * <strong>example:</strong>
         * <p>custom</p>
         */
        public Builder modelType(String modelType) {
            this.modelType = modelType;
            return this;
        }

        /**
         * <p>Indicates whether the existing head pod is preserved in this update.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder preserveHeadPod(Boolean preserveHeadPod) {
            this.preserveHeadPod = preserveHeadPod;
            return this;
        }

        /**
         * <p>The preview summary segments. This parameter is returned only when DryRun is set to true. The segments are displayed in the order they are returned.</p>
         */
        public Builder previewSummary(java.util.List<String> previewSummary) {
            this.previewSummary = previewSummary;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>3AA6E0E4-1234-5678-90AB-1234567890AB</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>Indicates whether the client-facing invocation name is modified in this change.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder servedModelNameChanged(Boolean servedModelNameChanged) {
            this.servedModelNameChanged = servedModelNameChanged;
            return this;
        }

        /**
         * <p>The resolved name of the target model.</p>
         * 
         * <strong>example:</strong>
         * <p>Qwen3-32B</p>
         */
        public Builder targetModelName(String targetModelName) {
            this.targetModelName = targetModelName;
            return this;
        }

        /**
         * <p>The resolved target OSS path.</p>
         * 
         * <strong>example:</strong>
         * <p>/my-model-bucket/models/qwen3</p>
         */
        public Builder targetOssPath(String targetOssPath) {
            this.targetOssPath = targetOssPath;
            return this;
        }

        /**
         * <p>The ID of the asynchronous task. This value is empty when DryRun is set to true.</p>
         * 
         * <strong>example:</strong>
         * <p>123456</p>
         */
        public Builder taskId(Integer taskId) {
            this.taskId = taskId;
            return this;
        }

        /**
         * <p>The number of change batches.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder totalBatches(Long totalBatches) {
            this.totalBatches = totalBatches;
            return this;
        }

        /**
         * <p>The number of affected model service instances.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        public Builder totalMsds(Long totalMsds) {
            this.totalMsds = totalMsds;
            return this;
        }

        /**
         * <p>The strategy used for this model update.</p>
         * 
         * <strong>example:</strong>
         * <p>gatewayOnly</p>
         */
        public Builder updateStrategy(String updateStrategy) {
            this.updateStrategy = updateStrategy;
            return this;
        }

        /**
         * <p>The change warnings returned by the upstream service. The caller must display these warnings.</p>
         */
        public Builder warnings(java.util.List<String> warnings) {
            this.warnings = warnings;
            return this;
        }

        /**
         * <p>The list of fields changed in the worker component in this update.</p>
         */
        public Builder workerDiffs(java.util.List<WorkerDiffs> workerDiffs) {
            this.workerDiffs = workerDiffs;
            return this;
        }

        public ModifyAIDBClusterModelResponseBody build() {
            return new ModifyAIDBClusterModelResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ModifyAIDBClusterModelResponseBody} extends {@link TeaModel}
     *
     * <p>ModifyAIDBClusterModelResponseBody</p>
     */
    public static class HeadDiffs extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Field")
        private String field;

        @com.aliyun.core.annotation.NameInMap("NewValue")
        private String newValue;

        @com.aliyun.core.annotation.NameInMap("OldValue")
        private String oldValue;

        private HeadDiffs(Builder builder) {
            this.field = builder.field;
            this.newValue = builder.newValue;
            this.oldValue = builder.oldValue;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static HeadDiffs create() {
            return builder().build();
        }

        /**
         * @return field
         */
        public String getField() {
            return this.field;
        }

        /**
         * @return newValue
         */
        public String getNewValue() {
            return this.newValue;
        }

        /**
         * @return oldValue
         */
        public String getOldValue() {
            return this.oldValue;
        }

        public static final class Builder {
            private String field; 
            private String newValue; 
            private String oldValue; 

            private Builder() {
            } 

            private Builder(HeadDiffs model) {
                this.field = model.field;
                this.newValue = model.newValue;
                this.oldValue = model.oldValue;
            } 

            /**
             * <p>The name of the changed field.</p>
             * 
             * <strong>example:</strong>
             * <p>ModelParams</p>
             */
            public Builder field(String field) {
                this.field = field;
                return this;
            }

            /**
             * <p>The field value after the change.</p>
             * 
             * <strong>example:</strong>
             * <p>32768</p>
             */
            public Builder newValue(String newValue) {
                this.newValue = newValue;
                return this;
            }

            /**
             * <p>The field value before the change.</p>
             * 
             * <strong>example:</strong>
             * <p>16384</p>
             */
            public Builder oldValue(String oldValue) {
                this.oldValue = oldValue;
                return this;
            }

            public HeadDiffs build() {
                return new HeadDiffs(this);
            } 

        } 

    }
    /**
     * 
     * {@link ModifyAIDBClusterModelResponseBody} extends {@link TeaModel}
     *
     * <p>ModifyAIDBClusterModelResponseBody</p>
     */
    public static class WorkerDiffs extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Field")
        private String field;

        @com.aliyun.core.annotation.NameInMap("NewValue")
        private String newValue;

        @com.aliyun.core.annotation.NameInMap("OldValue")
        private String oldValue;

        private WorkerDiffs(Builder builder) {
            this.field = builder.field;
            this.newValue = builder.newValue;
            this.oldValue = builder.oldValue;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static WorkerDiffs create() {
            return builder().build();
        }

        /**
         * @return field
         */
        public String getField() {
            return this.field;
        }

        /**
         * @return newValue
         */
        public String getNewValue() {
            return this.newValue;
        }

        /**
         * @return oldValue
         */
        public String getOldValue() {
            return this.oldValue;
        }

        public static final class Builder {
            private String field; 
            private String newValue; 
            private String oldValue; 

            private Builder() {
            } 

            private Builder(WorkerDiffs model) {
                this.field = model.field;
                this.newValue = model.newValue;
                this.oldValue = model.oldValue;
            } 

            /**
             * <p>The name of the changed field.</p>
             * 
             * <strong>example:</strong>
             * <p>ModelParams</p>
             */
            public Builder field(String field) {
                this.field = field;
                return this;
            }

            /**
             * <p>The field value after the change.</p>
             * 
             * <strong>example:</strong>
             * <p>32768</p>
             */
            public Builder newValue(String newValue) {
                this.newValue = newValue;
                return this;
            }

            /**
             * <p>The field value before the change.</p>
             * 
             * <strong>example:</strong>
             * <p>16384</p>
             */
            public Builder oldValue(String oldValue) {
                this.oldValue = oldValue;
                return this;
            }

            public WorkerDiffs build() {
                return new WorkerDiffs(this);
            } 

        } 

    }
}
