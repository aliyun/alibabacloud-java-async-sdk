// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.winnexo20260512.models;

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
 * {@link UpdateSessionScanTaskRequest} extends {@link RequestModel}
 *
 * <p>UpdateSessionScanTaskRequest</p>
 */
public class UpdateSessionScanTaskRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("agents")
    private java.util.List<String> agents;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("allPositions")
    private Boolean allPositions;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("analysis")
    private Analysis analysis;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("analysisType")
    @com.aliyun.core.annotation.Validation(required = true)
    private String analysisType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("appToken")
    private String appToken;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("confirmScopeChange")
    private Boolean confirmScopeChange;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("definitionId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String definitionId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("executionMode")
    @com.aliyun.core.annotation.Validation(required = true)
    private String executionMode;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("fixedWindow")
    @com.aliyun.core.annotation.Validation(required = true)
    private FixedWindow fixedWindow;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("graphName")
    private String graphName;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("includeCollaboration")
    private Boolean includeCollaboration;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("maxRetryCount")
    private Integer maxRetryCount;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("name")
    @com.aliyun.core.annotation.Validation(required = true)
    private String name;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("opsUserCode")
    private String opsUserCode;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("opsUserId")
    private String opsUserId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("scope")
    @com.aliyun.core.annotation.Validation(required = true)
    private Scope scope;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("tenantId")
    private String tenantId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("version")
    @com.aliyun.core.annotation.Validation(required = true)
    private Integer version;

    private UpdateSessionScanTaskRequest(Builder builder) {
        super(builder);
        this.agents = builder.agents;
        this.allPositions = builder.allPositions;
        this.analysis = builder.analysis;
        this.analysisType = builder.analysisType;
        this.appToken = builder.appToken;
        this.confirmScopeChange = builder.confirmScopeChange;
        this.definitionId = builder.definitionId;
        this.executionMode = builder.executionMode;
        this.fixedWindow = builder.fixedWindow;
        this.graphName = builder.graphName;
        this.includeCollaboration = builder.includeCollaboration;
        this.maxRetryCount = builder.maxRetryCount;
        this.name = builder.name;
        this.opsUserCode = builder.opsUserCode;
        this.opsUserId = builder.opsUserId;
        this.scope = builder.scope;
        this.tenantId = builder.tenantId;
        this.version = builder.version;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateSessionScanTaskRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return agents
     */
    public java.util.List<String> getAgents() {
        return this.agents;
    }

    /**
     * @return allPositions
     */
    public Boolean getAllPositions() {
        return this.allPositions;
    }

    /**
     * @return analysis
     */
    public Analysis getAnalysis() {
        return this.analysis;
    }

    /**
     * @return analysisType
     */
    public String getAnalysisType() {
        return this.analysisType;
    }

    /**
     * @return appToken
     */
    public String getAppToken() {
        return this.appToken;
    }

    /**
     * @return confirmScopeChange
     */
    public Boolean getConfirmScopeChange() {
        return this.confirmScopeChange;
    }

    /**
     * @return definitionId
     */
    public String getDefinitionId() {
        return this.definitionId;
    }

    /**
     * @return executionMode
     */
    public String getExecutionMode() {
        return this.executionMode;
    }

    /**
     * @return fixedWindow
     */
    public FixedWindow getFixedWindow() {
        return this.fixedWindow;
    }

    /**
     * @return graphName
     */
    public String getGraphName() {
        return this.graphName;
    }

    /**
     * @return includeCollaboration
     */
    public Boolean getIncludeCollaboration() {
        return this.includeCollaboration;
    }

    /**
     * @return maxRetryCount
     */
    public Integer getMaxRetryCount() {
        return this.maxRetryCount;
    }

    /**
     * @return name
     */
    public String getName() {
        return this.name;
    }

    /**
     * @return opsUserCode
     */
    public String getOpsUserCode() {
        return this.opsUserCode;
    }

    /**
     * @return opsUserId
     */
    public String getOpsUserId() {
        return this.opsUserId;
    }

    /**
     * @return scope
     */
    public Scope getScope() {
        return this.scope;
    }

    /**
     * @return tenantId
     */
    public String getTenantId() {
        return this.tenantId;
    }

    /**
     * @return version
     */
    public Integer getVersion() {
        return this.version;
    }

    public static final class Builder extends Request.Builder<UpdateSessionScanTaskRequest, Builder> {
        private java.util.List<String> agents; 
        private Boolean allPositions; 
        private Analysis analysis; 
        private String analysisType; 
        private String appToken; 
        private Boolean confirmScopeChange; 
        private String definitionId; 
        private String executionMode; 
        private FixedWindow fixedWindow; 
        private String graphName; 
        private Boolean includeCollaboration; 
        private Integer maxRetryCount; 
        private String name; 
        private String opsUserCode; 
        private String opsUserId; 
        private Scope scope; 
        private String tenantId; 
        private Integer version; 

        private Builder() {
            super();
        } 

        private Builder(UpdateSessionScanTaskRequest request) {
            super(request);
            this.agents = request.agents;
            this.allPositions = request.allPositions;
            this.analysis = request.analysis;
            this.analysisType = request.analysisType;
            this.appToken = request.appToken;
            this.confirmScopeChange = request.confirmScopeChange;
            this.definitionId = request.definitionId;
            this.executionMode = request.executionMode;
            this.fixedWindow = request.fixedWindow;
            this.graphName = request.graphName;
            this.includeCollaboration = request.includeCollaboration;
            this.maxRetryCount = request.maxRetryCount;
            this.name = request.name;
            this.opsUserCode = request.opsUserCode;
            this.opsUserId = request.opsUserId;
            this.scope = request.scope;
            this.tenantId = request.tenantId;
            this.version = request.version;
        } 

        /**
         * <p>The technical names of the positions. If an empty array is passed, all positions are included by default.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;sales&quot;]</p>
         */
        public Builder agents(java.util.List<String> agents) {
            String agentsShrink = shrink(agents, "agents", "json");
            this.putBodyParameter("agents", agentsShrink);
            this.agents = agents;
            return this;
        }

        /**
         * <p>Specifies whether to select all positions. Default value: true when no positions are specified.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder allPositions(Boolean allPositions) {
            this.putBodyParameter("allPositions", allPositions);
            this.allPositions = allPositions;
            return this;
        }

        /**
         * <p>The analysis configuration required for custom analysis. This parameter is disabled for semantic optimization.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;scenario&quot;:&quot;FEEDBACK&quot;,&quot;prompt&quot;:&quot;Summarize the reasons for user thumbs-down&quot;}</p>
         */
        public Builder analysis(Analysis analysis) {
            String analysisShrink = shrink(analysis, "analysis", "json");
            this.putBodyParameter("analysis", analysisShrink);
            this.analysis = analysis;
            return this;
        }

        /**
         * <p>The analysis type. Valid values: SEMANTIC for semantic optimization and CUSTOM_ANALYSIS for custom analysis.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>CUSTOM_ANALYSIS</p>
         */
        public Builder analysisType(String analysisType) {
            this.putBodyParameter("analysisType", analysisType);
            this.analysisType = analysisType;
            return this;
        }

        /**
         * <p>The platform application token issued by the console. If specified, the task is executed as the user identified by opsUserId or opsUserCode.</p>
         * 
         * <strong>example:</strong>
         * <p>wn_app_xxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxxx</p>
         */
        public Builder appToken(String appToken) {
            this.putQueryParameter("appToken", appToken);
            this.appToken = appToken;
            return this;
        }

        /**
         * <p>Specifies whether to confirm the upgrade of the data extraction criteria for historical scans. Default value: false. This feature is enabled only after confirmation.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder confirmScopeChange(Boolean confirmScopeChange) {
            this.putBodyParameter("confirmScopeChange", confirmScopeChange);
            this.confirmScopeChange = confirmScopeChange;
            return this;
        }

        /**
         * <p>The ID of the task definition, which is returned by the create or list task operation. The value is a positive integer in text format.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1024</p>
         */
        public Builder definitionId(String definitionId) {
            this.putBodyParameter("definitionId", definitionId);
            this.definitionId = definitionId;
            return this;
        }

        /**
         * <p>The execution mode. Only manual tasks can be updated. Set the value to MANUAL.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>MANUAL</p>
         */
        public Builder executionMode(String executionMode) {
            this.putBodyParameter("executionMode", executionMode);
            this.executionMode = executionMode;
            return this;
        }

        /**
         * <p>The fixed time window required for manual tasks. The interval between the start time and end time must be greater than zero and no more than 30 days.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;start&quot;:&quot;2026-12-12T00:00:00Z&quot;,&quot;end&quot;:&quot;2026-12-13T00:00:00Z&quot;}</p>
         */
        public Builder fixedWindow(FixedWindow fixedWindow) {
            String fixedWindowShrink = shrink(fixedWindow, "fixedWindow", "json");
            this.putBodyParameter("fixedWindow", fixedWindowShrink);
            this.fixedWindow = fixedWindow;
            return this;
        }

        /**
         * <p>The technical name of the graph associated with the analysis.</p>
         * 
         * <strong>example:</strong>
         * <p>sales</p>
         */
        public Builder graphName(String graphName) {
            this.putBodyParameter("graphName", graphName);
            this.graphName = graphName;
            return this;
        }

        /**
         * <p>Specifies whether to include collaboration groups. Default value: true when no positions are specified.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder includeCollaboration(Boolean includeCollaboration) {
            this.putBodyParameter("includeCollaboration", includeCollaboration);
            this.includeCollaboration = includeCollaboration;
            return this;
        }

        /**
         * <p>The number of additional retries after an execution failure. Valid values: 1 to 5. Default value: 1.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder maxRetryCount(Integer maxRetryCount) {
            this.putBodyParameter("maxRetryCount", maxRetryCount);
            this.maxRetryCount = maxRetryCount;
            return this;
        }

        /**
         * <p>The name of the task. The name must be 1 to 30 characters in length after leading and trailing spaces are removed.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>Weekly feedback analysis</p>
         */
        public Builder name(String name) {
            this.putBodyParameter("name", name);
            this.name = name;
            return this;
        }

        /**
         * <p>The identifier value of the proxy user, which corresponds to the identifier configured in the application credentials, such as winnexo_uid, source_uid, or user attribute code. Specify either this parameter or opsUserId. If both are specified, opsUserId takes precedence.</p>
         * 
         * <strong>example:</strong>
         * <p>alice</p>
         */
        public Builder opsUserCode(String opsUserCode) {
            this.putQueryParameter("opsUserCode", opsUserCode);
            this.opsUserCode = opsUserCode;
            return this;
        }

        /**
         * <p>The identifier value of the proxy user, which corresponds to the identifier configured in the application credentials, such as winnexo_uid, source_uid, or user attribute code. Specify either this parameter or opsUserCode. If both are specified, opsUserId takes precedence.</p>
         * 
         * <strong>example:</strong>
         * <p>10001</p>
         */
        public Builder opsUserId(String opsUserId) {
            this.putQueryParameter("opsUserId", opsUserId);
            this.opsUserId = opsUserId;
            return this;
        }

        /**
         * <p>The session scope. The union of personal and workspace scopes. At least one scope must be enabled.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;personal&quot;:{&quot;enabled&quot;:true,&quot;feedbackUsers&quot;:[{&quot;channel&quot;:&quot;PC&quot;,&quot;userId&quot;:&quot;123&quot;}]}}</p>
         */
        public Builder scope(Scope scope) {
            String scopeShrink = shrink(scope, "scope", "json");
            this.putBodyParameter("scope", scopeShrink);
            this.scope = scope;
            return this;
        }

        /**
         * <p>The tenant ID. This is a common parameter. If not specified, the default tenant of the caller is used.</p>
         * 
         * <strong>example:</strong>
         * <p>10000</p>
         */
        public Builder tenantId(String tenantId) {
            this.putQueryParameter("tenantId", tenantId);
            this.tenantId = tenantId;
            return this;
        }

        /**
         * <p>The current version of the task. When updating, pass the version number returned by the most recent query.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder version(Integer version) {
            this.putBodyParameter("version", version);
            this.version = version;
            return this;
        }

        @Override
        public UpdateSessionScanTaskRequest build() {
            return new UpdateSessionScanTaskRequest(this);
        } 

    } 

    /**
     * 
     * {@link UpdateSessionScanTaskRequest} extends {@link TeaModel}
     *
     * <p>UpdateSessionScanTaskRequest</p>
     */
    public static class Segments extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("content")
        private String content;

        @com.aliyun.core.annotation.NameInMap("name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("skillCode")
        private String skillCode;

        @com.aliyun.core.annotation.NameInMap("type")
        @com.aliyun.core.annotation.Validation(required = true)
        private String type;

        private Segments(Builder builder) {
            this.content = builder.content;
            this.name = builder.name;
            this.skillCode = builder.skillCode;
            this.type = builder.type;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Segments create() {
            return builder().build();
        }

        /**
         * @return content
         */
        public String getContent() {
            return this.content;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return skillCode
         */
        public String getSkillCode() {
            return this.skillCode;
        }

        /**
         * @return type
         */
        public String getType() {
            return this.type;
        }

        public static final class Builder {
            private String content; 
            private String name; 
            private String skillCode; 
            private String type; 

            private Builder() {
            } 

            private Builder(Segments model) {
                this.content = model.content;
                this.name = model.name;
                this.skillCode = model.skillCode;
                this.type = model.type;
            } 

            /**
             * <p>The text content. This parameter cannot be empty and can contain up to 20,000 characters.</p>
             * 
             * <strong>example:</strong>
             * <p>Summarize the reasons by position</p>
             */
            public Builder content(String content) {
                this.content = content;
                return this;
            }

            /**
             * <p>The display name of the skill reference segment.</p>
             * 
             * <strong>example:</strong>
             * <p>Sales report</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The unique code of the skill.</p>
             * 
             * <strong>example:</strong>
             * <p>sales-report</p>
             */
            public Builder skillCode(String skillCode) {
                this.skillCode = skillCode;
                return this;
            }

            /**
             * <p>The type of the reference segment. Valid values: text for text and skill for skill.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>text</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            public Segments build() {
                return new Segments(this);
            } 

        } 

    }
    /**
     * 
     * {@link UpdateSessionScanTaskRequest} extends {@link TeaModel}
     *
     * <p>UpdateSessionScanTaskRequest</p>
     */
    public static class Analysis extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("modelTier")
        private String modelTier;

        @com.aliyun.core.annotation.NameInMap("prompt")
        @com.aliyun.core.annotation.Validation(required = true)
        private String prompt;

        @com.aliyun.core.annotation.NameInMap("referenceFileIds")
        private java.util.List<String> referenceFileIds;

        @com.aliyun.core.annotation.NameInMap("scenario")
        private String scenario;

        @com.aliyun.core.annotation.NameInMap("segments")
        private java.util.List<Segments> segments;

        @com.aliyun.core.annotation.NameInMap("skillCodes")
        private java.util.List<String> skillCodes;

        @com.aliyun.core.annotation.NameInMap("targetSkillCode")
        private String targetSkillCode;

        private Analysis(Builder builder) {
            this.modelTier = builder.modelTier;
            this.prompt = builder.prompt;
            this.referenceFileIds = builder.referenceFileIds;
            this.scenario = builder.scenario;
            this.segments = builder.segments;
            this.skillCodes = builder.skillCodes;
            this.targetSkillCode = builder.targetSkillCode;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Analysis create() {
            return builder().build();
        }

        /**
         * @return modelTier
         */
        public String getModelTier() {
            return this.modelTier;
        }

        /**
         * @return prompt
         */
        public String getPrompt() {
            return this.prompt;
        }

        /**
         * @return referenceFileIds
         */
        public java.util.List<String> getReferenceFileIds() {
            return this.referenceFileIds;
        }

        /**
         * @return scenario
         */
        public String getScenario() {
            return this.scenario;
        }

        /**
         * @return segments
         */
        public java.util.List<Segments> getSegments() {
            return this.segments;
        }

        /**
         * @return skillCodes
         */
        public java.util.List<String> getSkillCodes() {
            return this.skillCodes;
        }

        /**
         * @return targetSkillCode
         */
        public String getTargetSkillCode() {
            return this.targetSkillCode;
        }

        public static final class Builder {
            private String modelTier; 
            private String prompt; 
            private java.util.List<String> referenceFileIds; 
            private String scenario; 
            private java.util.List<Segments> segments; 
            private java.util.List<String> skillCodes; 
            private String targetSkillCode; 

            private Builder() {
            } 

            private Builder(Analysis model) {
                this.modelTier = model.modelTier;
                this.prompt = model.prompt;
                this.referenceFileIds = model.referenceFileIds;
                this.scenario = model.scenario;
                this.segments = model.segments;
                this.skillCodes = model.skillCodes;
                this.targetSkillCode = model.targetSkillCode;
            } 

            /**
             * <p>The model tier. Valid values: LIGHT for lightweight, STANDARD for standard (default), and FLAGSHIP for flagship.</p>
             * 
             * <strong>example:</strong>
             * <p>STANDARD</p>
             */
            public Builder modelTier(String modelTier) {
                this.modelTier = modelTier;
                return this;
            }

            /**
             * <p>The analysis prompt. This parameter cannot be empty and can contain up to 20,000 characters.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>Summarize the reasons for user thumbs-down</p>
             */
            public Builder prompt(String prompt) {
                this.prompt = prompt;
                return this;
            }

            /**
             * <p>The IDs of the accessible reference files. A maximum of 20 IDs can be specified.</p>
             * 
             * <strong>example:</strong>
             * <p>[&quot;file-01&quot;]</p>
             */
            public Builder referenceFileIds(java.util.List<String> referenceFileIds) {
                this.referenceFileIds = referenceFileIds;
                return this;
            }

            /**
             * <p>The analysis scenario. Valid values: GENERAL for general analysis (default), FEEDBACK for thumbs-up and thumbs-down analysis, and CREDIT for actual deduction analysis.</p>
             * 
             * <strong>example:</strong>
             * <p>FEEDBACK</p>
             */
            public Builder scenario(String scenario) {
                this.scenario = scenario;
                return this;
            }

            /**
             * <p>The ordered text and skill reference segments. A maximum of 100 segments can be specified.</p>
             * 
             * <strong>example:</strong>
             * <p>[{&quot;type&quot;:&quot;text&quot;,&quot;content&quot;:&quot;Summarize the reasons by position&quot;}]</p>
             */
            public Builder segments(java.util.List<Segments> segments) {
                this.segments = segments;
                return this;
            }

            /**
             * <p>The codes of the referenced skills. A maximum of 20 codes can be specified, which must be consistent with the ordered reference segments.</p>
             * 
             * <strong>example:</strong>
             * <p>[&quot;sales-report&quot;]</p>
             */
            public Builder skillCodes(java.util.List<String> skillCodes) {
                this.skillCodes = skillCodes;
                return this;
            }

            /**
             * <p>The code of the skill to be analyzed. This parameter can be specified only for CREDIT analysis.</p>
             * 
             * <strong>example:</strong>
             * <p>sales-report</p>
             */
            public Builder targetSkillCode(String targetSkillCode) {
                this.targetSkillCode = targetSkillCode;
                return this;
            }

            public Analysis build() {
                return new Analysis(this);
            } 

        } 

    }
    /**
     * 
     * {@link UpdateSessionScanTaskRequest} extends {@link TeaModel}
     *
     * <p>UpdateSessionScanTaskRequest</p>
     */
    public static class FixedWindow extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("end")
        @com.aliyun.core.annotation.Validation(required = true)
        private String end;

        @com.aliyun.core.annotation.NameInMap("start")
        @com.aliyun.core.annotation.Validation(required = true)
        private String start;

        private FixedWindow(Builder builder) {
            this.end = builder.end;
            this.start = builder.start;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static FixedWindow create() {
            return builder().build();
        }

        /**
         * @return end
         */
        public String getEnd() {
            return this.end;
        }

        /**
         * @return start
         */
        public String getStart() {
            return this.start;
        }

        public static final class Builder {
            private String end; 
            private String start; 

            private Builder() {
            } 

            private Builder(FixedWindow model) {
                this.end = model.end;
                this.start = model.start;
            } 

            /**
             * <p>The exclusive end time in ISO 8601 format with time zone.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-12-13T00:00:00Z</p>
             */
            public Builder end(String end) {
                this.end = end;
                return this;
            }

            /**
             * <p>The inclusive start time in ISO 8601 format with time zone.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-12-12T00:00:00Z</p>
             */
            public Builder start(String start) {
                this.start = start;
                return this;
            }

            public FixedWindow build() {
                return new FixedWindow(this);
            } 

        } 

    }
    /**
     * 
     * {@link UpdateSessionScanTaskRequest} extends {@link TeaModel}
     *
     * <p>UpdateSessionScanTaskRequest</p>
     */
    public static class FeedbackUsers extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("channel")
        @com.aliyun.core.annotation.Validation(required = true)
        private String channel;

        @com.aliyun.core.annotation.NameInMap("userId")
        @com.aliyun.core.annotation.Validation(required = true)
        private String userId;

        private FeedbackUsers(Builder builder) {
            this.channel = builder.channel;
            this.userId = builder.userId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static FeedbackUsers create() {
            return builder().build();
        }

        /**
         * @return channel
         */
        public String getChannel() {
            return this.channel;
        }

        /**
         * @return userId
         */
        public String getUserId() {
            return this.userId;
        }

        public static final class Builder {
            private String channel; 
            private String userId; 

            private Builder() {
            } 

            private Builder(FeedbackUsers model) {
                this.channel = model.channel;
                this.userId = model.userId;
            } 

            /**
             * <p>The feedback channel. Valid values: PC for platform users and DINGTALK for DingTalk users.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>PC</p>
             */
            public Builder channel(String channel) {
                this.channel = channel;
                return this;
            }

            /**
             * <p>The identifier of the user who provides feedback within the channel.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>123</p>
             */
            public Builder userId(String userId) {
                this.userId = userId;
                return this;
            }

            public FeedbackUsers build() {
                return new FeedbackUsers(this);
            } 

        } 

    }
    /**
     * 
     * {@link UpdateSessionScanTaskRequest} extends {@link TeaModel}
     *
     * <p>UpdateSessionScanTaskRequest</p>
     */
    public static class Group extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("conversationTypes")
        private java.util.List<String> conversationTypes;

        @com.aliyun.core.annotation.NameInMap("enabled")
        private Boolean enabled;

        @com.aliyun.core.annotation.NameInMap("feedbackUsers")
        private java.util.List<FeedbackUsers> feedbackUsers;

        @com.aliyun.core.annotation.NameInMap("initiators")
        private java.util.List<String> initiators;

        private Group(Builder builder) {
            this.conversationTypes = builder.conversationTypes;
            this.enabled = builder.enabled;
            this.feedbackUsers = builder.feedbackUsers;
            this.initiators = builder.initiators;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Group create() {
            return builder().build();
        }

        /**
         * @return conversationTypes
         */
        public java.util.List<String> getConversationTypes() {
            return this.conversationTypes;
        }

        /**
         * @return enabled
         */
        public Boolean getEnabled() {
            return this.enabled;
        }

        /**
         * @return feedbackUsers
         */
        public java.util.List<FeedbackUsers> getFeedbackUsers() {
            return this.feedbackUsers;
        }

        /**
         * @return initiators
         */
        public java.util.List<String> getInitiators() {
            return this.initiators;
        }

        public static final class Builder {
            private java.util.List<String> conversationTypes; 
            private Boolean enabled; 
            private java.util.List<FeedbackUsers> feedbackUsers; 
            private java.util.List<String> initiators; 

            private Builder() {
            } 

            private Builder(Group model) {
                this.conversationTypes = model.conversationTypes;
                this.enabled = model.enabled;
                this.feedbackUsers = model.feedbackUsers;
                this.initiators = model.initiators;
            } 

            /**
             * <p>The conversation types. Valid values: CHAT for regular conversations, SKILL for skill conversations, and AUTOMATION for automation conversations. If left empty, all types are included.</p>
             * 
             * <strong>example:</strong>
             * <p>[&quot;CHAT&quot;]</p>
             */
            public Builder conversationTypes(java.util.List<String> conversationTypes) {
                this.conversationTypes = conversationTypes;
                return this;
            }

            /**
             * <p>Specifies whether to enable this scope. Default value: false.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder enabled(Boolean enabled) {
                this.enabled = enabled;
                return this;
            }

            /**
             * <p>The users who provide feedback for thumbs-up and thumbs-down analysis. A maximum of 200 users can be specified. If left empty, all users are included.</p>
             * 
             * <strong>example:</strong>
             * <p>[{&quot;channel&quot;:&quot;PC&quot;,&quot;userId&quot;:&quot;123&quot;}]</p>
             */
            public Builder feedbackUsers(java.util.List<FeedbackUsers> feedbackUsers) {
                this.feedbackUsers = feedbackUsers;
                return this;
            }

            /**
             * <p>The identifiers of the initiators. If left empty, all initiators are included. This parameter is disabled for thumbs-up and thumbs-down analysis.</p>
             * 
             * <strong>example:</strong>
             * <p>[&quot;123&quot;]</p>
             */
            public Builder initiators(java.util.List<String> initiators) {
                this.initiators = initiators;
                return this;
            }

            public Group build() {
                return new Group(this);
            } 

        } 

    }
    /**
     * 
     * {@link UpdateSessionScanTaskRequest} extends {@link TeaModel}
     *
     * <p>UpdateSessionScanTaskRequest</p>
     */
    public static class PersonalFeedbackUsers extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("channel")
        @com.aliyun.core.annotation.Validation(required = true)
        private String channel;

        @com.aliyun.core.annotation.NameInMap("userId")
        @com.aliyun.core.annotation.Validation(required = true)
        private String userId;

        private PersonalFeedbackUsers(Builder builder) {
            this.channel = builder.channel;
            this.userId = builder.userId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static PersonalFeedbackUsers create() {
            return builder().build();
        }

        /**
         * @return channel
         */
        public String getChannel() {
            return this.channel;
        }

        /**
         * @return userId
         */
        public String getUserId() {
            return this.userId;
        }

        public static final class Builder {
            private String channel; 
            private String userId; 

            private Builder() {
            } 

            private Builder(PersonalFeedbackUsers model) {
                this.channel = model.channel;
                this.userId = model.userId;
            } 

            /**
             * <p>The feedback channel. Valid values: PC for platform users and DINGTALK for DingTalk users.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>PC</p>
             */
            public Builder channel(String channel) {
                this.channel = channel;
                return this;
            }

            /**
             * <p>The identifier of the user who provides feedback within the channel.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>123</p>
             */
            public Builder userId(String userId) {
                this.userId = userId;
                return this;
            }

            public PersonalFeedbackUsers build() {
                return new PersonalFeedbackUsers(this);
            } 

        } 

    }
    /**
     * 
     * {@link UpdateSessionScanTaskRequest} extends {@link TeaModel}
     *
     * <p>UpdateSessionScanTaskRequest</p>
     */
    public static class Personal extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("conversationTypes")
        private java.util.List<String> conversationTypes;

        @com.aliyun.core.annotation.NameInMap("enabled")
        private Boolean enabled;

        @com.aliyun.core.annotation.NameInMap("feedbackUsers")
        private java.util.List<PersonalFeedbackUsers> feedbackUsers;

        @com.aliyun.core.annotation.NameInMap("initiators")
        private java.util.List<String> initiators;

        private Personal(Builder builder) {
            this.conversationTypes = builder.conversationTypes;
            this.enabled = builder.enabled;
            this.feedbackUsers = builder.feedbackUsers;
            this.initiators = builder.initiators;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Personal create() {
            return builder().build();
        }

        /**
         * @return conversationTypes
         */
        public java.util.List<String> getConversationTypes() {
            return this.conversationTypes;
        }

        /**
         * @return enabled
         */
        public Boolean getEnabled() {
            return this.enabled;
        }

        /**
         * @return feedbackUsers
         */
        public java.util.List<PersonalFeedbackUsers> getFeedbackUsers() {
            return this.feedbackUsers;
        }

        /**
         * @return initiators
         */
        public java.util.List<String> getInitiators() {
            return this.initiators;
        }

        public static final class Builder {
            private java.util.List<String> conversationTypes; 
            private Boolean enabled; 
            private java.util.List<PersonalFeedbackUsers> feedbackUsers; 
            private java.util.List<String> initiators; 

            private Builder() {
            } 

            private Builder(Personal model) {
                this.conversationTypes = model.conversationTypes;
                this.enabled = model.enabled;
                this.feedbackUsers = model.feedbackUsers;
                this.initiators = model.initiators;
            } 

            /**
             * <p>The conversation types. Valid values: CHAT for regular conversations, SKILL for skill conversations, and AUTOMATION for automation conversations. If left empty, all types are included.</p>
             * 
             * <strong>example:</strong>
             * <p>[&quot;CHAT&quot;]</p>
             */
            public Builder conversationTypes(java.util.List<String> conversationTypes) {
                this.conversationTypes = conversationTypes;
                return this;
            }

            /**
             * <p>Specifies whether to enable this scope. Default value: false.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder enabled(Boolean enabled) {
                this.enabled = enabled;
                return this;
            }

            /**
             * <p>The users who provide feedback for thumbs-up and thumbs-down analysis. A maximum of 200 users can be specified. If left empty, all users are included.</p>
             * 
             * <strong>example:</strong>
             * <p>[{&quot;channel&quot;:&quot;PC&quot;,&quot;userId&quot;:&quot;123&quot;}]</p>
             */
            public Builder feedbackUsers(java.util.List<PersonalFeedbackUsers> feedbackUsers) {
                this.feedbackUsers = feedbackUsers;
                return this;
            }

            /**
             * <p>The identifiers of the initiators. If left empty, all initiators are included. This parameter is disabled for thumbs-up and thumbs-down analysis.</p>
             * 
             * <strong>example:</strong>
             * <p>[&quot;123&quot;]</p>
             */
            public Builder initiators(java.util.List<String> initiators) {
                this.initiators = initiators;
                return this;
            }

            public Personal build() {
                return new Personal(this);
            } 

        } 

    }
    /**
     * 
     * {@link UpdateSessionScanTaskRequest} extends {@link TeaModel}
     *
     * <p>UpdateSessionScanTaskRequest</p>
     */
    public static class Scope extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("group")
        private Group group;

        @com.aliyun.core.annotation.NameInMap("personal")
        private Personal personal;

        private Scope(Builder builder) {
            this.group = builder.group;
            this.personal = builder.personal;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Scope create() {
            return builder().build();
        }

        /**
         * @return group
         */
        public Group getGroup() {
            return this.group;
        }

        /**
         * @return personal
         */
        public Personal getPersonal() {
            return this.personal;
        }

        public static final class Builder {
            private Group group; 
            private Personal personal; 

            private Builder() {
            } 

            private Builder(Scope model) {
                this.group = model.group;
                this.personal = model.personal;
            } 

            /**
             * <p>The workspace session scope. If not specified, this scope is disabled.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;enabled&quot;:true,&quot;feedbackUsers&quot;:[{&quot;channel&quot;:&quot;PC&quot;,&quot;userId&quot;:&quot;123&quot;}]}</p>
             */
            public Builder group(Group group) {
                this.group = group;
                return this;
            }

            /**
             * <p>The personal session scope. If not specified, this scope is disabled.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;enabled&quot;:true,&quot;feedbackUsers&quot;:[{&quot;channel&quot;:&quot;PC&quot;,&quot;userId&quot;:&quot;123&quot;}]}</p>
             */
            public Builder personal(Personal personal) {
                this.personal = personal;
                return this;
            }

            public Scope build() {
                return new Scope(this);
            } 

        } 

    }
}
