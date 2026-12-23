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
 * {@link CreateSessionScanTaskRequest} extends {@link RequestModel}
 *
 * <p>CreateSessionScanTaskRequest</p>
 */
public class CreateSessionScanTaskRequest extends Request {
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
    @com.aliyun.core.annotation.NameInMap("executionMode")
    @com.aliyun.core.annotation.Validation(required = true)
    private String executionMode;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("fixedWindow")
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
    @com.aliyun.core.annotation.NameInMap("requestKey")
    @com.aliyun.core.annotation.Validation(required = true)
    private String requestKey;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("schedule")
    private Schedule schedule;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("scope")
    @com.aliyun.core.annotation.Validation(required = true)
    private Scope scope;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("startImmediately")
    private Boolean startImmediately;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("tenantId")
    private String tenantId;

    private CreateSessionScanTaskRequest(Builder builder) {
        super(builder);
        this.agents = builder.agents;
        this.allPositions = builder.allPositions;
        this.analysis = builder.analysis;
        this.analysisType = builder.analysisType;
        this.appToken = builder.appToken;
        this.executionMode = builder.executionMode;
        this.fixedWindow = builder.fixedWindow;
        this.graphName = builder.graphName;
        this.includeCollaboration = builder.includeCollaboration;
        this.maxRetryCount = builder.maxRetryCount;
        this.name = builder.name;
        this.opsUserCode = builder.opsUserCode;
        this.opsUserId = builder.opsUserId;
        this.requestKey = builder.requestKey;
        this.schedule = builder.schedule;
        this.scope = builder.scope;
        this.startImmediately = builder.startImmediately;
        this.tenantId = builder.tenantId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateSessionScanTaskRequest create() {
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
     * @return requestKey
     */
    public String getRequestKey() {
        return this.requestKey;
    }

    /**
     * @return schedule
     */
    public Schedule getSchedule() {
        return this.schedule;
    }

    /**
     * @return scope
     */
    public Scope getScope() {
        return this.scope;
    }

    /**
     * @return startImmediately
     */
    public Boolean getStartImmediately() {
        return this.startImmediately;
    }

    /**
     * @return tenantId
     */
    public String getTenantId() {
        return this.tenantId;
    }

    public static final class Builder extends Request.Builder<CreateSessionScanTaskRequest, Builder> {
        private java.util.List<String> agents; 
        private Boolean allPositions; 
        private Analysis analysis; 
        private String analysisType; 
        private String appToken; 
        private String executionMode; 
        private FixedWindow fixedWindow; 
        private String graphName; 
        private Boolean includeCollaboration; 
        private Integer maxRetryCount; 
        private String name; 
        private String opsUserCode; 
        private String opsUserId; 
        private String requestKey; 
        private Schedule schedule; 
        private Scope scope; 
        private Boolean startImmediately; 
        private String tenantId; 

        private Builder() {
            super();
        } 

        private Builder(CreateSessionScanTaskRequest request) {
            super(request);
            this.agents = request.agents;
            this.allPositions = request.allPositions;
            this.analysis = request.analysis;
            this.analysisType = request.analysisType;
            this.appToken = request.appToken;
            this.executionMode = request.executionMode;
            this.fixedWindow = request.fixedWindow;
            this.graphName = request.graphName;
            this.includeCollaboration = request.includeCollaboration;
            this.maxRetryCount = request.maxRetryCount;
            this.name = request.name;
            this.opsUserCode = request.opsUserCode;
            this.opsUserId = request.opsUserId;
            this.requestKey = request.requestKey;
            this.schedule = request.schedule;
            this.scope = request.scope;
            this.startImmediately = request.startImmediately;
            this.tenantId = request.tenantId;
        } 

        /**
         * <p>The technical names of the positions. An empty array indicates no restrictions on positions.</p>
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
         * <p>The analysis configuration. Required for custom analysis. Disabled for semantic optimization.</p>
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
         * <p>The analysis type. Valid values:</p>
         * <ul>
         * <li>SEMANTIC: Semantic optimization.</li>
         * <li>CUSTOM_ANALYSIS: Custom analysis.</li>
         * </ul>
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
         * <p>The execution mode. Valid values:</p>
         * <ul>
         * <li>MANUAL: Manual.</li>
         * <li>SCHEDULED: Scheduled.</li>
         * </ul>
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
         * <p>The fixed time window. Required for manual tasks. The interval between the start and end time must be greater than zero and no more than 30 days.</p>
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
         * <p>The task name. The name must be 1 to 30 characters in length after leading and trailing spaces are removed.</p>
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
         * <p>The proxy user identifier that corresponds to the identifier configured in the application credential, such as winnexo_uid, source_uid, or a user attribute code. Specify either this parameter or opsUserId. If both are specified, opsUserId takes precedence.</p>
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
         * <p>The proxy user identifier that corresponds to the identifier configured in the application credential, such as winnexo_uid, source_uid, or a user attribute code. Specify either this parameter or opsUserCode. If both are specified, opsUserId takes precedence.</p>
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
         * <p>The idempotency key for the same submission. Must be 1 to 128 characters in length. Use the original value for retries and a new value for new operations.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>b67af4b4-23e9-4384-8bb1-1199fd2b67c4</p>
         */
        public Builder requestKey(String requestKey) {
            this.putBodyParameter("requestKey", requestKey);
            this.requestKey = requestKey;
            return this;
        }

        /**
         * <p>The scheduling plan required for scheduled nodes. Scheduling is based on UTC+8.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;frequency&quot;:&quot;WEEKLY&quot;,&quot;weekday&quot;:1,&quot;runTime&quot;:&quot;09:00&quot;,&quot;lookbackDays&quot;:7}</p>
         */
        public Builder schedule(Schedule schedule) {
            String scheduleShrink = shrink(schedule, "schedule", "json");
            this.putBodyParameter("schedule", scheduleShrink);
            this.schedule = schedule;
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
         * <p>Specifies whether to submit the task for immediate first execution after creation. Default value: false. Can only be enabled for manual tasks.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder startImmediately(Boolean startImmediately) {
            this.putBodyParameter("startImmediately", startImmediately);
            this.startImmediately = startImmediately;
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

        @Override
        public CreateSessionScanTaskRequest build() {
            return new CreateSessionScanTaskRequest(this);
        } 

    } 

    /**
     * 
     * {@link CreateSessionScanTaskRequest} extends {@link TeaModel}
     *
     * <p>CreateSessionScanTaskRequest</p>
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
             * <p>The reference segment type. Valid values:</p>
             * <ul>
             * <li>text: Text.</li>
             * <li>skill: Skill.</li>
             * </ul>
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
     * {@link CreateSessionScanTaskRequest} extends {@link TeaModel}
     *
     * <p>CreateSessionScanTaskRequest</p>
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
             * <p>The model tier. Valid values:</p>
             * <ul>
             * <li>LIGHT: Lightweight.</li>
             * <li>STANDARD: Standard (default).</li>
             * <li>FLAGSHIP: Flagship.</li>
             * </ul>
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
             * <p>The IDs of the accessible reference files. Maximum: 20.</p>
             * 
             * <strong>example:</strong>
             * <p>[&quot;file-01&quot;]</p>
             */
            public Builder referenceFileIds(java.util.List<String> referenceFileIds) {
                this.referenceFileIds = referenceFileIds;
                return this;
            }

            /**
             * <p>The analysis scenario. Valid values:</p>
             * <ul>
             * <li>GENERAL: General analysis (default).</li>
             * <li>FEEDBACK: Thumbs-up/thumbs-down analysis.</li>
             * <li>CREDIT: Actual deduction analysis.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>FEEDBACK</p>
             */
            public Builder scenario(String scenario) {
                this.scenario = scenario;
                return this;
            }

            /**
             * <p>The ordered text and skill reference segments. Maximum: 100.</p>
             * 
             * <strong>example:</strong>
             * <p>[{&quot;type&quot;:&quot;text&quot;,&quot;content&quot;:&quot;Summarize the reasons by position&quot;}]</p>
             */
            public Builder segments(java.util.List<Segments> segments) {
                this.segments = segments;
                return this;
            }

            /**
             * <p>The referenced skill codes. Maximum: 20. Must be consistent with the ordered reference segments.</p>
             * 
             * <strong>example:</strong>
             * <p>[&quot;sales-report&quot;]</p>
             */
            public Builder skillCodes(java.util.List<String> skillCodes) {
                this.skillCodes = skillCodes;
                return this;
            }

            /**
             * <p>The skill code to be analyzed. Can only be specified for CREDIT analysis.</p>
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
     * {@link CreateSessionScanTaskRequest} extends {@link TeaModel}
     *
     * <p>CreateSessionScanTaskRequest</p>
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
     * {@link CreateSessionScanTaskRequest} extends {@link TeaModel}
     *
     * <p>CreateSessionScanTaskRequest</p>
     */
    public static class Schedule extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("frequency")
        @com.aliyun.core.annotation.Validation(required = true)
        private String frequency;

        @com.aliyun.core.annotation.NameInMap("lookbackDays")
        private Integer lookbackDays;

        @com.aliyun.core.annotation.NameInMap("runTime")
        @com.aliyun.core.annotation.Validation(required = true)
        private String runTime;

        @com.aliyun.core.annotation.NameInMap("timezone")
        private String timezone;

        @com.aliyun.core.annotation.NameInMap("weekday")
        private Integer weekday;

        private Schedule(Builder builder) {
            this.frequency = builder.frequency;
            this.lookbackDays = builder.lookbackDays;
            this.runTime = builder.runTime;
            this.timezone = builder.timezone;
            this.weekday = builder.weekday;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Schedule create() {
            return builder().build();
        }

        /**
         * @return frequency
         */
        public String getFrequency() {
            return this.frequency;
        }

        /**
         * @return lookbackDays
         */
        public Integer getLookbackDays() {
            return this.lookbackDays;
        }

        /**
         * @return runTime
         */
        public String getRunTime() {
            return this.runTime;
        }

        /**
         * @return timezone
         */
        public String getTimezone() {
            return this.timezone;
        }

        /**
         * @return weekday
         */
        public Integer getWeekday() {
            return this.weekday;
        }

        public static final class Builder {
            private String frequency; 
            private Integer lookbackDays; 
            private String runTime; 
            private String timezone; 
            private Integer weekday; 

            private Builder() {
            } 

            private Builder(Schedule model) {
                this.frequency = model.frequency;
                this.lookbackDays = model.lookbackDays;
                this.runTime = model.runTime;
                this.timezone = model.timezone;
                this.weekday = model.weekday;
            } 

            /**
             * <p>The schedule frequency. Valid values:</p>
             * <ul>
             * <li>DAILY: Daily.</li>
             * <li>WEEKLY: Weekly.</li>
             * </ul>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>WEEKLY</p>
             */
            public Builder frequency(String frequency) {
                this.frequency = frequency;
                return this;
            }

            /**
             * <p>The number of days to look back. Valid values: 1 to 30. Default value: 1 for daily schedules and 7 for weekly schedules.</p>
             * 
             * <strong>example:</strong>
             * <p>7</p>
             */
            public Builder lookbackDays(Integer lookbackDays) {
                this.lookbackDays = lookbackDays;
                return this;
            }

            /**
             * <p>The runtime in UTC+8. Format: HH:mm.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>09:00</p>
             */
            public Builder runTime(String runTime) {
                this.runTime = runTime;
                return this;
            }

            /**
             * <p>The schedule time zone. Fixed to Asia/Shanghai.</p>
             * 
             * <strong>example:</strong>
             * <p>Asia/Shanghai</p>
             */
            public Builder timezone(String timezone) {
                this.timezone = timezone;
                return this;
            }

            /**
             * <p>The day of the week. Valid values: 1 to 7, which represent Monday to Sunday. Required only for weekly schedules.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder weekday(Integer weekday) {
                this.weekday = weekday;
                return this;
            }

            public Schedule build() {
                return new Schedule(this);
            } 

        } 

    }
    /**
     * 
     * {@link CreateSessionScanTaskRequest} extends {@link TeaModel}
     *
     * <p>CreateSessionScanTaskRequest</p>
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
             * <p>The feedback channel. Valid values:</p>
             * <ul>
             * <li>PC: Platform user.</li>
             * <li>DINGTALK: DingTalk user.</li>
             * </ul>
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
             * <p>The feedback user identifier within the channel.</p>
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
     * {@link CreateSessionScanTaskRequest} extends {@link TeaModel}
     *
     * <p>CreateSessionScanTaskRequest</p>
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
             * <p>The conversation types. Valid values:</p>
             * <ul>
             * <li>CHAT: Regular conversation.</li>
             * <li>SKILL: Skill conversation.</li>
             * <li>AUTOMATION: Automation conversation.
             * If left empty, no restrictions apply.</li>
             * </ul>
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
             * <p>The feedback users for thumbs-up/thumbs-down analysis. Maximum: 200. If left empty, no restrictions apply.</p>
             * 
             * <strong>example:</strong>
             * <p>[{&quot;channel&quot;:&quot;PC&quot;,&quot;userId&quot;:&quot;123&quot;}]</p>
             */
            public Builder feedbackUsers(java.util.List<FeedbackUsers> feedbackUsers) {
                this.feedbackUsers = feedbackUsers;
                return this;
            }

            /**
             * <p>The initiator identifiers. If left empty, no restrictions apply. This parameter is disabled for thumbs-up/thumbs-down analysis.</p>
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
     * {@link CreateSessionScanTaskRequest} extends {@link TeaModel}
     *
     * <p>CreateSessionScanTaskRequest</p>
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
             * <p>The feedback channel. Valid values:</p>
             * <ul>
             * <li>PC: Platform user.</li>
             * <li>DINGTALK: DingTalk user.</li>
             * </ul>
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
             * <p>The feedback user identifier within the channel.</p>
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
     * {@link CreateSessionScanTaskRequest} extends {@link TeaModel}
     *
     * <p>CreateSessionScanTaskRequest</p>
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
             * <p>The conversation types. Valid values:</p>
             * <ul>
             * <li>CHAT: Regular conversation.</li>
             * <li>SKILL: Skill conversation.</li>
             * <li>AUTOMATION: Automation conversation.
             * If left empty, no restrictions apply.</li>
             * </ul>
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
             * <p>The feedback users for thumbs-up/thumbs-down analysis. Maximum: 200. If left empty, no restrictions apply.</p>
             * 
             * <strong>example:</strong>
             * <p>[{&quot;channel&quot;:&quot;PC&quot;,&quot;userId&quot;:&quot;123&quot;}]</p>
             */
            public Builder feedbackUsers(java.util.List<PersonalFeedbackUsers> feedbackUsers) {
                this.feedbackUsers = feedbackUsers;
                return this;
            }

            /**
             * <p>The initiator identifiers. If left empty, no restrictions apply. This parameter is disabled for thumbs-up/thumbs-down analysis.</p>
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
     * {@link CreateSessionScanTaskRequest} extends {@link TeaModel}
     *
     * <p>CreateSessionScanTaskRequest</p>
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
