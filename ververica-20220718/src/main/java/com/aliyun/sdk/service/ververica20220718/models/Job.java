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
 * {@link Job} extends {@link TeaModel}
 *
 * <p>Job</p>
 */
public class Job extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("artifact")
    private Artifact artifact;

    @com.aliyun.core.annotation.NameInMap("batchResourceSetting")
    private BatchResourceSetting batchResourceSetting;

    @com.aliyun.core.annotation.NameInMap("createdAt")
    private String createdAt;

    @com.aliyun.core.annotation.NameInMap("creator")
    private String creator;

    @com.aliyun.core.annotation.NameInMap("creatorName")
    private String creatorName;

    @com.aliyun.core.annotation.NameInMap("deploymentId")
    private String deploymentId;

    @com.aliyun.core.annotation.NameInMap("deploymentName")
    private String deploymentName;

    @com.aliyun.core.annotation.NameInMap("endTime")
    private Long endTime;

    @com.aliyun.core.annotation.NameInMap("engineVersion")
    private String engineVersion;

    @com.aliyun.core.annotation.NameInMap("executionMode")
    private String executionMode;

    @com.aliyun.core.annotation.NameInMap("flinkConf")
    private java.util.Map<String, ?> flinkConf;

    @com.aliyun.core.annotation.NameInMap("jobId")
    private String jobId;

    @com.aliyun.core.annotation.NameInMap("localVariables")
    private java.util.List<LocalVariable> localVariables;

    @com.aliyun.core.annotation.NameInMap("logging")
    private Logging logging;

    @com.aliyun.core.annotation.NameInMap("metric")
    private JobMetric metric;

    @com.aliyun.core.annotation.NameInMap("modifiedAt")
    private String modifiedAt;

    @com.aliyun.core.annotation.NameInMap("modifier")
    private String modifier;

    @com.aliyun.core.annotation.NameInMap("modifierName")
    private String modifierName;

    @com.aliyun.core.annotation.NameInMap("namespace")
    private String namespace;

    @com.aliyun.core.annotation.NameInMap("restoreStrategy")
    private DeploymentRestoreStrategy restoreStrategy;

    @com.aliyun.core.annotation.NameInMap("sessionClusterName")
    private String sessionClusterName;

    @com.aliyun.core.annotation.NameInMap("startTime")
    private Long startTime;

    @com.aliyun.core.annotation.NameInMap("status")
    private JobStatus status;

    @com.aliyun.core.annotation.NameInMap("streamingResourceSetting")
    private StreamingResourceSetting streamingResourceSetting;

    @com.aliyun.core.annotation.NameInMap("userFlinkConf")
    private java.util.Map<String, ?> userFlinkConf;

    @com.aliyun.core.annotation.NameInMap("workspace")
    private String workspace;

    private Job(Builder builder) {
        this.artifact = builder.artifact;
        this.batchResourceSetting = builder.batchResourceSetting;
        this.createdAt = builder.createdAt;
        this.creator = builder.creator;
        this.creatorName = builder.creatorName;
        this.deploymentId = builder.deploymentId;
        this.deploymentName = builder.deploymentName;
        this.endTime = builder.endTime;
        this.engineVersion = builder.engineVersion;
        this.executionMode = builder.executionMode;
        this.flinkConf = builder.flinkConf;
        this.jobId = builder.jobId;
        this.localVariables = builder.localVariables;
        this.logging = builder.logging;
        this.metric = builder.metric;
        this.modifiedAt = builder.modifiedAt;
        this.modifier = builder.modifier;
        this.modifierName = builder.modifierName;
        this.namespace = builder.namespace;
        this.restoreStrategy = builder.restoreStrategy;
        this.sessionClusterName = builder.sessionClusterName;
        this.startTime = builder.startTime;
        this.status = builder.status;
        this.streamingResourceSetting = builder.streamingResourceSetting;
        this.userFlinkConf = builder.userFlinkConf;
        this.workspace = builder.workspace;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static Job create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return artifact
     */
    public Artifact getArtifact() {
        return this.artifact;
    }

    /**
     * @return batchResourceSetting
     */
    public BatchResourceSetting getBatchResourceSetting() {
        return this.batchResourceSetting;
    }

    /**
     * @return createdAt
     */
    public String getCreatedAt() {
        return this.createdAt;
    }

    /**
     * @return creator
     */
    public String getCreator() {
        return this.creator;
    }

    /**
     * @return creatorName
     */
    public String getCreatorName() {
        return this.creatorName;
    }

    /**
     * @return deploymentId
     */
    public String getDeploymentId() {
        return this.deploymentId;
    }

    /**
     * @return deploymentName
     */
    public String getDeploymentName() {
        return this.deploymentName;
    }

    /**
     * @return endTime
     */
    public Long getEndTime() {
        return this.endTime;
    }

    /**
     * @return engineVersion
     */
    public String getEngineVersion() {
        return this.engineVersion;
    }

    /**
     * @return executionMode
     */
    public String getExecutionMode() {
        return this.executionMode;
    }

    /**
     * @return flinkConf
     */
    public java.util.Map<String, ?> getFlinkConf() {
        return this.flinkConf;
    }

    /**
     * @return jobId
     */
    public String getJobId() {
        return this.jobId;
    }

    /**
     * @return localVariables
     */
    public java.util.List<LocalVariable> getLocalVariables() {
        return this.localVariables;
    }

    /**
     * @return logging
     */
    public Logging getLogging() {
        return this.logging;
    }

    /**
     * @return metric
     */
    public JobMetric getMetric() {
        return this.metric;
    }

    /**
     * @return modifiedAt
     */
    public String getModifiedAt() {
        return this.modifiedAt;
    }

    /**
     * @return modifier
     */
    public String getModifier() {
        return this.modifier;
    }

    /**
     * @return modifierName
     */
    public String getModifierName() {
        return this.modifierName;
    }

    /**
     * @return namespace
     */
    public String getNamespace() {
        return this.namespace;
    }

    /**
     * @return restoreStrategy
     */
    public DeploymentRestoreStrategy getRestoreStrategy() {
        return this.restoreStrategy;
    }

    /**
     * @return sessionClusterName
     */
    public String getSessionClusterName() {
        return this.sessionClusterName;
    }

    /**
     * @return startTime
     */
    public Long getStartTime() {
        return this.startTime;
    }

    /**
     * @return status
     */
    public JobStatus getStatus() {
        return this.status;
    }

    /**
     * @return streamingResourceSetting
     */
    public StreamingResourceSetting getStreamingResourceSetting() {
        return this.streamingResourceSetting;
    }

    /**
     * @return userFlinkConf
     */
    public java.util.Map<String, ?> getUserFlinkConf() {
        return this.userFlinkConf;
    }

    /**
     * @return workspace
     */
    public String getWorkspace() {
        return this.workspace;
    }

    public static final class Builder {
        private Artifact artifact; 
        private BatchResourceSetting batchResourceSetting; 
        private String createdAt; 
        private String creator; 
        private String creatorName; 
        private String deploymentId; 
        private String deploymentName; 
        private Long endTime; 
        private String engineVersion; 
        private String executionMode; 
        private java.util.Map<String, ?> flinkConf; 
        private String jobId; 
        private java.util.List<LocalVariable> localVariables; 
        private Logging logging; 
        private JobMetric metric; 
        private String modifiedAt; 
        private String modifier; 
        private String modifierName; 
        private String namespace; 
        private DeploymentRestoreStrategy restoreStrategy; 
        private String sessionClusterName; 
        private Long startTime; 
        private JobStatus status; 
        private StreamingResourceSetting streamingResourceSetting; 
        private java.util.Map<String, ?> userFlinkConf; 
        private String workspace; 

        private Builder() {
        } 

        private Builder(Job model) {
            this.artifact = model.artifact;
            this.batchResourceSetting = model.batchResourceSetting;
            this.createdAt = model.createdAt;
            this.creator = model.creator;
            this.creatorName = model.creatorName;
            this.deploymentId = model.deploymentId;
            this.deploymentName = model.deploymentName;
            this.endTime = model.endTime;
            this.engineVersion = model.engineVersion;
            this.executionMode = model.executionMode;
            this.flinkConf = model.flinkConf;
            this.jobId = model.jobId;
            this.localVariables = model.localVariables;
            this.logging = model.logging;
            this.metric = model.metric;
            this.modifiedAt = model.modifiedAt;
            this.modifier = model.modifier;
            this.modifierName = model.modifierName;
            this.namespace = model.namespace;
            this.restoreStrategy = model.restoreStrategy;
            this.sessionClusterName = model.sessionClusterName;
            this.startTime = model.startTime;
            this.status = model.status;
            this.streamingResourceSetting = model.streamingResourceSetting;
            this.userFlinkConf = model.userFlinkConf;
            this.workspace = model.workspace;
        } 

        /**
         * <p>The content template of the job instance.</p>
         */
        public Builder artifact(Artifact artifact) {
            this.artifact = artifact;
            return this;
        }

        /**
         * <p>The resource settings for batch mode.</p>
         */
        public Builder batchResourceSetting(BatchResourceSetting batchResourceSetting) {
            this.batchResourceSetting = batchResourceSetting;
            return this;
        }

        /**
         * <p>The creation time.</p>
         * 
         * <strong>example:</strong>
         * <p>1714058507</p>
         */
        public Builder createdAt(String createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        /**
         * <p>The creator.</p>
         * 
         * <strong>example:</strong>
         * <p>27846363877456****</p>
         */
        public Builder creator(String creator) {
            this.creator = creator;
            return this;
        }

        /**
         * <p>The name of the creator.</p>
         * 
         * <strong>example:</strong>
         * <p>****@streamcompute.onaliyun.com</p>
         */
        public Builder creatorName(String creatorName) {
            this.creatorName = creatorName;
            return this;
        }

        /**
         * <p>The ID of the deployed job.</p>
         * 
         * <strong>example:</strong>
         * <p>354dde66-a3ae-463e-967a-0b4107fd****</p>
         */
        public Builder deploymentId(String deploymentId) {
            this.deploymentId = deploymentId;
            return this;
        }

        /**
         * <p>The name of the deployed job.</p>
         * 
         * <strong>example:</strong>
         * <p>flinktest</p>
         */
        public Builder deploymentName(String deploymentName) {
            this.deploymentName = deploymentName;
            return this;
        }

        /**
         * <p>The end time of the job instance.</p>
         * 
         * <strong>example:</strong>
         * <p>1660277235</p>
         */
        public Builder endTime(Long endTime) {
            this.endTime = endTime;
            return this;
        }

        /**
         * <p>The DPI engine version of the job.</p>
         * 
         * <strong>example:</strong>
         * <p>vvr-4.0.14-flink-1.13</p>
         */
        public Builder engineVersion(String engineVersion) {
            this.engineVersion = engineVersion;
            return this;
        }

        /**
         * <p>The execution mode of the job instance. Valid values:</p>
         * <ul>
         * <li>STREAMING: streaming mode</li>
         * <li>BATCH: batch mode</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>BATCH</p>
         */
        public Builder executionMode(String executionMode) {
            this.executionMode = executionMode;
            return this;
        }

        /**
         * <p>The full parameter settings of the job instance.</p>
         * 
         * <strong>example:</strong>
         * <p>{execution.checkpointing.unaligned: false}</p>
         */
        public Builder flinkConf(java.util.Map<String, ?> flinkConf) {
            this.flinkConf = flinkConf;
            return this;
        }

        /**
         * <p>The ID of the job instance.</p>
         * 
         * <strong>example:</strong>
         * <p>354dde66-a3ae-463e-967a-0b4107fd****</p>
         */
        public Builder jobId(String jobId) {
            this.jobId = jobId;
            return this;
        }

        /**
         * <p>The job variables.</p>
         */
        public Builder localVariables(java.util.List<LocalVariable> localVariables) {
            this.localVariables = localVariables;
            return this;
        }

        /**
         * <p>The log configuration of the job instance.</p>
         */
        public Builder logging(Logging logging) {
            this.logging = logging;
            return this;
        }

        /**
         * <p>The resource information of the job instance.</p>
         */
        public Builder metric(JobMetric metric) {
            this.metric = metric;
            return this;
        }

        /**
         * <p>The modification time.</p>
         * 
         * <strong>example:</strong>
         * <p>1714058800</p>
         */
        public Builder modifiedAt(String modifiedAt) {
            this.modifiedAt = modifiedAt;
            return this;
        }

        /**
         * <p>The modifier.</p>
         * 
         * <strong>example:</strong>
         * <p>27846363877456****</p>
         */
        public Builder modifier(String modifier) {
            this.modifier = modifier;
            return this;
        }

        /**
         * <p>The name of the modifier.</p>
         * 
         * <strong>example:</strong>
         * <p>****@streamcompute.onaliyun.com</p>
         */
        public Builder modifierName(String modifierName) {
            this.modifierName = modifierName;
            return this;
        }

        /**
         * <p>The name of the namespace.</p>
         * 
         * <strong>example:</strong>
         * <p>namespacetest</p>
         */
        public Builder namespace(String namespace) {
            this.namespace = namespace;
            return this;
        }

        /**
         * <p>The startup strategy of the job instance.</p>
         */
        public Builder restoreStrategy(DeploymentRestoreStrategy restoreStrategy) {
            this.restoreStrategy = restoreStrategy;
            return this;
        }

        /**
         * <p>The name of the session cluster. If the job instance runs in a session cluster, the value is the name of the session cluster. Otherwise, the value is null.</p>
         * 
         * <strong>example:</strong>
         * <p>null</p>
         */
        public Builder sessionClusterName(String sessionClusterName) {
            this.sessionClusterName = sessionClusterName;
            return this;
        }

        /**
         * <p>The start time of the job instance.</p>
         * 
         * <strong>example:</strong>
         * <p>1660190835</p>
         */
        public Builder startTime(Long startTime) {
            this.startTime = startTime;
            return this;
        }

        /**
         * <p>The status of the job instance.</p>
         */
        public Builder status(JobStatus status) {
            this.status = status;
            return this;
        }

        /**
         * <p>The resource settings for streaming mode.</p>
         */
        public Builder streamingResourceSetting(StreamingResourceSetting streamingResourceSetting) {
            this.streamingResourceSetting = streamingResourceSetting;
            return this;
        }

        /**
         * <p>The parameter settings of the user job.</p>
         */
        public Builder userFlinkConf(java.util.Map<String, ?> userFlinkConf) {
            this.userFlinkConf = userFlinkConf;
            return this;
        }

        /**
         * <p>The workspace.</p>
         * 
         * <strong>example:</strong>
         * <p>edcef******b4f</p>
         */
        public Builder workspace(String workspace) {
            this.workspace = workspace;
            return this;
        }

        public Job build() {
            return new Job(this);
        } 

    } 

}
