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
 * {@link GetSessionScanTaskResponseBody} extends {@link TeaModel}
 *
 * <p>GetSessionScanTaskResponseBody</p>
 */
public class GetSessionScanTaskResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("agents")
    private java.util.List<String> agents;

    @com.aliyun.core.annotation.NameInMap("allPositions")
    private Boolean allPositions;

    @com.aliyun.core.annotation.NameInMap("analysis")
    private Analysis analysis;

    @com.aliyun.core.annotation.NameInMap("analysisType")
    private String analysisType;

    @com.aliyun.core.annotation.NameInMap("blockedReason")
    private String blockedReason;

    @com.aliyun.core.annotation.NameInMap("canEdit")
    private Boolean canEdit;

    @com.aliyun.core.annotation.NameInMap("canRun")
    private Boolean canRun;

    @com.aliyun.core.annotation.NameInMap("code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("definitionId")
    private String definitionId;

    @com.aliyun.core.annotation.NameInMap("executionMode")
    private String executionMode;

    @com.aliyun.core.annotation.NameInMap("fixedWindow")
    private FixedWindow fixedWindow;

    @com.aliyun.core.annotation.NameInMap("graphName")
    private String graphName;

    @com.aliyun.core.annotation.NameInMap("includeCollaboration")
    private Boolean includeCollaboration;

    @com.aliyun.core.annotation.NameInMap("maxRetryCount")
    private Integer maxRetryCount;

    @com.aliyun.core.annotation.NameInMap("message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("name")
    private String name;

    @com.aliyun.core.annotation.NameInMap("nextRunAt")
    private String nextRunAt;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("requiresScopeConfirmation")
    private Boolean requiresScopeConfirmation;

    @com.aliyun.core.annotation.NameInMap("scenario")
    private String scenario;

    @com.aliyun.core.annotation.NameInMap("schedule")
    private Schedule schedule;

    @com.aliyun.core.annotation.NameInMap("scheduleEnabled")
    private Boolean scheduleEnabled;

    @com.aliyun.core.annotation.NameInMap("scope")
    private Scope scope;

    @com.aliyun.core.annotation.NameInMap("scopeSemantics")
    private String scopeSemantics;

    @com.aliyun.core.annotation.NameInMap("updatedAt")
    private String updatedAt;

    @com.aliyun.core.annotation.NameInMap("version")
    private Integer version;

    private GetSessionScanTaskResponseBody(Builder builder) {
        this.agents = builder.agents;
        this.allPositions = builder.allPositions;
        this.analysis = builder.analysis;
        this.analysisType = builder.analysisType;
        this.blockedReason = builder.blockedReason;
        this.canEdit = builder.canEdit;
        this.canRun = builder.canRun;
        this.code = builder.code;
        this.definitionId = builder.definitionId;
        this.executionMode = builder.executionMode;
        this.fixedWindow = builder.fixedWindow;
        this.graphName = builder.graphName;
        this.includeCollaboration = builder.includeCollaboration;
        this.maxRetryCount = builder.maxRetryCount;
        this.message = builder.message;
        this.name = builder.name;
        this.nextRunAt = builder.nextRunAt;
        this.requestId = builder.requestId;
        this.requiresScopeConfirmation = builder.requiresScopeConfirmation;
        this.scenario = builder.scenario;
        this.schedule = builder.schedule;
        this.scheduleEnabled = builder.scheduleEnabled;
        this.scope = builder.scope;
        this.scopeSemantics = builder.scopeSemantics;
        this.updatedAt = builder.updatedAt;
        this.version = builder.version;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetSessionScanTaskResponseBody create() {
        return builder().build();
    }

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
     * @return blockedReason
     */
    public String getBlockedReason() {
        return this.blockedReason;
    }

    /**
     * @return canEdit
     */
    public Boolean getCanEdit() {
        return this.canEdit;
    }

    /**
     * @return canRun
     */
    public Boolean getCanRun() {
        return this.canRun;
    }

    /**
     * @return code
     */
    public String getCode() {
        return this.code;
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
     * @return message
     */
    public String getMessage() {
        return this.message;
    }

    /**
     * @return name
     */
    public String getName() {
        return this.name;
    }

    /**
     * @return nextRunAt
     */
    public String getNextRunAt() {
        return this.nextRunAt;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return requiresScopeConfirmation
     */
    public Boolean getRequiresScopeConfirmation() {
        return this.requiresScopeConfirmation;
    }

    /**
     * @return scenario
     */
    public String getScenario() {
        return this.scenario;
    }

    /**
     * @return schedule
     */
    public Schedule getSchedule() {
        return this.schedule;
    }

    /**
     * @return scheduleEnabled
     */
    public Boolean getScheduleEnabled() {
        return this.scheduleEnabled;
    }

    /**
     * @return scope
     */
    public Scope getScope() {
        return this.scope;
    }

    /**
     * @return scopeSemantics
     */
    public String getScopeSemantics() {
        return this.scopeSemantics;
    }

    /**
     * @return updatedAt
     */
    public String getUpdatedAt() {
        return this.updatedAt;
    }

    /**
     * @return version
     */
    public Integer getVersion() {
        return this.version;
    }

    public static final class Builder {
        private java.util.List<String> agents; 
        private Boolean allPositions; 
        private Analysis analysis; 
        private String analysisType; 
        private String blockedReason; 
        private Boolean canEdit; 
        private Boolean canRun; 
        private String code; 
        private String definitionId; 
        private String executionMode; 
        private FixedWindow fixedWindow; 
        private String graphName; 
        private Boolean includeCollaboration; 
        private Integer maxRetryCount; 
        private String message; 
        private String name; 
        private String nextRunAt; 
        private String requestId; 
        private Boolean requiresScopeConfirmation; 
        private String scenario; 
        private Schedule schedule; 
        private Boolean scheduleEnabled; 
        private Scope scope; 
        private String scopeSemantics; 
        private String updatedAt; 
        private Integer version; 

        private Builder() {
        } 

        private Builder(GetSessionScanTaskResponseBody model) {
            this.agents = model.agents;
            this.allPositions = model.allPositions;
            this.analysis = model.analysis;
            this.analysisType = model.analysisType;
            this.blockedReason = model.blockedReason;
            this.canEdit = model.canEdit;
            this.canRun = model.canRun;
            this.code = model.code;
            this.definitionId = model.definitionId;
            this.executionMode = model.executionMode;
            this.fixedWindow = model.fixedWindow;
            this.graphName = model.graphName;
            this.includeCollaboration = model.includeCollaboration;
            this.maxRetryCount = model.maxRetryCount;
            this.message = model.message;
            this.name = model.name;
            this.nextRunAt = model.nextRunAt;
            this.requestId = model.requestId;
            this.requiresScopeConfirmation = model.requiresScopeConfirmation;
            this.scenario = model.scenario;
            this.schedule = model.schedule;
            this.scheduleEnabled = model.scheduleEnabled;
            this.scope = model.scope;
            this.scopeSemantics = model.scopeSemantics;
            this.updatedAt = model.updatedAt;
            this.version = model.version;
        } 

        /**
         * <p>The technical names of the positions. If you pass an empty array, all positions are included by default.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;sales&quot;]</p>
         */
        public Builder agents(java.util.List<String> agents) {
            this.agents = agents;
            return this;
        }

        /**
         * <p>Specifies whether to select all positions. If no position is specified, this feature is enabled by default.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder allPositions(Boolean allPositions) {
            this.allPositions = allPositions;
            return this;
        }

        /**
         * <p>The analysis configuration required for custom analysis. This field is disabled for semantic optimization.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;scenario&quot;:&quot;FEEDBACK&quot;,&quot;prompt&quot;:&quot;Summarize the reasons why users give a thumbs-down&quot;}</p>
         */
        public Builder analysis(Analysis analysis) {
            this.analysis = analysis;
            return this;
        }

        /**
         * <p>The analysis type. Valid values:</p>
         * <ul>
         * <li>SEMANTIC: semantic optimization</li>
         * <li>CUSTOM_ANALYSIS: custom analysis</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>CUSTOM_ANALYSIS</p>
         */
        public Builder analysisType(String analysisType) {
            this.analysisType = analysisType;
            return this;
        }

        /**
         * <p>The identifier of the reason why the operation cannot be performed. This field is empty when the operation can be performed.</p>
         * 
         * <strong>example:</strong>
         * <p>ANALYSIS_RESULT_NOT_READY</p>
         */
        public Builder blockedReason(String blockedReason) {
            this.blockedReason = blockedReason;
            return this;
        }

        /**
         * <p>Specifies whether you are allowed to edit the current manual task.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder canEdit(Boolean canEdit) {
            this.canEdit = canEdit;
            return this;
        }

        /**
         * <p>Specifies whether you are allowed to manually run the current manual task.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder canRun(Boolean canRun) {
            this.canRun = canRun;
            return this;
        }

        /**
         * <p>The business status code. A value of 200 indicates success. A failure returns a backend error code, such as ERR.* or InvalidParameter.*.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The task definition ID returned by the create operation or the task list. The value must be a positive integer in string format.</p>
         * 
         * <strong>example:</strong>
         * <p>1024</p>
         */
        public Builder definitionId(String definitionId) {
            this.definitionId = definitionId;
            return this;
        }

        /**
         * <p>The execution mode. Valid values:</p>
         * <ul>
         * <li>MANUAL: manual execution</li>
         * <li>SCHEDULED: scheduled execution</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>MANUAL</p>
         */
        public Builder executionMode(String executionMode) {
            this.executionMode = executionMode;
            return this;
        }

        /**
         * <p>The fixed time window required for manual tasks. The interval between the start time and the end time must be greater than zero and cannot exceed 30 days.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;start&quot;:&quot;2026-12-12T00:00:00Z&quot;,&quot;end&quot;:&quot;2026-12-13T00:00:00Z&quot;}</p>
         */
        public Builder fixedWindow(FixedWindow fixedWindow) {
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
            this.graphName = graphName;
            return this;
        }

        /**
         * <p>Specifies whether to include collaboration groups. If no position is specified, this feature is enabled by default.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder includeCollaboration(Boolean includeCollaboration) {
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
            this.maxRetryCount = maxRetryCount;
            return this;
        }

        /**
         * <p>The error description. This field is empty when the request is successful.</p>
         * 
         * <strong>example:</strong>
         * <p>success</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>The task name. The name must be 1 to 30 characters in length after leading and trailing spaces are removed.</p>
         * 
         * <strong>example:</strong>
         * <p>Weekly feedback analysis</p>
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * <p>The next scheduled execution time in UTC. This field is empty when the scheduled plan is disabled.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-21T01:00:00Z</p>
         */
        public Builder nextRunAt(String nextRunAt) {
            this.nextRunAt = nextRunAt;
            return this;
        }

        /**
         * <p>The request tracking ID.</p>
         * 
         * <strong>example:</strong>
         * <p>019FF406-1B10-0065-A97D-2D1920C2A03D</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>Specifies whether you need to confirm the change in the data extraction criteria for historical tasks.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder requiresScopeConfirmation(Boolean requiresScopeConfirmation) {
            this.requiresScopeConfirmation = requiresScopeConfirmation;
            return this;
        }

        /**
         * <p>The analysis scenario. Valid values:</p>
         * <ul>
         * <li>GENERAL: general analysis. This is the default value.</li>
         * <li>FEEDBACK: thumbs-up and thumbs-down analysis</li>
         * <li>CREDIT: actual deduction analysis</li>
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
         * <p>The execution plan required for scheduled nodes. Scheduling is based on UTC+8.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;frequency&quot;:&quot;WEEKLY&quot;,&quot;weekday&quot;:1,&quot;runTime&quot;:&quot;09:00&quot;,&quot;lookbackDays&quot;:7}</p>
         */
        public Builder schedule(Schedule schedule) {
            this.schedule = schedule;
            return this;
        }

        /**
         * <p>Specifies whether the scheduled plan is enabled. If this feature is disabled, scheduled execution is not triggered.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder scheduleEnabled(Boolean scheduleEnabled) {
            this.scheduleEnabled = scheduleEnabled;
            return this;
        }

        /**
         * <p>The session scope. The union of personal and workspace scopes is used. At least one scope must be enabled.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;personal&quot;:{&quot;enabled&quot;:true,&quot;feedbackUsers&quot;:[{&quot;channel&quot;:&quot;PC&quot;,&quot;userId&quot;:&quot;123&quot;}]}}</p>
         */
        public Builder scope(Scope scope) {
            this.scope = scope;
            return this;
        }

        /**
         * <p>The time criteria for data extraction. The time is calculated based on the conversation creation time, response time, or feedback time.</p>
         * 
         * <strong>example:</strong>
         * <p>FEEDBACK_TIME_V1</p>
         */
        public Builder scopeSemantics(String scopeSemantics) {
            this.scopeSemantics = scopeSemantics;
            return this;
        }

        /**
         * <p>The most recent update time of the configuration. The time is displayed in UTC.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-14T01:00:00Z</p>
         */
        public Builder updatedAt(String updatedAt) {
            this.updatedAt = updatedAt;
            return this;
        }

        /**
         * <p>The current task version. When you update the task, pass the version number returned by the most recent query.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder version(Integer version) {
            this.version = version;
            return this;
        }

        public GetSessionScanTaskResponseBody build() {
            return new GetSessionScanTaskResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetSessionScanTaskResponseBody} extends {@link TeaModel}
     *
     * <p>GetSessionScanTaskResponseBody</p>
     */
    public static class Segments extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("content")
        private String content;

        @com.aliyun.core.annotation.NameInMap("name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("skillCode")
        private String skillCode;

        @com.aliyun.core.annotation.NameInMap("type")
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
             * <p>The text content. This field cannot be empty and can contain up to 20,000 characters.</p>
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
             * <p>The type of the reference segment. Valid values:</p>
             * <ul>
             * <li>text: text</li>
             * <li>skill: skill</li>
             * </ul>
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
     * {@link GetSessionScanTaskResponseBody} extends {@link TeaModel}
     *
     * <p>GetSessionScanTaskResponseBody</p>
     */
    public static class Analysis extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("modelTier")
        private String modelTier;

        @com.aliyun.core.annotation.NameInMap("prompt")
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
             * <li>LIGHT: lightweight</li>
             * <li>STANDARD: standard. This is the default value.</li>
             * <li>FLAGSHIP: flagship</li>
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
             * <p>The analysis prompt. This field cannot be empty and can contain up to 20,000 characters.</p>
             * 
             * <strong>example:</strong>
             * <p>Summarize the reasons why users give a thumbs-down</p>
             */
            public Builder prompt(String prompt) {
                this.prompt = prompt;
                return this;
            }

            /**
             * <p>The IDs of the accessible reference files. You can specify up to 20 IDs.</p>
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
             * <li>GENERAL: general analysis. This is the default value.</li>
             * <li>FEEDBACK: thumbs-up and thumbs-down analysis</li>
             * <li>CREDIT: actual deduction analysis</li>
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
             * <p>The ordered text and skill reference segments. You can specify up to 100 segments.</p>
             * 
             * <strong>example:</strong>
             * <p>[{&quot;type&quot;:&quot;text&quot;,&quot;content&quot;:&quot;Summarize the reasons by position&quot;}]</p>
             */
            public Builder segments(java.util.List<Segments> segments) {
                this.segments = segments;
                return this;
            }

            /**
             * <p>The codes of the referenced skills. You can specify up to 20 codes, which must be consistent with the ordered reference segments.</p>
             * 
             * <strong>example:</strong>
             * <p>[&quot;sales-report&quot;]</p>
             */
            public Builder skillCodes(java.util.List<String> skillCodes) {
                this.skillCodes = skillCodes;
                return this;
            }

            /**
             * <p>The code of the skill to be analyzed. This field can be specified only for CREDIT analysis.</p>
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
     * {@link GetSessionScanTaskResponseBody} extends {@link TeaModel}
     *
     * <p>GetSessionScanTaskResponseBody</p>
     */
    public static class FixedWindow extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("end")
        private String end;

        @com.aliyun.core.annotation.NameInMap("start")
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
     * {@link GetSessionScanTaskResponseBody} extends {@link TeaModel}
     *
     * <p>GetSessionScanTaskResponseBody</p>
     */
    public static class Schedule extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("frequency")
        private String frequency;

        @com.aliyun.core.annotation.NameInMap("lookbackDays")
        private Integer lookbackDays;

        @com.aliyun.core.annotation.NameInMap("runTime")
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
             * <p>The scheduling frequency. Valid values:</p>
             * <ul>
             * <li>DAILY: every day</li>
             * <li>WEEKLY: every week</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>WEEKLY</p>
             */
            public Builder frequency(String frequency) {
                this.frequency = frequency;
                return this;
            }

            /**
             * <p>The number of days to look back. Valid values: 1 to 30. The default value is 1 for daily plans and 7 for weekly plans.</p>
             * 
             * <strong>example:</strong>
             * <p>7</p>
             */
            public Builder lookbackDays(Integer lookbackDays) {
                this.lookbackDays = lookbackDays;
                return this;
            }

            /**
             * <p>The runtime in UTC+8. The format is HH:mm.</p>
             * 
             * <strong>example:</strong>
             * <p>09:00</p>
             */
            public Builder runTime(String runTime) {
                this.runTime = runTime;
                return this;
            }

            /**
             * <p>The scheduling time zone. The value is fixed to Asia/Shanghai.</p>
             * 
             * <strong>example:</strong>
             * <p>Asia/Shanghai</p>
             */
            public Builder timezone(String timezone) {
                this.timezone = timezone;
                return this;
            }

            /**
             * <p>The day of the week. Valid values: 1 to 7, which represent Monday to Sunday. This field is required only for weekly plans.</p>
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
     * {@link GetSessionScanTaskResponseBody} extends {@link TeaModel}
     *
     * <p>GetSessionScanTaskResponseBody</p>
     */
    public static class FeedbackUsers extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("channel")
        private String channel;

        @com.aliyun.core.annotation.NameInMap("userId")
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
             * <li>PC: platform user</li>
             * <li>DINGTALK: DingTalk user</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>PC</p>
             */
            public Builder channel(String channel) {
                this.channel = channel;
                return this;
            }

            /**
             * <p>The identifier of the feedback user within the channel.</p>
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
     * {@link GetSessionScanTaskResponseBody} extends {@link TeaModel}
     *
     * <p>GetSessionScanTaskResponseBody</p>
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
             * <li>CHAT: regular conversation</li>
             * <li>SKILL: skill conversation</li>
             * <li>AUTOMATION: automation conversation
             * If you leave this field empty, all conversation types are included.</li>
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
             * <p>Specifies whether to enable the personal scope. Default value: false.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder enabled(Boolean enabled) {
                this.enabled = enabled;
                return this;
            }

            /**
             * <p>The users who provide feedback for thumbs-up and thumbs-down analysis. You can specify up to 200 users. If you leave this field empty, all feedback users are included.</p>
             * 
             * <strong>example:</strong>
             * <p>[{&quot;channel&quot;:&quot;PC&quot;,&quot;userId&quot;:&quot;123&quot;}]</p>
             */
            public Builder feedbackUsers(java.util.List<FeedbackUsers> feedbackUsers) {
                this.feedbackUsers = feedbackUsers;
                return this;
            }

            /**
             * <p>The initiator identifiers. If you leave this field empty, all initiators are included. This field is disabled for thumbs-up and thumbs-down analysis.</p>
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
     * {@link GetSessionScanTaskResponseBody} extends {@link TeaModel}
     *
     * <p>GetSessionScanTaskResponseBody</p>
     */
    public static class PersonalFeedbackUsers extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("channel")
        private String channel;

        @com.aliyun.core.annotation.NameInMap("userId")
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
             * <li>PC: platform user</li>
             * <li>DINGTALK: DingTalk user</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>PC</p>
             */
            public Builder channel(String channel) {
                this.channel = channel;
                return this;
            }

            /**
             * <p>The identifier of the feedback user within the channel.</p>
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
     * {@link GetSessionScanTaskResponseBody} extends {@link TeaModel}
     *
     * <p>GetSessionScanTaskResponseBody</p>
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
             * <li>CHAT: regular conversation</li>
             * <li>SKILL: skill conversation</li>
             * <li>AUTOMATION: automation conversation
             * If you leave this field empty, all conversation types are included.</li>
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
             * <p>Specifies whether to enable the personal scope. Default value: false.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder enabled(Boolean enabled) {
                this.enabled = enabled;
                return this;
            }

            /**
             * <p>The users who provide feedback for thumbs-up and thumbs-down analysis. You can specify up to 200 users. If you leave this field empty, all feedback users are included.</p>
             * 
             * <strong>example:</strong>
             * <p>[{&quot;channel&quot;:&quot;PC&quot;,&quot;userId&quot;:&quot;123&quot;}]</p>
             */
            public Builder feedbackUsers(java.util.List<PersonalFeedbackUsers> feedbackUsers) {
                this.feedbackUsers = feedbackUsers;
                return this;
            }

            /**
             * <p>The initiator identifiers. If you leave this field empty, all initiators are included. This field is disabled for thumbs-up and thumbs-down analysis.</p>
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
     * {@link GetSessionScanTaskResponseBody} extends {@link TeaModel}
     *
     * <p>GetSessionScanTaskResponseBody</p>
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
             * <p>The workspace session scope. If this parameter is not specified, the workspace scope is disabled.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;enabled&quot;:true,&quot;feedbackUsers&quot;:[{&quot;channel&quot;:&quot;PC&quot;,&quot;userId&quot;:&quot;123&quot;}]}</p>
             */
            public Builder group(Group group) {
                this.group = group;
                return this;
            }

            /**
             * <p>The personal session scope. If this parameter is not specified, the personal scope is disabled.</p>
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
