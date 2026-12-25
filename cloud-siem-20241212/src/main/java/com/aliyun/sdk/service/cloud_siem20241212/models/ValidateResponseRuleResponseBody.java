// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.cloud_siem20241212.models;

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
 * {@link ValidateResponseRuleResponseBody} extends {@link TeaModel}
 *
 * <p>ValidateResponseRuleResponseBody</p>
 */
public class ValidateResponseRuleResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Data")
    private Data data;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private ValidateResponseRuleResponseBody(Builder builder) {
        this.data = builder.data;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ValidateResponseRuleResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return data
     */
    public Data getData() {
        return this.data;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    public static final class Builder {
        private Data data; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(ValidateResponseRuleResponseBody model) {
            this.data = model.data;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The simulation statistics and individual results.</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>00000000-0000-4000-8000-000000000001</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public ValidateResponseRuleResponseBody build() {
            return new ValidateResponseRuleResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ValidateResponseRuleResponseBody} extends {@link TeaModel}
     *
     * <p>ValidateResponseRuleResponseBody</p>
     */
    public static class ConditionResults extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Path")
        private String path;

        @com.aliyun.core.annotation.NameInMap("ReasonCode")
        private String reasonCode;

        @com.aliyun.core.annotation.NameInMap("Result")
        private String result;

        private ConditionResults(Builder builder) {
            this.path = builder.path;
            this.reasonCode = builder.reasonCode;
            this.result = builder.result;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ConditionResults create() {
            return builder().build();
        }

        /**
         * @return path
         */
        public String getPath() {
            return this.path;
        }

        /**
         * @return reasonCode
         */
        public String getReasonCode() {
            return this.reasonCode;
        }

        /**
         * @return result
         */
        public String getResult() {
            return this.result;
        }

        public static final class Builder {
            private String path; 
            private String reasonCode; 
            private String result; 

            private Builder() {
            } 

            private Builder(ConditionResults model) {
                this.path = model.path;
                this.reasonCode = model.reasonCode;
                this.result = model.result;
            } 

            /**
             * <p>The path of the condition in the expression. The array index starts from 0.</p>
             * 
             * <strong>example:</strong>
             * <p>$.conditions[0]</p>
             */
            public Builder path(String path) {
                this.path = path;
                return this;
            }

            /**
             * <p>The reason code for the condition evaluation.</p>
             * <ul>
             * <li><strong>BACKEND_CONDITION_EVALUATED</strong>: The evaluation is completed.</li>
             * <li><strong>ENGINE_SHORT_CIRCUIT_OR_INPUT_UNAVAILABLE</strong>: Logic short-circuit or input unavailable.</li>
             * <li><strong>CONDITION_EVALUATION_UNAVAILABLE</strong>: The condition cannot be evaluated.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>BACKEND_CONDITION_EVALUATED</p>
             */
            public Builder reasonCode(String reasonCode) {
                this.reasonCode = reasonCode;
                return this;
            }

            /**
             * <p>The condition evaluation result.</p>
             * <ul>
             * <li><strong>TRUE</strong>: The condition is met.</li>
             * <li><strong>FALSE</strong>: The condition is not met.</li>
             * <li><strong>NOT_EVALUATED</strong>: Not evaluated.</li>
             * <li><strong>UNKNOWN</strong>: Unknown.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>TRUE</p>
             */
            public Builder result(String result) {
                this.result = result;
                return this;
            }

            public ConditionResults build() {
                return new ConditionResults(this);
            } 

        } 

    }
    /**
     * 
     * {@link ValidateResponseRuleResponseBody} extends {@link TeaModel}
     *
     * <p>ValidateResponseRuleResponseBody</p>
     */
    public static class Results extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ConditionResults")
        private java.util.List<ConditionResults> conditionResults;

        @com.aliyun.core.annotation.NameInMap("Eligibility")
        private String eligibility;

        @com.aliyun.core.annotation.NameInMap("IntendedActions")
        private java.util.List<String> intendedActions;

        @com.aliyun.core.annotation.NameInMap("ReasonCode")
        private String reasonCode;

        @com.aliyun.core.annotation.NameInMap("Result")
        private String result;

        @com.aliyun.core.annotation.NameInMap("SampleIndex")
        private Long sampleIndex;

        @com.aliyun.core.annotation.NameInMap("SourceIndex")
        private Long sourceIndex;

        private Results(Builder builder) {
            this.conditionResults = builder.conditionResults;
            this.eligibility = builder.eligibility;
            this.intendedActions = builder.intendedActions;
            this.reasonCode = builder.reasonCode;
            this.result = builder.result;
            this.sampleIndex = builder.sampleIndex;
            this.sourceIndex = builder.sourceIndex;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Results create() {
            return builder().build();
        }

        /**
         * @return conditionResults
         */
        public java.util.List<ConditionResults> getConditionResults() {
            return this.conditionResults;
        }

        /**
         * @return eligibility
         */
        public String getEligibility() {
            return this.eligibility;
        }

        /**
         * @return intendedActions
         */
        public java.util.List<String> getIntendedActions() {
            return this.intendedActions;
        }

        /**
         * @return reasonCode
         */
        public String getReasonCode() {
            return this.reasonCode;
        }

        /**
         * @return result
         */
        public String getResult() {
            return this.result;
        }

        /**
         * @return sampleIndex
         */
        public Long getSampleIndex() {
            return this.sampleIndex;
        }

        /**
         * @return sourceIndex
         */
        public Long getSourceIndex() {
            return this.sourceIndex;
        }

        public static final class Builder {
            private java.util.List<ConditionResults> conditionResults; 
            private String eligibility; 
            private java.util.List<String> intendedActions; 
            private String reasonCode; 
            private String result; 
            private Long sampleIndex; 
            private Long sourceIndex; 

            private Builder() {
            } 

            private Builder(Results model) {
                this.conditionResults = model.conditionResults;
                this.eligibility = model.eligibility;
                this.intendedActions = model.intendedActions;
                this.reasonCode = model.reasonCode;
                this.result = model.result;
                this.sampleIndex = model.sampleIndex;
                this.sourceIndex = model.sourceIndex;
            } 

            /**
             * <p>The evaluation results of each condition.</p>
             */
            public Builder conditionResults(java.util.List<ConditionResults> conditionResults) {
                this.conditionResults = conditionResults;
                return this;
            }

            /**
             * <p>The evaluation result of the action execution condition.</p>
             * <ul>
             * <li><strong>DRAFT_NOT_SAVED</strong>: The rule is not saved.</li>
             * <li><strong>RULE_DISABLED</strong>: The rule is disabled.</li>
             * <li><strong>WATCH_ONLY</strong>: The rule is in the monitor pattern.</li>
             * <li><strong>EXECUTION_NOT_VERIFIED</strong>: Matched, but the action execution is not authenticated.</li>
             * <li><strong>CONDITION_NOT_MATCHED</strong>: The condition is not matched.</li>
             * <li><strong>CONDITION_UNKNOWN</strong>: It cannot be determined whether the condition is met.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>DRAFT_NOT_SAVED</p>
             */
            public Builder eligibility(String eligibility) {
                this.eligibility = eligibility;
                return this;
            }

            /**
             * <p>The list of action types configured in the rule. This parameter may also be returned when the rule is not matched.</p>
             */
            public Builder intendedActions(java.util.List<String> intendedActions) {
                this.intendedActions = intendedActions;
                return this;
            }

            /**
             * <p>The reason code for the simulation.</p>
             * <ul>
             * <li><strong>BACKEND_CONDITION_EVALUATED</strong>: The condition evaluation is completed.</li>
             * <li><strong>ACTION_COMPATIBILITY_NOT_EVALUATED</strong>: The action type is missing.</li>
             * <li><strong>REGEXP_RUNTIME_NOT_BOUNDED</strong>: The regular expression is not executed during simulation.</li>
             * <li><strong>UPDATE_TRIGGER_CONTEXT_UNAVAILABLE</strong>: The event update context is missing.</li>
             * <li><strong>MISSING_NORMALIZED_INPUT</strong>: The sample is missing required fields.</li>
             * <li><strong>ENGINE_RESULT_UNKNOWN</strong>: The engine cannot determine the result.</li>
             * <li><strong>EVALUATION_FAILED</strong>: The evaluation failed.</li>
             * <li><strong>SOURCE_UNAVAILABLE</strong>: The source is unavailable.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>BACKEND_CONDITION_EVALUATED</p>
             */
            public Builder reasonCode(String reasonCode) {
                this.reasonCode = reasonCode;
                return this;
            }

            /**
             * <p>The simulation result.</p>
             * <ul>
             * <li><strong>MATCHED</strong>: Matched.</li>
             * <li><strong>NOT_MATCHED</strong>: Not matched.</li>
             * <li><strong>UNKNOWN</strong>: Unknown.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>MATCHED</p>
             */
            public Builder result(String result) {
                this.result = result;
                return this;
            }

            /**
             * <p>The sample index, starting from 0. The value is -1 when the source has no available samples.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder sampleIndex(Long sampleIndex) {
                this.sampleIndex = sampleIndex;
                return this;
            }

            /**
             * <p>The source index in Sources, starting from 0. This parameter is returned only when you simulate by source ID.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder sourceIndex(Long sourceIndex) {
                this.sourceIndex = sourceIndex;
                return this;
            }

            public Results build() {
                return new Results(this);
            } 

        } 

    }
    /**
     * 
     * {@link ValidateResponseRuleResponseBody} extends {@link TeaModel}
     *
     * <p>ValidateResponseRuleResponseBody</p>
     */
    public static class Sources extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ReasonCode")
        private String reasonCode;

        @com.aliyun.core.annotation.NameInMap("RecordCount")
        private Long recordCount;

        @com.aliyun.core.annotation.NameInMap("SourceId")
        private String sourceId;

        @com.aliyun.core.annotation.NameInMap("Status")
        private String status;

        private Sources(Builder builder) {
            this.reasonCode = builder.reasonCode;
            this.recordCount = builder.recordCount;
            this.sourceId = builder.sourceId;
            this.status = builder.status;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Sources create() {
            return builder().build();
        }

        /**
         * @return reasonCode
         */
        public String getReasonCode() {
            return this.reasonCode;
        }

        /**
         * @return recordCount
         */
        public Long getRecordCount() {
            return this.recordCount;
        }

        /**
         * @return sourceId
         */
        public String getSourceId() {
            return this.sourceId;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        public static final class Builder {
            private String reasonCode; 
            private Long recordCount; 
            private String sourceId; 
            private String status; 

            private Builder() {
            } 

            private Builder(Sources model) {
                this.reasonCode = model.reasonCode;
                this.recordCount = model.recordCount;
                this.sourceId = model.sourceId;
                this.status = model.status;
            } 

            /**
             * <p>The reason code for sample retrieval.</p>
             * <ul>
             * <li><strong>PRODUCTION_INPUT_PREPARATION</strong>: Prepares samples in the same way as during rule execution.</li>
             * <li><strong>BOUNDED_SAMPLE_LIMIT</strong>: The maximum number of samples is reached.</li>
             * <li><strong>SOURCE_UNAVAILABLE</strong>: The source is unavailable.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>PRODUCTION_INPUT_PREPARATION</p>
             */
            public Builder reasonCode(String reasonCode) {
                this.reasonCode = reasonCode;
                return this;
            }

            /**
             * <p>The number of samples provided by the source.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder recordCount(Long recordCount) {
                this.recordCount = recordCount;
                return this;
            }

            /**
             * <p>The alert ID or event ID.</p>
             * 
             * <strong>example:</strong>
             * <p>siem_0123456789abcdef0123456789abcdef</p>
             */
            public Builder sourceId(String sourceId) {
                this.sourceId = sourceId;
                return this;
            }

            /**
             * <p>The availability status of the sample.</p>
             * <ul>
             * <li><strong>AVAILABLE</strong>: Available.</li>
             * <li><strong>PARTIAL</strong>: Partially available.</li>
             * <li><strong>UNAVAILABLE</strong>: Unavailable.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>AVAILABLE</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            public Sources build() {
                return new Sources(this);
            } 

        } 

    }
    /**
     * 
     * {@link ValidateResponseRuleResponseBody} extends {@link TeaModel}
     *
     * <p>ValidateResponseRuleResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("BaseContentHash")
        private String baseContentHash;

        @com.aliyun.core.annotation.NameInMap("CapturedAt")
        private Long capturedAt;

        @com.aliyun.core.annotation.NameInMap("ContentHash")
        private String contentHash;

        @com.aliyun.core.annotation.NameInMap("Coverage")
        private String coverage;

        @com.aliyun.core.annotation.NameInMap("Engine")
        private String engine;

        @com.aliyun.core.annotation.NameInMap("HasMore")
        private Boolean hasMore;

        @com.aliyun.core.annotation.NameInMap("InputNormalizationMode")
        private String inputNormalizationMode;

        @com.aliyun.core.annotation.NameInMap("Kind")
        private String kind;

        @com.aliyun.core.annotation.NameInMap("MatchedCount")
        private Long matchedCount;

        @com.aliyun.core.annotation.NameInMap("NotMatchedCount")
        private Long notMatchedCount;

        @com.aliyun.core.annotation.NameInMap("Results")
        private java.util.List<Results> results;

        @com.aliyun.core.annotation.NameInMap("RuleId")
        private String ruleId;

        @com.aliyun.core.annotation.NameInMap("SampleCount")
        private Long sampleCount;

        @com.aliyun.core.annotation.NameInMap("Samples")
        private java.util.List<?> samples;

        @com.aliyun.core.annotation.NameInMap("SourceState")
        private String sourceState;

        @com.aliyun.core.annotation.NameInMap("Sources")
        private java.util.List<Sources> sources;

        @com.aliyun.core.annotation.NameInMap("UnknownCount")
        private Long unknownCount;

        private Data(Builder builder) {
            this.baseContentHash = builder.baseContentHash;
            this.capturedAt = builder.capturedAt;
            this.contentHash = builder.contentHash;
            this.coverage = builder.coverage;
            this.engine = builder.engine;
            this.hasMore = builder.hasMore;
            this.inputNormalizationMode = builder.inputNormalizationMode;
            this.kind = builder.kind;
            this.matchedCount = builder.matchedCount;
            this.notMatchedCount = builder.notMatchedCount;
            this.results = builder.results;
            this.ruleId = builder.ruleId;
            this.sampleCount = builder.sampleCount;
            this.samples = builder.samples;
            this.sourceState = builder.sourceState;
            this.sources = builder.sources;
            this.unknownCount = builder.unknownCount;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return baseContentHash
         */
        public String getBaseContentHash() {
            return this.baseContentHash;
        }

        /**
         * @return capturedAt
         */
        public Long getCapturedAt() {
            return this.capturedAt;
        }

        /**
         * @return contentHash
         */
        public String getContentHash() {
            return this.contentHash;
        }

        /**
         * @return coverage
         */
        public String getCoverage() {
            return this.coverage;
        }

        /**
         * @return engine
         */
        public String getEngine() {
            return this.engine;
        }

        /**
         * @return hasMore
         */
        public Boolean getHasMore() {
            return this.hasMore;
        }

        /**
         * @return inputNormalizationMode
         */
        public String getInputNormalizationMode() {
            return this.inputNormalizationMode;
        }

        /**
         * @return kind
         */
        public String getKind() {
            return this.kind;
        }

        /**
         * @return matchedCount
         */
        public Long getMatchedCount() {
            return this.matchedCount;
        }

        /**
         * @return notMatchedCount
         */
        public Long getNotMatchedCount() {
            return this.notMatchedCount;
        }

        /**
         * @return results
         */
        public java.util.List<Results> getResults() {
            return this.results;
        }

        /**
         * @return ruleId
         */
        public String getRuleId() {
            return this.ruleId;
        }

        /**
         * @return sampleCount
         */
        public Long getSampleCount() {
            return this.sampleCount;
        }

        /**
         * @return samples
         */
        public java.util.List<?> getSamples() {
            return this.samples;
        }

        /**
         * @return sourceState
         */
        public String getSourceState() {
            return this.sourceState;
        }

        /**
         * @return sources
         */
        public java.util.List<Sources> getSources() {
            return this.sources;
        }

        /**
         * @return unknownCount
         */
        public Long getUnknownCount() {
            return this.unknownCount;
        }

        public static final class Builder {
            private String baseContentHash; 
            private Long capturedAt; 
            private String contentHash; 
            private String coverage; 
            private String engine; 
            private Boolean hasMore; 
            private String inputNormalizationMode; 
            private String kind; 
            private Long matchedCount; 
            private Long notMatchedCount; 
            private java.util.List<Results> results; 
            private String ruleId; 
            private Long sampleCount; 
            private java.util.List<?> samples; 
            private String sourceState; 
            private java.util.List<Sources> sources; 
            private Long unknownCount; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.baseContentHash = model.baseContentHash;
                this.capturedAt = model.capturedAt;
                this.contentHash = model.contentHash;
                this.coverage = model.coverage;
                this.engine = model.engine;
                this.hasMore = model.hasMore;
                this.inputNormalizationMode = model.inputNormalizationMode;
                this.kind = model.kind;
                this.matchedCount = model.matchedCount;
                this.notMatchedCount = model.notMatchedCount;
                this.results = model.results;
                this.ruleId = model.ruleId;
                this.sampleCount = model.sampleCount;
                this.samples = model.samples;
                this.sourceState = model.sourceState;
                this.sources = model.sources;
                this.unknownCount = model.unknownCount;
            } 

            /**
             * <p>The hash of the rule configuration before temporary adjustments. This parameter can be empty when you simulate a new rule.</p>
             * 
             * <strong>example:</strong>
             * <p>67cccd8f5393d70e534061284e053768da9fd87b8d4cd8797a518695e449096f</p>
             */
            public Builder baseContentHash(String baseContentHash) {
                this.baseContentHash = baseContentHash;
                return this;
            }

            /**
             * <p>The time when the source snapshot is read. The value is a UNIX timestamp in milliseconds.</p>
             * 
             * <strong>example:</strong>
             * <p>1767225600000</p>
             */
            public Builder capturedAt(Long capturedAt) {
                this.capturedAt = capturedAt;
                return this;
            }

            /**
             * <p>The hash of the rule configuration used in this simulation.</p>
             * 
             * <strong>example:</strong>
             * <p>79d1105872aee994c65b5a14498ce0d3888f8d5bd038ceac253788aa7413ec65</p>
             */
            public Builder contentHash(String contentHash) {
                this.contentHash = contentHash;
                return this;
            }

            /**
             * <p>The simulation coverage.</p>
             * <ul>
             * <li><strong>COMPLETE_SELECTED_INPUT</strong>: All selected inputs are covered.</li>
             * <li><strong>PARTIAL</strong>: Only some inputs are covered.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>COMPLETE_SELECTED_INPUT</p>
             */
            public Builder coverage(String coverage) {
                this.coverage = coverage;
                return this;
            }

            /**
             * <p>The simulation engine. backend indicates the server-side rule engine.</p>
             * 
             * <strong>example:</strong>
             * <p>backend</p>
             */
            public Builder engine(String engine) {
                this.engine = engine;
                return this;
            }

            /**
             * <p>Specifies whether any samples are excluded from the simulation due to quantity limits.</p>
             * <ul>
             * <li><strong>true</strong>: Yes.</li>
             * <li><strong>false</strong>: No.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder hasMore(Boolean hasMore) {
                this.hasMore = hasMore;
                return this;
            }

            /**
             * <p>The sample field parsing mode.</p>
             * <ul>
             * <li><strong>PRESERVE_EXPLICIT_KEYS</strong>: Retains the original field names.</li>
             * <li><strong>LEGACY_JSONPATH</strong>: Parses fields by using JSONPath.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>PRESERVE_EXPLICIT_KEYS</p>
             */
            public Builder inputNormalizationMode(String inputNormalizationMode) {
                this.inputNormalizationMode = inputNormalizationMode;
                return this;
            }

            /**
             * <p>The result type. The value is fixed as SIMULATION, which indicates simulation.</p>
             * 
             * <strong>example:</strong>
             * <p>SIMULATION</p>
             */
            public Builder kind(String kind) {
                this.kind = kind;
                return this;
            }

            /**
             * <p>The number of matched samples.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder matchedCount(Long matchedCount) {
                this.matchedCount = matchedCount;
                return this;
            }

            /**
             * <p>The number of unmatched samples.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder notMatchedCount(Long notMatchedCount) {
                this.notMatchedCount = notMatchedCount;
                return this;
            }

            /**
             * <p>The individual simulation results. An UNKNOWN record is also returned for sources without available samples.</p>
             */
            public Builder results(java.util.List<Results> results) {
                this.results = results;
                return this;
            }

            /**
             * <p>The ID of the saved rule. This parameter can be empty when you simulate a new rule.</p>
             * 
             * <strong>example:</strong>
             * <p>100001</p>
             */
            public Builder ruleId(String ruleId) {
                this.ruleId = ruleId;
                return this;
            }

            /**
             * <p>The number of samples involved in the simulation.</p>
             * 
             * <strong>example:</strong>
             * <p>2</p>
             */
            public Builder sampleCount(Long sampleCount) {
                this.sampleCount = sampleCount;
                return this;
            }

            /**
             * <p>The list of normalized samples. This parameter is returned only when ReturnSamples is set to true.</p>
             */
            public Builder samples(java.util.List<?> samples) {
                this.samples = samples;
                return this;
            }

            /**
             * <p>The sample source.</p>
             * <ul>
             * <li><strong>CALLER_NORMALIZED_INPUT</strong>: Normalized samples passed by the caller.</li>
             * <li><strong>CURRENT_STORED_SNAPSHOT</strong>: Current snapshot read by source ID.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>CALLER_NORMALIZED_INPUT</p>
             */
            public Builder sourceState(String sourceState) {
                this.sourceState = sourceState;
                return this;
            }

            /**
             * <p>The list of results for retrieving samples by source ID.</p>
             */
            public Builder sources(java.util.List<Sources> sources) {
                this.sources = sources;
                return this;
            }

            /**
             * <p>The number of results that cannot be determined, including sources that failed to provide samples.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder unknownCount(Long unknownCount) {
                this.unknownCount = unknownCount;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
