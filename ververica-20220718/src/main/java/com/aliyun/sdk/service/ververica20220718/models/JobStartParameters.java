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
 * {@link JobStartParameters} extends {@link TeaModel}
 *
 * <p>JobStartParameters</p>
 */
public class JobStartParameters extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("deploymentId")
    private String deploymentId;

    @com.aliyun.core.annotation.NameInMap("jobId")
    private String jobId;

    @com.aliyun.core.annotation.NameInMap("localVariables")
    private java.util.List<LocalVariable> localVariables;

    @com.aliyun.core.annotation.NameInMap("resourceQueueName")
    private String resourceQueueName;

    @com.aliyun.core.annotation.NameInMap("restoreStrategy")
    private DeploymentRestoreStrategy restoreStrategy;

    private JobStartParameters(Builder builder) {
        this.deploymentId = builder.deploymentId;
        this.jobId = builder.jobId;
        this.localVariables = builder.localVariables;
        this.resourceQueueName = builder.resourceQueueName;
        this.restoreStrategy = builder.restoreStrategy;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static JobStartParameters create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return deploymentId
     */
    public String getDeploymentId() {
        return this.deploymentId;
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
     * @return resourceQueueName
     */
    public String getResourceQueueName() {
        return this.resourceQueueName;
    }

    /**
     * @return restoreStrategy
     */
    public DeploymentRestoreStrategy getRestoreStrategy() {
        return this.restoreStrategy;
    }

    public static final class Builder {
        private String deploymentId; 
        private String jobId; 
        private java.util.List<LocalVariable> localVariables; 
        private String resourceQueueName; 
        private DeploymentRestoreStrategy restoreStrategy; 

        private Builder() {
        } 

        private Builder(JobStartParameters model) {
            this.deploymentId = model.deploymentId;
            this.jobId = model.jobId;
            this.localVariables = model.localVariables;
            this.resourceQueueName = model.resourceQueueName;
            this.restoreStrategy = model.restoreStrategy;
        } 

        /**
         * <p>The job ID.</p>
         * 
         * <strong>example:</strong>
         * <p>737d0921-c5ac-47fc-9ba9-07a1e0b4****</p>
         */
        public Builder deploymentId(String deploymentId) {
            this.deploymentId = deploymentId;
            return this;
        }

        /**
         * <p>The job instance ID.</p>
         * 
         * <strong>example:</strong>
         * <p>00000000-0000-0000-0000-000000005043</p>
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
         * <p>The resource queue for job execution.</p>
         * 
         * <strong>example:</strong>
         * <p>default-queue</p>
         */
        public Builder resourceQueueName(String resourceQueueName) {
            this.resourceQueueName = resourceQueueName;
            return this;
        }

        /**
         * <p>The job startup position settings.</p>
         */
        public Builder restoreStrategy(DeploymentRestoreStrategy restoreStrategy) {
            this.restoreStrategy = restoreStrategy;
            return this;
        }

        public JobStartParameters build() {
            return new JobStartParameters(this);
        } 

    } 

}
