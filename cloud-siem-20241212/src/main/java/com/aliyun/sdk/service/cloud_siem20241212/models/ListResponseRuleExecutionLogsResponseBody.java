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
 * {@link ListResponseRuleExecutionLogsResponseBody} extends {@link TeaModel}
 *
 * <p>ListResponseRuleExecutionLogsResponseBody</p>
 */
public class ListResponseRuleExecutionLogsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("MaxResults")
    private Integer maxResults;

    @com.aliyun.core.annotation.NameInMap("NextToken")
    private String nextToken;

    @com.aliyun.core.annotation.NameInMap("PageNumber")
    private Integer pageNumber;

    @com.aliyun.core.annotation.NameInMap("PageSize")
    private Integer pageSize;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("ResponseRuleExecutionLogs")
    private java.util.List<ResponseRuleExecutionLogs> responseRuleExecutionLogs;

    @com.aliyun.core.annotation.NameInMap("Summary")
    private Summary summary;

    @com.aliyun.core.annotation.NameInMap("TotalCount")
    private Long totalCount;

    private ListResponseRuleExecutionLogsResponseBody(Builder builder) {
        this.maxResults = builder.maxResults;
        this.nextToken = builder.nextToken;
        this.pageNumber = builder.pageNumber;
        this.pageSize = builder.pageSize;
        this.requestId = builder.requestId;
        this.responseRuleExecutionLogs = builder.responseRuleExecutionLogs;
        this.summary = builder.summary;
        this.totalCount = builder.totalCount;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListResponseRuleExecutionLogsResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return maxResults
     */
    public Integer getMaxResults() {
        return this.maxResults;
    }

    /**
     * @return nextToken
     */
    public String getNextToken() {
        return this.nextToken;
    }

    /**
     * @return pageNumber
     */
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    /**
     * @return pageSize
     */
    public Integer getPageSize() {
        return this.pageSize;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return responseRuleExecutionLogs
     */
    public java.util.List<ResponseRuleExecutionLogs> getResponseRuleExecutionLogs() {
        return this.responseRuleExecutionLogs;
    }

    /**
     * @return summary
     */
    public Summary getSummary() {
        return this.summary;
    }

    /**
     * @return totalCount
     */
    public Long getTotalCount() {
        return this.totalCount;
    }

    public static final class Builder {
        private Integer maxResults; 
        private String nextToken; 
        private Integer pageNumber; 
        private Integer pageSize; 
        private String requestId; 
        private java.util.List<ResponseRuleExecutionLogs> responseRuleExecutionLogs; 
        private Summary summary; 
        private Long totalCount; 

        private Builder() {
        } 

        private Builder(ListResponseRuleExecutionLogsResponseBody model) {
            this.maxResults = model.maxResults;
            this.nextToken = model.nextToken;
            this.pageNumber = model.pageNumber;
            this.pageSize = model.pageSize;
            this.requestId = model.requestId;
            this.responseRuleExecutionLogs = model.responseRuleExecutionLogs;
            this.summary = model.summary;
            this.totalCount = model.totalCount;
        } 

        /**
         * <p>A compatibility field. The number of entries per page is subject to PageSize.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder maxResults(Integer maxResults) {
            this.maxResults = maxResults;
            return this;
        }

        /**
         * <p>A compatibility field. Use PageNumber to turn pages.</p>
         * 
         * <strong>example:</strong>
         * <p>AAAAAUqc****</p>
         */
        public Builder nextToken(String nextToken) {
            this.nextToken = nextToken;
            return this;
        }

        /**
         * <p>The current page number, starting from 1.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder pageNumber(Integer pageNumber) {
            this.pageNumber = pageNumber;
            return this;
        }

        /**
         * <p>The maximum number of entries returned per page.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder pageSize(Integer pageSize) {
            this.pageSize = pageSize;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>00000000-0000-4000-8000-000000000002</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The execution logs on the current page.</p>
         */
        public Builder responseRuleExecutionLogs(java.util.List<ResponseRuleExecutionLogs> responseRuleExecutionLogs) {
            this.responseRuleExecutionLogs = responseRuleExecutionLogs;
            return this;
        }

        /**
         * <p>The statistics of all entries that meet the query conditions, including all pages.</p>
         */
        public Builder summary(Summary summary) {
            this.summary = summary;
            return this;
        }

        /**
         * <p>The total number of entries that meet the query conditions.</p>
         * 
         * <strong>example:</strong>
         * <p>5</p>
         */
        public Builder totalCount(Long totalCount) {
            this.totalCount = totalCount;
            return this;
        }

        public ListResponseRuleExecutionLogsResponseBody build() {
            return new ListResponseRuleExecutionLogsResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListResponseRuleExecutionLogsResponseBody} extends {@link TeaModel}
     *
     * <p>ListResponseRuleExecutionLogsResponseBody</p>
     */
    public static class ConditionResults extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Actual")
        private Object actual;

        @com.aliyun.core.annotation.NameInMap("Expected")
        private Object expected;

        @com.aliyun.core.annotation.NameInMap("InputIndex")
        private Integer inputIndex;

        @com.aliyun.core.annotation.NameInMap("ItemId")
        private Integer itemId;

        @com.aliyun.core.annotation.NameInMap("Key")
        private String key;

        @com.aliyun.core.annotation.NameInMap("Operator")
        private String operator;

        @com.aliyun.core.annotation.NameInMap("Redacted")
        private Boolean redacted;

        @com.aliyun.core.annotation.NameInMap("Result")
        private String result;

        @com.aliyun.core.annotation.NameInMap("Truncated")
        private Boolean truncated;

        @com.aliyun.core.annotation.NameInMap("ValueStage")
        private String valueStage;

        private ConditionResults(Builder builder) {
            this.actual = builder.actual;
            this.expected = builder.expected;
            this.inputIndex = builder.inputIndex;
            this.itemId = builder.itemId;
            this.key = builder.key;
            this.operator = builder.operator;
            this.redacted = builder.redacted;
            this.result = builder.result;
            this.truncated = builder.truncated;
            this.valueStage = builder.valueStage;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ConditionResults create() {
            return builder().build();
        }

        /**
         * @return actual
         */
        public Object getActual() {
            return this.actual;
        }

        /**
         * @return expected
         */
        public Object getExpected() {
            return this.expected;
        }

        /**
         * @return inputIndex
         */
        public Integer getInputIndex() {
            return this.inputIndex;
        }

        /**
         * @return itemId
         */
        public Integer getItemId() {
            return this.itemId;
        }

        /**
         * @return key
         */
        public String getKey() {
            return this.key;
        }

        /**
         * @return operator
         */
        public String getOperator() {
            return this.operator;
        }

        /**
         * @return redacted
         */
        public Boolean getRedacted() {
            return this.redacted;
        }

        /**
         * @return result
         */
        public String getResult() {
            return this.result;
        }

        /**
         * @return truncated
         */
        public Boolean getTruncated() {
            return this.truncated;
        }

        /**
         * @return valueStage
         */
        public String getValueStage() {
            return this.valueStage;
        }

        public static final class Builder {
            private Object actual; 
            private Object expected; 
            private Integer inputIndex; 
            private Integer itemId; 
            private String key; 
            private String operator; 
            private Boolean redacted; 
            private String result; 
            private Boolean truncated; 
            private String valueStage; 

            private Builder() {
            } 

            private Builder(ConditionResults model) {
                this.actual = model.actual;
                this.expected = model.expected;
                this.inputIndex = model.inputIndex;
                this.itemId = model.itemId;
                this.key = model.key;
                this.operator = model.operator;
                this.redacted = model.redacted;
                this.result = model.result;
                this.truncated = model.truncated;
                this.valueStage = model.valueStage;
            } 

            /**
             * <p>The actual value recorded during evaluation. For the value stage, see ValueStage.</p>
             * 
             * <strong>example:</strong>
             * <p>other</p>
             */
            public Builder actual(Object actual) {
                this.actual = actual;
                return this;
            }

            /**
             * <p>The expected value set by the rule.</p>
             * 
             * <strong>example:</strong>
             * <p>malware</p>
             */
            public Builder expected(Object expected) {
                this.expected = expected;
                return this;
            }

            /**
             * <p>The index of the input record, starting from 0.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder inputIndex(Integer inputIndex) {
                this.inputIndex = inputIndex;
                return this;
            }

            /**
             * <p>The ID of the condition item.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder itemId(Integer itemId) {
                this.itemId = itemId;
                return this;
            }

            /**
             * <p>The name of the field referenced by the condition.</p>
             * 
             * <strong>example:</strong>
             * <p>alert_type</p>
             */
            public Builder key(String key) {
                this.key = key;
                return this;
            }

            /**
             * <p>The comparison operator. &quot;equals&quot; indicates equality.</p>
             * 
             * <strong>example:</strong>
             * <p>equals</p>
             */
            public Builder operator(String operator) {
                this.operator = operator;
                return this;
            }

            /**
             * <p>Specifies whether the condition details are desensitized. Valid values:</p>
             * <ul>
             * <li><strong>true</strong>: Sensitive content is masked.</li>
             * <li><strong>false</strong>: Sensitive content is not masked.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder redacted(Boolean redacted) {
                this.redacted = redacted;
                return this;
            }

            /**
             * <p>The condition evaluation result. Valid values:</p>
             * <ul>
             * <li><strong>TRUE</strong>: The condition is met.</li>
             * <li><strong>FALSE</strong>: The condition is not met.</li>
             * <li><strong>NOT_EVALUATED</strong>: Not evaluated.</li>
             * <li><strong>UNKNOWN</strong>: Unknown.</li>
             * <li><strong>ERROR</strong>: Evaluation error.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>FALSE</p>
             */
            public Builder result(String result) {
                this.result = result;
                return this;
            }

            /**
             * <p>Specifies whether the condition details are truncated. Valid values:</p>
             * <ul>
             * <li><strong>true</strong>: Truncated.</li>
             * <li><strong>false</strong>: Not truncated.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>false</p>
             */
            public Builder truncated(Boolean truncated) {
                this.truncated = truncated;
                return this;
            }

            /**
             * <p>The value stage. Valid values:</p>
             * <ul>
             * <li><strong>NORMALIZED_INPUT</strong>: The normalized input value.</li>
             * <li><strong>ENGINE_OPERAND</strong>: The actual value compared by the engine.</li>
             * <li><strong>NOT_EVALUATED</strong>: The condition was not evaluated.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>ENGINE_OPERAND</p>
             */
            public Builder valueStage(String valueStage) {
                this.valueStage = valueStage;
                return this;
            }

            public ConditionResults build() {
                return new ConditionResults(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListResponseRuleExecutionLogsResponseBody} extends {@link TeaModel}
     *
     * <p>ListResponseRuleExecutionLogsResponseBody</p>
     */
    public static class ResponseRuleExecutionLogs extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ConditionCoverage")
        private String conditionCoverage;

        @com.aliyun.core.annotation.NameInMap("ConditionResults")
        private java.util.List<ConditionResults> conditionResults;

        @com.aliyun.core.annotation.NameInMap("CreateTime")
        private Long createTime;

        @com.aliyun.core.annotation.NameInMap("EvaluationId")
        private String evaluationId;

        @com.aliyun.core.annotation.NameInMap("ExecutionMode")
        private String executionMode;

        @com.aliyun.core.annotation.NameInMap("IntendedActionDetails")
        private java.util.List<?> intendedActionDetails;

        @com.aliyun.core.annotation.NameInMap("IntendedActions")
        private java.util.List<String> intendedActions;

        @com.aliyun.core.annotation.NameInMap("MatchResult")
        private String matchResult;

        @com.aliyun.core.annotation.NameInMap("ReasonCode")
        private String reasonCode;

        @com.aliyun.core.annotation.NameInMap("ResponseRuleId")
        private Long responseRuleId;

        @com.aliyun.core.annotation.NameInMap("SourceId")
        private String sourceId;

        @com.aliyun.core.annotation.NameInMap("TriggerType")
        private String triggerType;

        private ResponseRuleExecutionLogs(Builder builder) {
            this.conditionCoverage = builder.conditionCoverage;
            this.conditionResults = builder.conditionResults;
            this.createTime = builder.createTime;
            this.evaluationId = builder.evaluationId;
            this.executionMode = builder.executionMode;
            this.intendedActionDetails = builder.intendedActionDetails;
            this.intendedActions = builder.intendedActions;
            this.matchResult = builder.matchResult;
            this.reasonCode = builder.reasonCode;
            this.responseRuleId = builder.responseRuleId;
            this.sourceId = builder.sourceId;
            this.triggerType = builder.triggerType;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ResponseRuleExecutionLogs create() {
            return builder().build();
        }

        /**
         * @return conditionCoverage
         */
        public String getConditionCoverage() {
            return this.conditionCoverage;
        }

        /**
         * @return conditionResults
         */
        public java.util.List<ConditionResults> getConditionResults() {
            return this.conditionResults;
        }

        /**
         * @return createTime
         */
        public Long getCreateTime() {
            return this.createTime;
        }

        /**
         * @return evaluationId
         */
        public String getEvaluationId() {
            return this.evaluationId;
        }

        /**
         * @return executionMode
         */
        public String getExecutionMode() {
            return this.executionMode;
        }

        /**
         * @return intendedActionDetails
         */
        public java.util.List<?> getIntendedActionDetails() {
            return this.intendedActionDetails;
        }

        /**
         * @return intendedActions
         */
        public java.util.List<String> getIntendedActions() {
            return this.intendedActions;
        }

        /**
         * @return matchResult
         */
        public String getMatchResult() {
            return this.matchResult;
        }

        /**
         * @return reasonCode
         */
        public String getReasonCode() {
            return this.reasonCode;
        }

        /**
         * @return responseRuleId
         */
        public Long getResponseRuleId() {
            return this.responseRuleId;
        }

        /**
         * @return sourceId
         */
        public String getSourceId() {
            return this.sourceId;
        }

        /**
         * @return triggerType
         */
        public String getTriggerType() {
            return this.triggerType;
        }

        public static final class Builder {
            private String conditionCoverage; 
            private java.util.List<ConditionResults> conditionResults; 
            private Long createTime; 
            private String evaluationId; 
            private String executionMode; 
            private java.util.List<?> intendedActionDetails; 
            private java.util.List<String> intendedActions; 
            private String matchResult; 
            private String reasonCode; 
            private Long responseRuleId; 
            private String sourceId; 
            private String triggerType; 

            private Builder() {
            } 

            private Builder(ResponseRuleExecutionLogs model) {
                this.conditionCoverage = model.conditionCoverage;
                this.conditionResults = model.conditionResults;
                this.createTime = model.createTime;
                this.evaluationId = model.evaluationId;
                this.executionMode = model.executionMode;
                this.intendedActionDetails = model.intendedActionDetails;
                this.intendedActions = model.intendedActions;
                this.matchResult = model.matchResult;
                this.reasonCode = model.reasonCode;
                this.responseRuleId = model.responseRuleId;
                this.sourceId = model.sourceId;
                this.triggerType = model.triggerType;
            } 

            /**
             * <p>The completeness of condition details. Valid values:</p>
             * <ul>
             * <li><strong>COMPLETE</strong>: Complete.</li>
             * <li><strong>PARTIAL</strong>: Only some conditions are recorded.</li>
             * <li><strong>UNAVAILABLE</strong>: No details are available.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>COMPLETE</p>
             */
            public Builder conditionCoverage(String conditionCoverage) {
                this.conditionCoverage = conditionCoverage;
                return this;
            }

            /**
             * <p>The evaluation results of each condition.</p>
             */
            public Builder conditionResults(java.util.List<ConditionResults> conditionResults) {
                this.conditionResults = conditionResults;
                return this;
            }

            /**
             * <p>The time when the log was generated. The value is a UNIX timestamp in milliseconds.</p>
             * 
             * <strong>example:</strong>
             * <p>1767311940000</p>
             */
            public Builder createTime(Long createTime) {
                this.createTime = createTime;
                return this;
            }

            /**
             * <p>The unique identifier of a single evaluation.</p>
             * 
             * <strong>example:</strong>
             * <p>8b706bde-f9fb-4cf0-b4af-a1eb2c980ac7</p>
             */
            public Builder evaluationId(String evaluationId) {
                this.evaluationId = evaluationId;
                return this;
            }

            /**
             * <p>The execution mode during evaluation. Valid values:</p>
             * <ul>
             * <li><strong>EXECUTE</strong>: Formal execution.</li>
             * <li><strong>WATCH</strong>: Records only the evaluation results without executing actions.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>EXECUTE</p>
             */
            public Builder executionMode(String executionMode) {
                this.executionMode = executionMode;
                return this;
            }

            /**
             * <p>The summary of action configurations planned to be executed when matched. A maximum of 10 items are included. This list is empty when not matched.</p>
             */
            public Builder intendedActionDetails(java.util.List<?> intendedActionDetails) {
                this.intendedActionDetails = intendedActionDetails;
                return this;
            }

            /**
             * <p>The list of action types planned to be executed when matched. This list is empty when not matched.</p>
             */
            public Builder intendedActions(java.util.List<String> intendedActions) {
                this.intendedActions = intendedActions;
                return this;
            }

            /**
             * <p>The match result. Valid values:</p>
             * <ul>
             * <li><strong>MATCHED</strong>: Matched.</li>
             * <li><strong>NOT_MATCHED</strong>: Not matched.</li>
             * <li><strong>UNKNOWN</strong>: Unknown.</li>
             * <li><strong>ERROR</strong>: Evaluation error.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>NOT_MATCHED</p>
             */
            public Builder matchResult(String matchResult) {
                this.matchResult = matchResult;
                return this;
            }

            /**
             * <p>The evaluation reason code. Valid values:</p>
             * <ul>
             * <li><strong>CONDITION_TRUE</strong>: The condition is met.</li>
             * <li><strong>CONDITION_FALSE</strong>: The condition is not met.</li>
             * <li><strong>DEDUP_SUPPRESSED</strong>: Blocked due to deduplication and counted as not matched.</li>
             * <li><strong>EVALUATION_FAILED</strong>: The evaluation failed.</li>
             * <li><strong>MISSING_TRIGGER_CONTEXT</strong>: The trigger context is missing.</li>
             * <li><strong>UNKNOWN</strong>: The reason is unknown.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>CONDITION_FALSE</p>
             */
            public Builder reasonCode(String reasonCode) {
                this.reasonCode = reasonCode;
                return this;
            }

            /**
             * <p>The ID of the automatic response rule.</p>
             * 
             * <strong>example:</strong>
             * <p>100001</p>
             */
            public Builder responseRuleId(Long responseRuleId) {
                this.responseRuleId = responseRuleId;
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
             * <p>The trigger type. Valid values:</p>
             * <ul>
             * <li><strong>alert</strong>: An alert occurred.</li>
             * <li><strong>event</strong>: An event occurred.</li>
             * <li><strong>event_update</strong>: An event was updated.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>alert</p>
             */
            public Builder triggerType(String triggerType) {
                this.triggerType = triggerType;
                return this;
            }

            public ResponseRuleExecutionLogs build() {
                return new ResponseRuleExecutionLogs(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListResponseRuleExecutionLogsResponseBody} extends {@link TeaModel}
     *
     * <p>ListResponseRuleExecutionLogsResponseBody</p>
     */
    public static class Summary extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ExecuteCount")
        private Long executeCount;

        @com.aliyun.core.annotation.NameInMap("Matched")
        private Long matched;

        @com.aliyun.core.annotation.NameInMap("NotMatched")
        private Long notMatched;

        @com.aliyun.core.annotation.NameInMap("Total")
        private Long total;

        @com.aliyun.core.annotation.NameInMap("WatchCount")
        private Long watchCount;

        private Summary(Builder builder) {
            this.executeCount = builder.executeCount;
            this.matched = builder.matched;
            this.notMatched = builder.notMatched;
            this.total = builder.total;
            this.watchCount = builder.watchCount;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Summary create() {
            return builder().build();
        }

        /**
         * @return executeCount
         */
        public Long getExecuteCount() {
            return this.executeCount;
        }

        /**
         * @return matched
         */
        public Long getMatched() {
            return this.matched;
        }

        /**
         * @return notMatched
         */
        public Long getNotMatched() {
            return this.notMatched;
        }

        /**
         * @return total
         */
        public Long getTotal() {
            return this.total;
        }

        /**
         * @return watchCount
         */
        public Long getWatchCount() {
            return this.watchCount;
        }

        public static final class Builder {
            private Long executeCount; 
            private Long matched; 
            private Long notMatched; 
            private Long total; 
            private Long watchCount; 

            private Builder() {
            } 

            private Builder(Summary model) {
                this.executeCount = model.executeCount;
                this.matched = model.matched;
                this.notMatched = model.notMatched;
                this.total = model.total;
                this.watchCount = model.watchCount;
            } 

            /**
             * <p>The number of evaluations in the formal execution mode, including mismatched records.</p>
             * 
             * <strong>example:</strong>
             * <p>5</p>
             */
            public Builder executeCount(Long executeCount) {
                this.executeCount = executeCount;
                return this;
            }

            /**
             * <p>The number of matches.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder matched(Long matched) {
                this.matched = matched;
                return this;
            }

            /**
             * <p>The number of mismatches, excluding records with evaluation errors or unknown results.</p>
             * 
             * <strong>example:</strong>
             * <p>5</p>
             */
            public Builder notMatched(Long notMatched) {
                this.notMatched = notMatched;
                return this;
            }

            /**
             * <p>The total number of evaluations.</p>
             * 
             * <strong>example:</strong>
             * <p>5</p>
             */
            public Builder total(Long total) {
                this.total = total;
                return this;
            }

            /**
             * <p>The number of evaluations in the monitor pattern.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder watchCount(Long watchCount) {
                this.watchCount = watchCount;
                return this;
            }

            public Summary build() {
                return new Summary(this);
            } 

        } 

    }
}
