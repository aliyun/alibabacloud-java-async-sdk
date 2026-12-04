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
 * {@link GetEvaluatorSkillRequest} extends {@link RequestModel}
 *
 * <p>GetEvaluatorSkillRequest</p>
 */
public class GetEvaluatorSkillRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("name")
    @com.aliyun.core.annotation.Validation(required = true)
    private String name;

    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("skillName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String skillName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("agentSpace")
    @com.aliyun.core.annotation.Validation(required = true)
    private String agentSpace;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("evaluatorVersion")
    private String evaluatorVersion;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("version")
    private String version;

    private GetEvaluatorSkillRequest(Builder builder) {
        super(builder);
        this.name = builder.name;
        this.skillName = builder.skillName;
        this.agentSpace = builder.agentSpace;
        this.evaluatorVersion = builder.evaluatorVersion;
        this.version = builder.version;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetEvaluatorSkillRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return name
     */
    public String getName() {
        return this.name;
    }

    /**
     * @return skillName
     */
    public String getSkillName() {
        return this.skillName;
    }

    /**
     * @return agentSpace
     */
    public String getAgentSpace() {
        return this.agentSpace;
    }

    /**
     * @return evaluatorVersion
     */
    public String getEvaluatorVersion() {
        return this.evaluatorVersion;
    }

    /**
     * @return version
     */
    public String getVersion() {
        return this.version;
    }

    public static final class Builder extends Request.Builder<GetEvaluatorSkillRequest, Builder> {
        private String name; 
        private String skillName; 
        private String agentSpace; 
        private String evaluatorVersion; 
        private String version; 

        private Builder() {
            super();
        } 

        private Builder(GetEvaluatorSkillRequest request) {
            super(request);
            this.name = request.name;
            this.skillName = request.skillName;
            this.agentSpace = request.agentSpace;
            this.evaluatorVersion = request.evaluatorVersion;
            this.version = request.version;
        } 

        /**
         * <p>The name of the evaluator.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>trace_task_completion</p>
         */
        public Builder name(String name) {
            this.putPathParameter("name", name);
            this.name = name;
            return this;
        }

        /**
         * <p>The name of the skill.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>trace_context_loader</p>
         */
        public Builder skillName(String skillName) {
            this.putPathParameter("skillName", skillName);
            this.skillName = skillName;
            return this;
        }

        /**
         * <p>The name of the AgentSpace.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>prod-agentspace</p>
         */
        public Builder agentSpace(String agentSpace) {
            this.putQueryParameter("agentSpace", agentSpace);
            this.agentSpace = agentSpace;
            return this;
        }

        /**
         * <p>The version number of the custom evaluator to which the skill to query belongs. If omitted, the latestVersion of the evaluator is used. The revision number of the skill itself is specified by version.</p>
         * 
         * <strong>example:</strong>
         * <p>v2</p>
         */
        public Builder evaluatorVersion(String evaluatorVersion) {
            this.putQueryParameter("evaluatorVersion", evaluatorVersion);
            this.evaluatorVersion = evaluatorVersion;
            return this;
        }

        /**
         * <p>The version of the skill.</p>
         * 
         * <strong>example:</strong>
         * <p>1782816000000</p>
         */
        public Builder version(String version) {
            this.putQueryParameter("version", version);
            this.version = version;
            return this;
        }

        @Override
        public GetEvaluatorSkillRequest build() {
            return new GetEvaluatorSkillRequest(this);
        } 

    } 

}
