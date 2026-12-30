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
 * {@link BatchEditQueueSpec} extends {@link TeaModel}
 *
 * <p>BatchEditQueueSpec</p>
 */
public class BatchEditQueueSpec extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("description")
    @com.aliyun.core.annotation.Validation(maxLength = 256)
    private String description;

    @com.aliyun.core.annotation.NameInMap("environments")
    private java.util.List<String> environments;

    @com.aliyun.core.annotation.NameInMap("gpuSpec")
    private java.util.List<String> gpuSpec;

    @com.aliyun.core.annotation.NameInMap("resourceSpec")
    private ResourceSpec resourceSpec;

    @com.aliyun.core.annotation.NameInMap("workspaceQueueName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String workspaceQueueName;

    private BatchEditQueueSpec(Builder builder) {
        this.description = builder.description;
        this.environments = builder.environments;
        this.gpuSpec = builder.gpuSpec;
        this.resourceSpec = builder.resourceSpec;
        this.workspaceQueueName = builder.workspaceQueueName;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static BatchEditQueueSpec create() {
        return builder().build();
    }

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
     * @return environments
     */
    public java.util.List<String> getEnvironments() {
        return this.environments;
    }

    /**
     * @return gpuSpec
     */
    public java.util.List<String> getGpuSpec() {
        return this.gpuSpec;
    }

    /**
     * @return resourceSpec
     */
    public ResourceSpec getResourceSpec() {
        return this.resourceSpec;
    }

    /**
     * @return workspaceQueueName
     */
    public String getWorkspaceQueueName() {
        return this.workspaceQueueName;
    }

    public static final class Builder {
        private String description; 
        private java.util.List<String> environments; 
        private java.util.List<String> gpuSpec; 
        private ResourceSpec resourceSpec; 
        private String workspaceQueueName; 

        private Builder() {
        } 

        private Builder(BatchEditQueueSpec model) {
            this.description = model.description;
            this.environments = model.environments;
            this.gpuSpec = model.gpuSpec;
            this.resourceSpec = model.resourceSpec;
            this.workspaceQueueName = model.workspaceQueueName;
        } 

        /**
         * <p>队列描述。不传表示不修改。</p>
         * 
         * <strong>example:</strong>
         * <p>开发调试队列</p>
         */
        public Builder description(String description) {
            this.description = description;
            return this;
        }

        /**
         * <p>运行环境。不传表示不修改。</p>
         */
        public Builder environments(java.util.List<String> environments) {
            this.environments = environments;
            return this;
        }

        /**
         * <p>GPU 机型列表。不传表示不修改。</p>
         */
        public Builder gpuSpec(java.util.List<String> gpuSpec) {
            this.gpuSpec = gpuSpec;
            return this;
        }

        /**
         * <p>资源规格（绝对目标值）。不传表示只修改描述 / 环境 / gpuSpec，不重算配额。</p>
         */
        public Builder resourceSpec(ResourceSpec resourceSpec) {
            this.resourceSpec = resourceSpec;
            return this;
        }

        /**
         * <p>队列名称。</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>dev_queue</p>
         */
        public Builder workspaceQueueName(String workspaceQueueName) {
            this.workspaceQueueName = workspaceQueueName;
            return this;
        }

        public BatchEditQueueSpec build() {
            return new BatchEditQueueSpec(this);
        } 

    } 

}
