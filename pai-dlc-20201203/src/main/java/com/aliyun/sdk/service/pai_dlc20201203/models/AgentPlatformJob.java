// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.pai_dlc20201203.models;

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
 * {@link AgentPlatformJob} extends {@link TeaModel}
 *
 * <p>AgentPlatformJob</p>
 */
public class AgentPlatformJob extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("AgentJobId")
    private String agentJobId;

    @com.aliyun.core.annotation.NameInMap("Attempt")
    private Long attempt;

    @com.aliyun.core.annotation.NameInMap("CreatedAt")
    private String createdAt;

    @com.aliyun.core.annotation.NameInMap("DurationMs")
    private Long durationMs;

    @com.aliyun.core.annotation.NameInMap("FinishedAt")
    private String finishedAt;

    @com.aliyun.core.annotation.NameInMap("InstanceId")
    private String instanceId;

    @com.aliyun.core.annotation.NameInMap("JobId")
    private String jobId;

    @com.aliyun.core.annotation.NameInMap("SandboxId")
    private String sandboxId;

    @com.aliyun.core.annotation.NameInMap("SandboxInfo")
    private AgentSandboxInfo sandboxInfo;

    @com.aliyun.core.annotation.NameInMap("Status")
    private String status;

    @com.aliyun.core.annotation.NameInMap("Tags")
    private java.util.List<String> tags;

    @com.aliyun.core.annotation.NameInMap("Template")
    private String template;

    private AgentPlatformJob(Builder builder) {
        this.agentJobId = builder.agentJobId;
        this.attempt = builder.attempt;
        this.createdAt = builder.createdAt;
        this.durationMs = builder.durationMs;
        this.finishedAt = builder.finishedAt;
        this.instanceId = builder.instanceId;
        this.jobId = builder.jobId;
        this.sandboxId = builder.sandboxId;
        this.sandboxInfo = builder.sandboxInfo;
        this.status = builder.status;
        this.tags = builder.tags;
        this.template = builder.template;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static AgentPlatformJob create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return agentJobId
     */
    public String getAgentJobId() {
        return this.agentJobId;
    }

    /**
     * @return attempt
     */
    public Long getAttempt() {
        return this.attempt;
    }

    /**
     * @return createdAt
     */
    public String getCreatedAt() {
        return this.createdAt;
    }

    /**
     * @return durationMs
     */
    public Long getDurationMs() {
        return this.durationMs;
    }

    /**
     * @return finishedAt
     */
    public String getFinishedAt() {
        return this.finishedAt;
    }

    /**
     * @return instanceId
     */
    public String getInstanceId() {
        return this.instanceId;
    }

    /**
     * @return jobId
     */
    public String getJobId() {
        return this.jobId;
    }

    /**
     * @return sandboxId
     */
    public String getSandboxId() {
        return this.sandboxId;
    }

    /**
     * @return sandboxInfo
     */
    public AgentSandboxInfo getSandboxInfo() {
        return this.sandboxInfo;
    }

    /**
     * @return status
     */
    public String getStatus() {
        return this.status;
    }

    /**
     * @return tags
     */
    public java.util.List<String> getTags() {
        return this.tags;
    }

    /**
     * @return template
     */
    public String getTemplate() {
        return this.template;
    }

    public static final class Builder {
        private String agentJobId; 
        private Long attempt; 
        private String createdAt; 
        private Long durationMs; 
        private String finishedAt; 
        private String instanceId; 
        private String jobId; 
        private String sandboxId; 
        private AgentSandboxInfo sandboxInfo; 
        private String status; 
        private java.util.List<String> tags; 
        private String template; 

        private Builder() {
        } 

        private Builder(AgentPlatformJob model) {
            this.agentJobId = model.agentJobId;
            this.attempt = model.attempt;
            this.createdAt = model.createdAt;
            this.durationMs = model.durationMs;
            this.finishedAt = model.finishedAt;
            this.instanceId = model.instanceId;
            this.jobId = model.jobId;
            this.sandboxId = model.sandboxId;
            this.sandboxInfo = model.sandboxInfo;
            this.status = model.status;
            this.tags = model.tags;
            this.template = model.template;
        } 

        /**
         * AgentJobId.
         */
        public Builder agentJobId(String agentJobId) {
            this.agentJobId = agentJobId;
            return this;
        }

        /**
         * Attempt.
         */
        public Builder attempt(Long attempt) {
            this.attempt = attempt;
            return this;
        }

        /**
         * CreatedAt.
         */
        public Builder createdAt(String createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        /**
         * DurationMs.
         */
        public Builder durationMs(Long durationMs) {
            this.durationMs = durationMs;
            return this;
        }

        /**
         * FinishedAt.
         */
        public Builder finishedAt(String finishedAt) {
            this.finishedAt = finishedAt;
            return this;
        }

        /**
         * InstanceId.
         */
        public Builder instanceId(String instanceId) {
            this.instanceId = instanceId;
            return this;
        }

        /**
         * JobId.
         */
        public Builder jobId(String jobId) {
            this.jobId = jobId;
            return this;
        }

        /**
         * SandboxId.
         */
        public Builder sandboxId(String sandboxId) {
            this.sandboxId = sandboxId;
            return this;
        }

        /**
         * SandboxInfo.
         */
        public Builder sandboxInfo(AgentSandboxInfo sandboxInfo) {
            this.sandboxInfo = sandboxInfo;
            return this;
        }

        /**
         * Status.
         */
        public Builder status(String status) {
            this.status = status;
            return this;
        }

        /**
         * Tags.
         */
        public Builder tags(java.util.List<String> tags) {
            this.tags = tags;
            return this;
        }

        /**
         * Template.
         */
        public Builder template(String template) {
            this.template = template;
            return this;
        }

        public AgentPlatformJob build() {
            return new AgentPlatformJob(this);
        } 

    } 

}
