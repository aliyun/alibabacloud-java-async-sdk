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
 * {@link GetSessionScanResultResponseBody} extends {@link TeaModel}
 *
 * <p>GetSessionScanResultResponseBody</p>
 */
public class GetSessionScanResultResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("asOf")
    private String asOf;

    @com.aliyun.core.annotation.NameInMap("assistantMessageId")
    private String assistantMessageId;

    @com.aliyun.core.annotation.NameInMap("blockedReason")
    private String blockedReason;

    @com.aliyun.core.annotation.NameInMap("canContinue")
    private Boolean canContinue;

    @com.aliyun.core.annotation.NameInMap("code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("content")
    private String content;

    @com.aliyun.core.annotation.NameInMap("creditConfirmation")
    private CreditConfirmation creditConfirmation;

    @com.aliyun.core.annotation.NameInMap("failureReason")
    private String failureReason;

    @com.aliyun.core.annotation.NameInMap("generationId")
    private String generationId;

    @com.aliyun.core.annotation.NameInMap("generationStatus")
    private String generationStatus;

    @com.aliyun.core.annotation.NameInMap("items")
    private java.util.List<Items> items;

    @com.aliyun.core.annotation.NameInMap("message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("pageNumber")
    private Integer pageNumber;

    @com.aliyun.core.annotation.NameInMap("pageSize")
    private Integer pageSize;

    @com.aliyun.core.annotation.NameInMap("partial")
    private Boolean partial;

    @com.aliyun.core.annotation.NameInMap("ready")
    private Boolean ready;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("resultKind")
    private String resultKind;

    @com.aliyun.core.annotation.NameInMap("status")
    private String status;

    @com.aliyun.core.annotation.NameInMap("taskKey")
    private String taskKey;

    @com.aliyun.core.annotation.NameInMap("total")
    private Integer total;

    private GetSessionScanResultResponseBody(Builder builder) {
        this.asOf = builder.asOf;
        this.assistantMessageId = builder.assistantMessageId;
        this.blockedReason = builder.blockedReason;
        this.canContinue = builder.canContinue;
        this.code = builder.code;
        this.content = builder.content;
        this.creditConfirmation = builder.creditConfirmation;
        this.failureReason = builder.failureReason;
        this.generationId = builder.generationId;
        this.generationStatus = builder.generationStatus;
        this.items = builder.items;
        this.message = builder.message;
        this.pageNumber = builder.pageNumber;
        this.pageSize = builder.pageSize;
        this.partial = builder.partial;
        this.ready = builder.ready;
        this.requestId = builder.requestId;
        this.resultKind = builder.resultKind;
        this.status = builder.status;
        this.taskKey = builder.taskKey;
        this.total = builder.total;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetSessionScanResultResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return asOf
     */
    public String getAsOf() {
        return this.asOf;
    }

    /**
     * @return assistantMessageId
     */
    public String getAssistantMessageId() {
        return this.assistantMessageId;
    }

    /**
     * @return blockedReason
     */
    public String getBlockedReason() {
        return this.blockedReason;
    }

    /**
     * @return canContinue
     */
    public Boolean getCanContinue() {
        return this.canContinue;
    }

    /**
     * @return code
     */
    public String getCode() {
        return this.code;
    }

    /**
     * @return content
     */
    public String getContent() {
        return this.content;
    }

    /**
     * @return creditConfirmation
     */
    public CreditConfirmation getCreditConfirmation() {
        return this.creditConfirmation;
    }

    /**
     * @return failureReason
     */
    public String getFailureReason() {
        return this.failureReason;
    }

    /**
     * @return generationId
     */
    public String getGenerationId() {
        return this.generationId;
    }

    /**
     * @return generationStatus
     */
    public String getGenerationStatus() {
        return this.generationStatus;
    }

    /**
     * @return items
     */
    public java.util.List<Items> getItems() {
        return this.items;
    }

    /**
     * @return message
     */
    public String getMessage() {
        return this.message;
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
     * @return partial
     */
    public Boolean getPartial() {
        return this.partial;
    }

    /**
     * @return ready
     */
    public Boolean getReady() {
        return this.ready;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return resultKind
     */
    public String getResultKind() {
        return this.resultKind;
    }

    /**
     * @return status
     */
    public String getStatus() {
        return this.status;
    }

    /**
     * @return taskKey
     */
    public String getTaskKey() {
        return this.taskKey;
    }

    /**
     * @return total
     */
    public Integer getTotal() {
        return this.total;
    }

    public static final class Builder {
        private String asOf; 
        private String assistantMessageId; 
        private String blockedReason; 
        private Boolean canContinue; 
        private String code; 
        private String content; 
        private CreditConfirmation creditConfirmation; 
        private String failureReason; 
        private String generationId; 
        private String generationStatus; 
        private java.util.List<Items> items; 
        private String message; 
        private Integer pageNumber; 
        private Integer pageSize; 
        private Boolean partial; 
        private Boolean ready; 
        private String requestId; 
        private String resultKind; 
        private String status; 
        private String taskKey; 
        private Integer total; 

        private Builder() {
        } 

        private Builder(GetSessionScanResultResponseBody model) {
            this.asOf = model.asOf;
            this.assistantMessageId = model.assistantMessageId;
            this.blockedReason = model.blockedReason;
            this.canContinue = model.canContinue;
            this.code = model.code;
            this.content = model.content;
            this.creditConfirmation = model.creditConfirmation;
            this.failureReason = model.failureReason;
            this.generationId = model.generationId;
            this.generationStatus = model.generationStatus;
            this.items = model.items;
            this.message = model.message;
            this.pageNumber = model.pageNumber;
            this.pageSize = model.pageSize;
            this.partial = model.partial;
            this.ready = model.ready;
            this.requestId = model.requestId;
            this.resultKind = model.resultKind;
            this.status = model.status;
            this.taskKey = model.taskKey;
            this.total = model.total;
        } 

        /**
         * <p>The query time for the suggestion handling status, in UTC.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-12-14T01:10:00Z</p>
         */
        public Builder asOf(String asOf) {
            this.asOf = asOf;
            return this;
        }

        /**
         * <p>The message ID of the assistant&quot;s response in the current turn.</p>
         * 
         * <strong>example:</strong>
         * <p>msg-22</p>
         */
        public Builder assistantMessageId(String assistantMessageId) {
            this.assistantMessageId = assistantMessageId;
            return this;
        }

        /**
         * <p>The identifier for the reason why the operation cannot be executed currently. This field is empty if the operation can be executed.</p>
         * 
         * <strong>example:</strong>
         * <p>ANALYSIS_RESULT_NOT_READY</p>
         */
        public Builder blockedReason(String blockedReason) {
            this.blockedReason = blockedReason;
            return this;
        }

        /**
         * <p>Indicates whether the current execution allows a new follow-up question. This value is always false for semantic optimization.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder canContinue(Boolean canContinue) {
            this.canContinue = canContinue;
            return this;
        }

        /**
         * <p>The business status code. A value of 200 indicates success. A backend error code (ERR.* or InvalidParameter.*) indicates failure.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The text content. This field is not empty and contains a maximum of 20,000 characters.</p>
         * 
         * <strong>example:</strong>
         * <p>Summarize the reasons by position</p>
         */
        public Builder content(String content) {
            this.content = content;
            return this;
        }

        /**
         * <p>The candidates and source turn returned when the user is required to select a skill.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;sourceTurnId&quot;:&quot;gen-01&quot;,&quot;candidates&quot;:[{&quot;skillCode&quot;:&quot;sales-report&quot;,&quot;displayName&quot;:&quot;Sales report&quot;}]}</p>
         */
        public Builder creditConfirmation(CreditConfirmation creditConfirmation) {
            this.creditConfirmation = creditConfirmation;
            return this;
        }

        /**
         * <p>The public failure reason. This field is empty if the request is successful.</p>
         * 
         * <strong>example:</strong>
         * <p>Analysis materials are unavailable</p>
         */
        public Builder failureReason(String failureReason) {
            this.failureReason = failureReason;
            return this;
        }

        /**
         * <p>The turn ID for custom analysis, used to locate the response within the same execution.</p>
         * 
         * <strong>example:</strong>
         * <p>gen-01</p>
         */
        public Builder generationId(String generationId) {
            this.generationId = generationId;
            return this;
        }

        /**
         * <p>The generation status. Valid values:</p>
         * <ul>
         * <li>QUEUED: Queued.</li>
         * <li>RUNNING: Running.</li>
         * <li>SUCCESS: Successful.</li>
         * <li>FAILED: Failed.</li>
         * <li>CANCELLED: Canceled.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>SUCCESS</p>
         */
        public Builder generationStatus(String generationStatus) {
            this.generationStatus = generationStatus;
            return this;
        }

        /**
         * <p>The list of currently readable semantic suggestions.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;suggestionId&quot;:&quot;81&quot;,&quot;graphName&quot;:&quot;sales&quot;,&quot;resourceName&quot;:&quot;customer&quot;,&quot;suggestionSummary&quot;:&quot;Supplement the statistical definition for active customers&quot;,&quot;riskLevel&quot;:&quot;LOW&quot;,&quot;handlingStatus&quot;:&quot;PENDING&quot;}]</p>
         */
        public Builder items(java.util.List<Items> items) {
            this.items = items;
            return this;
        }

        /**
         * <p>The error description. This field is empty if the request is successful.</p>
         * 
         * <strong>example:</strong>
         * <p>success</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>The page number. Pages start from 1. Default value: 1.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder pageNumber(Integer pageNumber) {
            this.pageNumber = pageNumber;
            return this;
        }

        /**
         * <p>The number of entries per page. Valid values: 1 to 100. Default value: 20.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        public Builder pageSize(Integer pageSize) {
            this.pageSize = pageSize;
            return this;
        }

        /**
         * <p>Indicates whether partial readable results are retained despite an unsuccessful execution.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder partial(Boolean partial) {
            this.partial = partial;
            return this;
        }

        /**
         * <p>Indicates whether the queried content is ready. Stop polling if the status is failed or canceled.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder ready(Boolean ready) {
            this.ready = ready;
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
         * <p>The result category. Valid values: SUGGESTIONS (semantic suggestions), REPORT (initial report), and ANSWER (response for a specified turn).</p>
         * 
         * <strong>example:</strong>
         * <p>REPORT</p>
         */
        public Builder resultKind(String resultKind) {
            this.resultKind = resultKind;
            return this;
        }

        /**
         * <p>The scan status. Valid values:</p>
         * <ul>
         * <li>QUEUED: queued</li>
         * <li>RUNNING: running</li>
         * <li>SUCCESS: successful</li>
         * <li>FAILED: failed</li>
         * <li>CANCELLED: cancelled</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>SUCCESS</p>
         */
        public Builder status(String status) {
            this.status = status;
            return this;
        }

        /**
         * <p>The execution ID of a scan, which is returned by the run operation or the execution record list.</p>
         * 
         * <strong>example:</strong>
         * <p>SCAN-20261214-0123456789ab</p>
         */
        public Builder taskKey(String taskKey) {
            this.taskKey = taskKey;
            return this;
        }

        /**
         * <p>The total number of records visible based on the current permissions and filter conditions.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder total(Integer total) {
            this.total = total;
            return this;
        }

        public GetSessionScanResultResponseBody build() {
            return new GetSessionScanResultResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetSessionScanResultResponseBody} extends {@link TeaModel}
     *
     * <p>GetSessionScanResultResponseBody</p>
     */
    public static class Candidates extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("displayName")
        private String displayName;

        @com.aliyun.core.annotation.NameInMap("skillCode")
        private String skillCode;

        private Candidates(Builder builder) {
            this.displayName = builder.displayName;
            this.skillCode = builder.skillCode;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Candidates create() {
            return builder().build();
        }

        /**
         * @return displayName
         */
        public String getDisplayName() {
            return this.displayName;
        }

        /**
         * @return skillCode
         */
        public String getSkillCode() {
            return this.skillCode;
        }

        public static final class Builder {
            private String displayName; 
            private String skillCode; 

            private Builder() {
            } 

            private Builder(Candidates model) {
                this.displayName = model.displayName;
                this.skillCode = model.skillCode;
            } 

            /**
             * <p>The display name of the skill.</p>
             * 
             * <strong>example:</strong>
             * <p>Sales report</p>
             */
            public Builder displayName(String displayName) {
                this.displayName = displayName;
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

            public Candidates build() {
                return new Candidates(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetSessionScanResultResponseBody} extends {@link TeaModel}
     *
     * <p>GetSessionScanResultResponseBody</p>
     */
    public static class CreditConfirmation extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("candidates")
        private java.util.List<Candidates> candidates;

        @com.aliyun.core.annotation.NameInMap("sourceTurnId")
        private String sourceTurnId;

        private CreditConfirmation(Builder builder) {
            this.candidates = builder.candidates;
            this.sourceTurnId = builder.sourceTurnId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static CreditConfirmation create() {
            return builder().build();
        }

        /**
         * @return candidates
         */
        public java.util.List<Candidates> getCandidates() {
            return this.candidates;
        }

        /**
         * @return sourceTurnId
         */
        public String getSourceTurnId() {
            return this.sourceTurnId;
        }

        public static final class Builder {
            private java.util.List<Candidates> candidates; 
            private String sourceTurnId; 

            private Builder() {
            } 

            private Builder(CreditConfirmation model) {
                this.candidates = model.candidates;
                this.sourceTurnId = model.sourceTurnId;
            } 

            /**
             * <p>The list of target skills available for selection.</p>
             * 
             * <strong>example:</strong>
             * <p>[{&quot;skillCode&quot;:&quot;sales-report&quot;,&quot;displayName&quot;:&quot;Sales report&quot;}]</p>
             */
            public Builder candidates(java.util.List<Candidates> candidates) {
                this.candidates = candidates;
                return this;
            }

            /**
             * <p>The turn ID that generated the candidates, used as the confirmationTurnId during confirmation.</p>
             * 
             * <strong>example:</strong>
             * <p>gen-01</p>
             */
            public Builder sourceTurnId(String sourceTurnId) {
                this.sourceTurnId = sourceTurnId;
                return this;
            }

            public CreditConfirmation build() {
                return new CreditConfirmation(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetSessionScanResultResponseBody} extends {@link TeaModel}
     *
     * <p>GetSessionScanResultResponseBody</p>
     */
    public static class Items extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("graphName")
        private String graphName;

        @com.aliyun.core.annotation.NameInMap("handlingStatus")
        private String handlingStatus;

        @com.aliyun.core.annotation.NameInMap("resourceName")
        private String resourceName;

        @com.aliyun.core.annotation.NameInMap("riskLevel")
        private String riskLevel;

        @com.aliyun.core.annotation.NameInMap("suggestionId")
        private String suggestionId;

        @com.aliyun.core.annotation.NameInMap("suggestionSummary")
        private String suggestionSummary;

        private Items(Builder builder) {
            this.graphName = builder.graphName;
            this.handlingStatus = builder.handlingStatus;
            this.resourceName = builder.resourceName;
            this.riskLevel = builder.riskLevel;
            this.suggestionId = builder.suggestionId;
            this.suggestionSummary = builder.suggestionSummary;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Items create() {
            return builder().build();
        }

        /**
         * @return graphName
         */
        public String getGraphName() {
            return this.graphName;
        }

        /**
         * @return handlingStatus
         */
        public String getHandlingStatus() {
            return this.handlingStatus;
        }

        /**
         * @return resourceName
         */
        public String getResourceName() {
            return this.resourceName;
        }

        /**
         * @return riskLevel
         */
        public String getRiskLevel() {
            return this.riskLevel;
        }

        /**
         * @return suggestionId
         */
        public String getSuggestionId() {
            return this.suggestionId;
        }

        /**
         * @return suggestionSummary
         */
        public String getSuggestionSummary() {
            return this.suggestionSummary;
        }

        public static final class Builder {
            private String graphName; 
            private String handlingStatus; 
            private String resourceName; 
            private String riskLevel; 
            private String suggestionId; 
            private String suggestionSummary; 

            private Builder() {
            } 

            private Builder(Items model) {
                this.graphName = model.graphName;
                this.handlingStatus = model.handlingStatus;
                this.resourceName = model.resourceName;
                this.riskLevel = model.riskLevel;
                this.suggestionId = model.suggestionId;
                this.suggestionSummary = model.suggestionSummary;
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
             * <p>The handling status of the suggestion at the time of the query.</p>
             * 
             * <strong>example:</strong>
             * <p>PENDING</p>
             */
            public Builder handlingStatus(String handlingStatus) {
                this.handlingStatus = handlingStatus;
                return this;
            }

            /**
             * <p>The technical name of the resource targeted by the suggestion.</p>
             * 
             * <strong>example:</strong>
             * <p>customer</p>
             */
            public Builder resourceName(String resourceName) {
                this.resourceName = resourceName;
                return this;
            }

            /**
             * <p>The risk level of the suggestion. Valid values: LOW, MEDIUM, and HIGH.</p>
             * 
             * <strong>example:</strong>
             * <p>LOW</p>
             */
            public Builder riskLevel(String riskLevel) {
                this.riskLevel = riskLevel;
                return this;
            }

            /**
             * <p>The ID of the readable optimization suggestions associated with this execute.</p>
             * 
             * <strong>example:</strong>
             * <p>81</p>
             */
            public Builder suggestionId(String suggestionId) {
                this.suggestionId = suggestionId;
                return this;
            }

            /**
             * <p>The content summary of the optimization suggestions.</p>
             * 
             * <strong>example:</strong>
             * <p>Supplement the statistical definition for active customers</p>
             */
            public Builder suggestionSummary(String suggestionSummary) {
                this.suggestionSummary = suggestionSummary;
                return this;
            }

            public Items build() {
                return new Items(this);
            } 

        } 

    }
}
