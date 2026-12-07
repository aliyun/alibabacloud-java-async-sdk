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
 * {@link GetJobRunResponseBody} extends {@link TeaModel}
 *
 * <p>GetJobRunResponseBody</p>
 */
public class GetJobRunResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("jobRun")
    private JobRun jobRun;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    private GetJobRunResponseBody(Builder builder) {
        this.jobRun = builder.jobRun;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetJobRunResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return jobRun
     */
    public JobRun getJobRun() {
        return this.jobRun;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private JobRun jobRun; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(GetJobRunResponseBody model) {
            this.jobRun = model.jobRun;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The job run details.</p>
         */
        public Builder jobRun(JobRun jobRun) {
            this.jobRun = jobRun;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>DD6B1B2A-5837-5237-ABE4-FF0C8944****</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public GetJobRunResponseBody build() {
            return new GetJobRunResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetJobRunResponseBody} extends {@link TeaModel}
     *
     * <p>GetJobRunResponseBody</p>
     */
    public static class ConfigurationOverrides extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("configurations")
        private java.util.List<Configuration> configurations;

        private ConfigurationOverrides(Builder builder) {
            this.configurations = builder.configurations;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ConfigurationOverrides create() {
            return builder().build();
        }

        /**
         * @return configurations
         */
        public java.util.List<Configuration> getConfigurations() {
            return this.configurations;
        }

        public static final class Builder {
            private java.util.List<Configuration> configurations; 

            private Builder() {
            } 

            private Builder(ConfigurationOverrides model) {
                this.configurations = model.configurations;
            } 

            /**
             * <p>The list of configurations.</p>
             */
            public Builder configurations(java.util.List<Configuration> configurations) {
                this.configurations = configurations;
                return this;
            }

            public ConfigurationOverrides build() {
                return new ConfigurationOverrides(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetJobRunResponseBody} extends {@link TeaModel}
     *
     * <p>GetJobRunResponseBody</p>
     */
    public static class StateChangeReason extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("code")
        private String code;

        @com.aliyun.core.annotation.NameInMap("message")
        private String message;

        private StateChangeReason(Builder builder) {
            this.code = builder.code;
            this.message = builder.message;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static StateChangeReason create() {
            return builder().build();
        }

        /**
         * @return code
         */
        public String getCode() {
            return this.code;
        }

        /**
         * @return message
         */
        public String getMessage() {
            return this.message;
        }

        public static final class Builder {
            private String code; 
            private String message; 

            private Builder() {
            } 

            private Builder(StateChangeReason model) {
                this.code = model.code;
                this.message = model.message;
            } 

            /**
             * <p>The error code.</p>
             * 
             * <strong>example:</strong>
             * <p>ERR-100000</p>
             */
            public Builder code(String code) {
                this.code = code;
                return this;
            }

            /**
             * <p>The error message.</p>
             * 
             * <strong>example:</strong>
             * <p>connection refused</p>
             */
            public Builder message(String message) {
                this.message = message;
                return this;
            }

            public StateChangeReason build() {
                return new StateChangeReason(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetJobRunResponseBody} extends {@link TeaModel}
     *
     * <p>GetJobRunResponseBody</p>
     */
    public static class TokenDetails extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("enableThinking")
        private String enableThinking;

        @com.aliyun.core.annotation.NameInMap("inputModality")
        private String inputModality;

        @com.aliyun.core.annotation.NameInMap("itemCode")
        private String itemCode;

        @com.aliyun.core.annotation.NameInMap("meterKind")
        private String meterKind;

        @com.aliyun.core.annotation.NameInMap("modelName")
        private String modelName;

        @com.aliyun.core.annotation.NameInMap("quantity")
        private Long quantity;

        @com.aliyun.core.annotation.NameInMap("tokenRange")
        private String tokenRange;

        @com.aliyun.core.annotation.NameInMap("tokenSource")
        private String tokenSource;

        @com.aliyun.core.annotation.NameInMap("tokenUsed")
        private Long tokenUsed;

        private TokenDetails(Builder builder) {
            this.enableThinking = builder.enableThinking;
            this.inputModality = builder.inputModality;
            this.itemCode = builder.itemCode;
            this.meterKind = builder.meterKind;
            this.modelName = builder.modelName;
            this.quantity = builder.quantity;
            this.tokenRange = builder.tokenRange;
            this.tokenSource = builder.tokenSource;
            this.tokenUsed = builder.tokenUsed;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static TokenDetails create() {
            return builder().build();
        }

        /**
         * @return enableThinking
         */
        public String getEnableThinking() {
            return this.enableThinking;
        }

        /**
         * @return inputModality
         */
        public String getInputModality() {
            return this.inputModality;
        }

        /**
         * @return itemCode
         */
        public String getItemCode() {
            return this.itemCode;
        }

        /**
         * @return meterKind
         */
        public String getMeterKind() {
            return this.meterKind;
        }

        /**
         * @return modelName
         */
        public String getModelName() {
            return this.modelName;
        }

        /**
         * @return quantity
         */
        public Long getQuantity() {
            return this.quantity;
        }

        /**
         * @return tokenRange
         */
        public String getTokenRange() {
            return this.tokenRange;
        }

        /**
         * @return tokenSource
         */
        public String getTokenSource() {
            return this.tokenSource;
        }

        /**
         * @return tokenUsed
         */
        public Long getTokenUsed() {
            return this.tokenUsed;
        }

        public static final class Builder {
            private String enableThinking; 
            private String inputModality; 
            private String itemCode; 
            private String meterKind; 
            private String modelName; 
            private Long quantity; 
            private String tokenRange; 
            private String tokenSource; 
            private Long tokenUsed; 

            private Builder() {
            } 

            private Builder(TokenDetails model) {
                this.enableThinking = model.enableThinking;
                this.inputModality = model.inputModality;
                this.itemCode = model.itemCode;
                this.meterKind = model.meterKind;
                this.modelName = model.modelName;
                this.quantity = model.quantity;
                this.tokenRange = model.tokenRange;
                this.tokenSource = model.tokenSource;
                this.tokenUsed = model.tokenUsed;
            } 

            /**
             * <p>Specifies whether thinking mode is enabled.</p>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder enableThinking(String enableThinking) {
                this.enableThinking = enableThinking;
                return this;
            }

            /**
             * <p>The input modality.</p>
             * 
             * <strong>example:</strong>
             * <p>text</p>
             */
            public Builder inputModality(String inputModality) {
                this.inputModality = inputModality;
                return this;
            }

            /**
             * <p>The metering item.</p>
             * 
             * <strong>example:</strong>
             * <p>context_0-256k_input_token</p>
             */
            public Builder itemCode(String itemCode) {
                this.itemCode = itemCode;
                return this;
            }

            /**
             * <p>The metering type. Valid values: LANGUAGE, EMBEDDING, COUNT, MULTI, BATCH, ASR, TTS, and REQUEST.</p>
             * 
             * <strong>example:</strong>
             * <p>LANGUAGE</p>
             */
            public Builder meterKind(String meterKind) {
                this.meterKind = meterKind;
                return this;
            }

            /**
             * <p>The name of the model.</p>
             * 
             * <strong>example:</strong>
             * <p>qwen-plus</p>
             */
            public Builder modelName(String modelName) {
                this.modelName = modelName;
                return this;
            }

            /**
             * <p>The quantity.</p>
             * 
             * <strong>example:</strong>
             * <p>100</p>
             */
            public Builder quantity(Long quantity) {
                this.quantity = quantity;
                return this;
            }

            /**
             * <p>The range of input tokens.</p>
             * 
             * <strong>example:</strong>
             * <p>0&lt;Token≤256K</p>
             */
            public Builder tokenRange(String tokenRange) {
                this.tokenRange = tokenRange;
                return this;
            }

            /**
             * <p>The source of the tokens, such as input or output.</p>
             * 
             * <strong>example:</strong>
             * <p>input</p>
             */
            public Builder tokenSource(String tokenSource) {
                this.tokenSource = tokenSource;
                return this;
            }

            /**
             * <p>The number of tokens consumed.</p>
             * 
             * <strong>example:</strong>
             * <p>10000</p>
             */
            public Builder tokenUsed(Long tokenUsed) {
                this.tokenUsed = tokenUsed;
                return this;
            }

            public TokenDetails build() {
                return new TokenDetails(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetJobRunResponseBody} extends {@link TeaModel}
     *
     * <p>GetJobRunResponseBody</p>
     */
    public static class JobRun extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("codeType")
        private String codeType;

        @com.aliyun.core.annotation.NameInMap("configurationOverrides")
        private ConfigurationOverrides configurationOverrides;

        @com.aliyun.core.annotation.NameInMap("displayReleaseVersion")
        private String displayReleaseVersion;

        @com.aliyun.core.annotation.NameInMap("endTime")
        private Long endTime;

        @com.aliyun.core.annotation.NameInMap("environmentId")
        private String environmentId;

        @com.aliyun.core.annotation.NameInMap("executionTimeoutSeconds")
        private Integer executionTimeoutSeconds;

        @com.aliyun.core.annotation.NameInMap("firstReportTime")
        private Long firstReportTime;

        @com.aliyun.core.annotation.NameInMap("fusion")
        private Boolean fusion;

        @com.aliyun.core.annotation.NameInMap("jobDriver")
        private JobDriver jobDriver;

        @com.aliyun.core.annotation.NameInMap("jobRunId")
        private String jobRunId;

        @com.aliyun.core.annotation.NameInMap("log")
        private RunLog log;

        @com.aliyun.core.annotation.NameInMap("name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("notebookAccessUrl")
        private String notebookAccessUrl;

        @com.aliyun.core.annotation.NameInMap("priority")
        private String priority;

        @com.aliyun.core.annotation.NameInMap("releaseVersion")
        private String releaseVersion;

        @com.aliyun.core.annotation.NameInMap("resourceOwnerId")
        private String resourceOwnerId;

        @com.aliyun.core.annotation.NameInMap("resourceQueueId")
        private String resourceQueueId;

        @com.aliyun.core.annotation.NameInMap("resourceStartupDurationMs")
        private Long resourceStartupDurationMs;

        @com.aliyun.core.annotation.NameInMap("runDurationMs")
        private Long runDurationMs;

        @com.aliyun.core.annotation.NameInMap("state")
        private String state;

        @com.aliyun.core.annotation.NameInMap("stateChangeReason")
        private StateChangeReason stateChangeReason;

        @com.aliyun.core.annotation.NameInMap("submitTime")
        private Long submitTime;

        @com.aliyun.core.annotation.NameInMap("tags")
        private java.util.List<Tag> tags;

        @com.aliyun.core.annotation.NameInMap("tokenDetails")
        private java.util.List<TokenDetails> tokenDetails;

        @com.aliyun.core.annotation.NameInMap("totalTokens")
        private Long totalTokens;

        @com.aliyun.core.annotation.NameInMap("webUI")
        private String webUI;

        @com.aliyun.core.annotation.NameInMap("workspaceId")
        private String workspaceId;

        private JobRun(Builder builder) {
            this.codeType = builder.codeType;
            this.configurationOverrides = builder.configurationOverrides;
            this.displayReleaseVersion = builder.displayReleaseVersion;
            this.endTime = builder.endTime;
            this.environmentId = builder.environmentId;
            this.executionTimeoutSeconds = builder.executionTimeoutSeconds;
            this.firstReportTime = builder.firstReportTime;
            this.fusion = builder.fusion;
            this.jobDriver = builder.jobDriver;
            this.jobRunId = builder.jobRunId;
            this.log = builder.log;
            this.name = builder.name;
            this.notebookAccessUrl = builder.notebookAccessUrl;
            this.priority = builder.priority;
            this.releaseVersion = builder.releaseVersion;
            this.resourceOwnerId = builder.resourceOwnerId;
            this.resourceQueueId = builder.resourceQueueId;
            this.resourceStartupDurationMs = builder.resourceStartupDurationMs;
            this.runDurationMs = builder.runDurationMs;
            this.state = builder.state;
            this.stateChangeReason = builder.stateChangeReason;
            this.submitTime = builder.submitTime;
            this.tags = builder.tags;
            this.tokenDetails = builder.tokenDetails;
            this.totalTokens = builder.totalTokens;
            this.webUI = builder.webUI;
            this.workspaceId = builder.workspaceId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static JobRun create() {
            return builder().build();
        }

        /**
         * @return codeType
         */
        public String getCodeType() {
            return this.codeType;
        }

        /**
         * @return configurationOverrides
         */
        public ConfigurationOverrides getConfigurationOverrides() {
            return this.configurationOverrides;
        }

        /**
         * @return displayReleaseVersion
         */
        public String getDisplayReleaseVersion() {
            return this.displayReleaseVersion;
        }

        /**
         * @return endTime
         */
        public Long getEndTime() {
            return this.endTime;
        }

        /**
         * @return environmentId
         */
        public String getEnvironmentId() {
            return this.environmentId;
        }

        /**
         * @return executionTimeoutSeconds
         */
        public Integer getExecutionTimeoutSeconds() {
            return this.executionTimeoutSeconds;
        }

        /**
         * @return firstReportTime
         */
        public Long getFirstReportTime() {
            return this.firstReportTime;
        }

        /**
         * @return fusion
         */
        public Boolean getFusion() {
            return this.fusion;
        }

        /**
         * @return jobDriver
         */
        public JobDriver getJobDriver() {
            return this.jobDriver;
        }

        /**
         * @return jobRunId
         */
        public String getJobRunId() {
            return this.jobRunId;
        }

        /**
         * @return log
         */
        public RunLog getLog() {
            return this.log;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return notebookAccessUrl
         */
        public String getNotebookAccessUrl() {
            return this.notebookAccessUrl;
        }

        /**
         * @return priority
         */
        public String getPriority() {
            return this.priority;
        }

        /**
         * @return releaseVersion
         */
        public String getReleaseVersion() {
            return this.releaseVersion;
        }

        /**
         * @return resourceOwnerId
         */
        public String getResourceOwnerId() {
            return this.resourceOwnerId;
        }

        /**
         * @return resourceQueueId
         */
        public String getResourceQueueId() {
            return this.resourceQueueId;
        }

        /**
         * @return resourceStartupDurationMs
         */
        public Long getResourceStartupDurationMs() {
            return this.resourceStartupDurationMs;
        }

        /**
         * @return runDurationMs
         */
        public Long getRunDurationMs() {
            return this.runDurationMs;
        }

        /**
         * @return state
         */
        public String getState() {
            return this.state;
        }

        /**
         * @return stateChangeReason
         */
        public StateChangeReason getStateChangeReason() {
            return this.stateChangeReason;
        }

        /**
         * @return submitTime
         */
        public Long getSubmitTime() {
            return this.submitTime;
        }

        /**
         * @return tags
         */
        public java.util.List<Tag> getTags() {
            return this.tags;
        }

        /**
         * @return tokenDetails
         */
        public java.util.List<TokenDetails> getTokenDetails() {
            return this.tokenDetails;
        }

        /**
         * @return totalTokens
         */
        public Long getTotalTokens() {
            return this.totalTokens;
        }

        /**
         * @return webUI
         */
        public String getWebUI() {
            return this.webUI;
        }

        /**
         * @return workspaceId
         */
        public String getWorkspaceId() {
            return this.workspaceId;
        }

        public static final class Builder {
            private String codeType; 
            private ConfigurationOverrides configurationOverrides; 
            private String displayReleaseVersion; 
            private Long endTime; 
            private String environmentId; 
            private Integer executionTimeoutSeconds; 
            private Long firstReportTime; 
            private Boolean fusion; 
            private JobDriver jobDriver; 
            private String jobRunId; 
            private RunLog log; 
            private String name; 
            private String notebookAccessUrl; 
            private String priority; 
            private String releaseVersion; 
            private String resourceOwnerId; 
            private String resourceQueueId; 
            private Long resourceStartupDurationMs; 
            private Long runDurationMs; 
            private String state; 
            private StateChangeReason stateChangeReason; 
            private Long submitTime; 
            private java.util.List<Tag> tags; 
            private java.util.List<TokenDetails> tokenDetails; 
            private Long totalTokens; 
            private String webUI; 
            private String workspaceId; 

            private Builder() {
            } 

            private Builder(JobRun model) {
                this.codeType = model.codeType;
                this.configurationOverrides = model.configurationOverrides;
                this.displayReleaseVersion = model.displayReleaseVersion;
                this.endTime = model.endTime;
                this.environmentId = model.environmentId;
                this.executionTimeoutSeconds = model.executionTimeoutSeconds;
                this.firstReportTime = model.firstReportTime;
                this.fusion = model.fusion;
                this.jobDriver = model.jobDriver;
                this.jobRunId = model.jobRunId;
                this.log = model.log;
                this.name = model.name;
                this.notebookAccessUrl = model.notebookAccessUrl;
                this.priority = model.priority;
                this.releaseVersion = model.releaseVersion;
                this.resourceOwnerId = model.resourceOwnerId;
                this.resourceQueueId = model.resourceQueueId;
                this.resourceStartupDurationMs = model.resourceStartupDurationMs;
                this.runDurationMs = model.runDurationMs;
                this.state = model.state;
                this.stateChangeReason = model.stateChangeReason;
                this.submitTime = model.submitTime;
                this.tags = model.tags;
                this.tokenDetails = model.tokenDetails;
                this.totalTokens = model.totalTokens;
                this.webUI = model.webUI;
                this.workspaceId = model.workspaceId;
            } 

            /**
             * <p>The code type of the job run. Valid values:</p>
             * <ul>
             * <li><p>SQL</p>
             * </li>
             * <li><p>JAR</p>
             * </li>
             * <li><p>PYTHON</p>
             * </li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>SQL</p>
             */
            public Builder codeType(String codeType) {
                this.codeType = codeType;
                return this;
            }

            /**
             * <p>The configuration overrides for the Spark job.</p>
             */
            public Builder configurationOverrides(ConfigurationOverrides configurationOverrides) {
                this.configurationOverrides = configurationOverrides;
                return this;
            }

            /**
             * <p>The version actually displayed in the console.</p>
             * 
             * <strong>example:</strong>
             * <p>esr-4.0.0 (Spark 3.5.2, Scala 2.12)</p>
             */
            public Builder displayReleaseVersion(String displayReleaseVersion) {
                this.displayReleaseVersion = displayReleaseVersion;
                return this;
            }

            /**
             * <p>The end time of the job run. The value is a UNIX timestamp in milliseconds.</p>
             * 
             * <strong>example:</strong>
             * <p>1684122914000</p>
             */
            public Builder endTime(Long endTime) {
                this.endTime = endTime;
                return this;
            }

            /**
             * <p>The environment ID.</p>
             * 
             * <strong>example:</strong>
             * <p>env-cpv569tlhtgndjl8****</p>
             */
            public Builder environmentId(String environmentId) {
                this.environmentId = environmentId;
                return this;
            }

            /**
             * <p>The execution timeout period.</p>
             * 
             * <strong>example:</strong>
             * <p>3600</p>
             */
            public Builder executionTimeoutSeconds(Integer executionTimeoutSeconds) {
                this.executionTimeoutSeconds = executionTimeoutSeconds;
                return this;
            }

            /**
             * <p>The timestamp in milliseconds when the resources are ready, which is the first report time. If the first report time is empty, the job report time is used. If both are empty, null is returned.</p>
             * 
             * <strong>example:</strong>
             * <p>1684119314000</p>
             */
            public Builder firstReportTime(Long firstReportTime) {
                this.firstReportTime = firstReportTime;
                return this;
            }

            /**
             * <p>Specifies whether Fusion engine acceleration is enabled.</p>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder fusion(Boolean fusion) {
                this.fusion = fusion;
                return this;
            }

            /**
             * <p>The information about the Spark driver.</p>
             */
            public Builder jobDriver(JobDriver jobDriver) {
                this.jobDriver = jobDriver;
                return this;
            }

            /**
             * <p>The job run ID.</p>
             * 
             * <strong>example:</strong>
             * <p>jr-93d98d2f7061****</p>
             */
            public Builder jobRunId(String jobRunId) {
                this.jobRunId = jobRunId;
                return this;
            }

            /**
             * <p>The path to the execution log.</p>
             */
            public Builder log(RunLog log) {
                this.log = log;
                return this;
            }

            /**
             * <p>The name of the job run.</p>
             * 
             * <strong>example:</strong>
             * <p>jobName</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The download URL of the notebook file. This parameter is returned only when the job type is NOTEBOOK.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="http://workflow-ide-cn-hangzhou.oss-cn-hangzhou.aliyuncs.com/spark-notebook-output/w-xxxxxxxxx/xxxxxxx">http://workflow-ide-cn-hangzhou.oss-cn-hangzhou.aliyuncs.com/spark-notebook-output/w-xxxxxxxxx/xxxxxxx</a></p>
             */
            public Builder notebookAccessUrl(String notebookAccessUrl) {
                this.notebookAccessUrl = notebookAccessUrl;
                return this;
            }

            /**
             * <p>The priority of the job run.</p>
             * 
             * <strong>example:</strong>
             * <p>5</p>
             */
            public Builder priority(String priority) {
                this.priority = priority;
                return this;
            }

            /**
             * <p>The Spark DPI engine version used to run the job.</p>
             * 
             * <strong>example:</strong>
             * <p>esr-3.3.1</p>
             */
            public Builder releaseVersion(String releaseVersion) {
                this.releaseVersion = releaseVersion;
                return this;
            }

            /**
             * <p>The UID of the user who created the job run.</p>
             * 
             * <strong>example:</strong>
             * <p>150978934701****</p>
             */
            public Builder resourceOwnerId(String resourceOwnerId) {
                this.resourceOwnerId = resourceOwnerId;
                return this;
            }

            /**
             * <p>The name of the queue used to run the job.</p>
             * 
             * <strong>example:</strong>
             * <p>root_queue</p>
             */
            public Builder resourceQueueId(String resourceQueueId) {
                this.resourceQueueId = resourceQueueId;
                return this;
            }

            /**
             * <p>The resource startup duration in milliseconds, which is calculated by subtracting the first submission time from the resource ready time. If the first submission time or the resource ready time is missing, or if the calculation result is negative, null is returned instead of 0.</p>
             * 
             * <strong>example:</strong>
             * <p>60000</p>
             */
            public Builder resourceStartupDurationMs(Long resourceStartupDurationMs) {
                this.resourceStartupDurationMs = resourceStartupDurationMs;
                return this;
            }

            /**
             * <p>The job run duration in milliseconds, which is calculated by subtracting the resource ready time from the job end time. If the job is not ended, the current time is used. If the resource ready time is missing or the calculation result is negative, null is returned instead of 0.</p>
             * 
             * <strong>example:</strong>
             * <p>120000</p>
             */
            public Builder runDurationMs(Long runDurationMs) {
                this.runDurationMs = runDurationMs;
                return this;
            }

            /**
             * <p>The state of the job run.</p>
             * 
             * <strong>example:</strong>
             * <p>Running</p>
             */
            public Builder state(String state) {
                this.state = state;
                return this;
            }

            /**
             * <p>The reason for the state change.</p>
             */
            public Builder stateChangeReason(StateChangeReason stateChangeReason) {
                this.stateChangeReason = stateChangeReason;
                return this;
            }

            /**
             * <p>The submission time of the job run. The value is a UNIX timestamp in milliseconds.</p>
             * 
             * <strong>example:</strong>
             * <p>1684119314000</p>
             */
            public Builder submitTime(Long submitTime) {
                this.submitTime = submitTime;
                return this;
            }

            /**
             * <p>The list of tags.</p>
             */
            public Builder tags(java.util.List<Tag> tags) {
                this.tags = tags;
                return this;
            }

            /**
             * <p>The details of the tokens consumed.</p>
             */
            public Builder tokenDetails(java.util.List<TokenDetails> tokenDetails) {
                this.tokenDetails = tokenDetails;
                return this;
            }

            /**
             * <p>The total number of tokens consumed.</p>
             * 
             * <strong>example:</strong>
             * <p>10000</p>
             */
            public Builder totalTokens(Long totalTokens) {
                this.totalTokens = totalTokens;
                return this;
            }

            /**
             * <p>The Web UI of the job run.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="http://spark-ui">http://spark-ui</a></p>
             */
            public Builder webUI(String webUI) {
                this.webUI = webUI;
                return this;
            }

            /**
             * <p>The workspace ID.</p>
             * 
             * <strong>example:</strong>
             * <p>w-d2d82aa09155****</p>
             */
            public Builder workspaceId(String workspaceId) {
                this.workspaceId = workspaceId;
                return this;
            }

            public JobRun build() {
                return new JobRun(this);
            } 

        } 

    }
}
