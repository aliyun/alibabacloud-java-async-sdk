// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.agentloop20260520.models;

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
 * {@link CreateOptimizeTaskRequest} extends {@link RequestModel}
 *
 * <p>CreateOptimizeTaskRequest</p>
 */
public class CreateOptimizeTaskRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("agentSpace")
    private String agentSpace;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("config")
    private java.util.Map<String, ?> config;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("optimizeTaskName")
    private String optimizeTaskName;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("status")
    private String status;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("type")
    private String type;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("clientToken")
    private String clientToken;

    private CreateOptimizeTaskRequest(Builder builder) {
        super(builder);
        this.agentSpace = builder.agentSpace;
        this.config = builder.config;
        this.optimizeTaskName = builder.optimizeTaskName;
        this.status = builder.status;
        this.type = builder.type;
        this.clientToken = builder.clientToken;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateOptimizeTaskRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return agentSpace
     */
    public String getAgentSpace() {
        return this.agentSpace;
    }

    /**
     * @return config
     */
    public java.util.Map<String, ?> getConfig() {
        return this.config;
    }

    /**
     * @return optimizeTaskName
     */
    public String getOptimizeTaskName() {
        return this.optimizeTaskName;
    }

    /**
     * @return status
     */
    public String getStatus() {
        return this.status;
    }

    /**
     * @return type
     */
    public String getType() {
        return this.type;
    }

    /**
     * @return clientToken
     */
    public String getClientToken() {
        return this.clientToken;
    }

    public static final class Builder extends Request.Builder<CreateOptimizeTaskRequest, Builder> {
        private String agentSpace; 
        private java.util.Map<String, ?> config; 
        private String optimizeTaskName; 
        private String status; 
        private String type; 
        private String clientToken; 

        private Builder() {
            super();
        } 

        private Builder(CreateOptimizeTaskRequest request) {
            super(request);
            this.agentSpace = request.agentSpace;
            this.config = request.config;
            this.optimizeTaskName = request.optimizeTaskName;
            this.status = request.status;
            this.type = request.type;
            this.clientToken = request.clientToken;
        } 

        /**
         * <p>The name of the AgentSpace.</p>
         * 
         * <strong>example:</strong>
         * <p>my-agent-space</p>
         */
        public Builder agentSpace(String agentSpace) {
            this.putPathParameter("agentSpace", agentSpace);
            this.agentSpace = agentSpace;
            return this;
        }

        /**
         * <p>The type-specific configurations. The example shows a draft configuration for RSIOptimize. Optional prompts for SkillOptimize use inline Markdown. The body is saved to inputs.prompt.content and must be non-empty UTF-8 text with a maximum size of 16 KiB.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;ioVersion&quot;:2}</p>
         */
        public Builder config(java.util.Map<String, ?> config) {
            this.putBodyParameter("config", config);
            this.config = config;
            return this;
        }

        /**
         * <p>The name of the optimization task. The name of a new service task is specified by the caller and must be unique within the same AgentSpace.</p>
         * 
         * <strong>example:</strong>
         * <p>efficiency-analysis</p>
         */
        public Builder optimizeTaskName(String optimizeTaskName) {
            this.putBodyParameter("optimizeTaskName", optimizeTaskName);
            this.optimizeTaskName = optimizeTaskName;
            return this;
        }

        /**
         * <p>The initial status of the task. Valid values for persistent status are Enabled, Disabled, and Draft. Default value: Enabled. DryRun performs creation validation as Enabled and skips persistence if the validation succeeds.</p>
         * 
         * <strong>example:</strong>
         * <p>Enabled</p>
         */
        public Builder status(String status) {
            this.putBodyParameter("status", status);
            this.status = status;
            return this;
        }

        /**
         * <p>The types of tasks that can be created depend on the task capabilities enabled on the server. Valid types include SkillOptimize, EfficiencyAnalysis, SOPGeneration, EvalMining, PolicyMining, AssetMining, ToolReport, EnvironmentReport, PatternReport, RSIOptimize, IssueGeneration, FixIssue, and PackageRolloutScan. Historical ExperienceMining tasks can still be queried. Memory stores are managed through ContextStore.</p>
         * 
         * <strong>example:</strong>
         * <p>EfficiencyAnalysis</p>
         */
        public Builder type(String type) {
            this.putBodyParameter("type", type);
            this.type = type;
            return this;
        }

        /**
         * <p>The idempotency token.</p>
         * 
         * <strong>example:</strong>
         * <p>a1b2c3d4-1234-5678-90ab-cdef12345678</p>
         */
        public Builder clientToken(String clientToken) {
            this.putQueryParameter("clientToken", clientToken);
            this.clientToken = clientToken;
            return this;
        }

        @Override
        public CreateOptimizeTaskRequest build() {
            return new CreateOptimizeTaskRequest(this);
        } 

    } 

}
