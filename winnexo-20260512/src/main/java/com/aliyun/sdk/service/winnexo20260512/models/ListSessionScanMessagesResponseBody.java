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
 * {@link ListSessionScanMessagesResponseBody} extends {@link TeaModel}
 *
 * <p>ListSessionScanMessagesResponseBody</p>
 */
public class ListSessionScanMessagesResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("blockedReason")
    private String blockedReason;

    @com.aliyun.core.annotation.NameInMap("canContinue")
    private Boolean canContinue;

    @com.aliyun.core.annotation.NameInMap("code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("hasMore")
    private Boolean hasMore;

    @com.aliyun.core.annotation.NameInMap("initialAssistantMessageId")
    private String initialAssistantMessageId;

    @com.aliyun.core.annotation.NameInMap("items")
    private java.util.List<Items> items;

    @com.aliyun.core.annotation.NameInMap("message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("nextBeforeFailedGenerationId")
    private String nextBeforeFailedGenerationId;

    @com.aliyun.core.annotation.NameInMap("nextBeforeMessageId")
    private String nextBeforeMessageId;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("unacceptedGenerations")
    private java.util.List<UnacceptedGenerations> unacceptedGenerations;

    private ListSessionScanMessagesResponseBody(Builder builder) {
        this.blockedReason = builder.blockedReason;
        this.canContinue = builder.canContinue;
        this.code = builder.code;
        this.hasMore = builder.hasMore;
        this.initialAssistantMessageId = builder.initialAssistantMessageId;
        this.items = builder.items;
        this.message = builder.message;
        this.nextBeforeFailedGenerationId = builder.nextBeforeFailedGenerationId;
        this.nextBeforeMessageId = builder.nextBeforeMessageId;
        this.requestId = builder.requestId;
        this.unacceptedGenerations = builder.unacceptedGenerations;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListSessionScanMessagesResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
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
     * @return hasMore
     */
    public Boolean getHasMore() {
        return this.hasMore;
    }

    /**
     * @return initialAssistantMessageId
     */
    public String getInitialAssistantMessageId() {
        return this.initialAssistantMessageId;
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
     * @return nextBeforeFailedGenerationId
     */
    public String getNextBeforeFailedGenerationId() {
        return this.nextBeforeFailedGenerationId;
    }

    /**
     * @return nextBeforeMessageId
     */
    public String getNextBeforeMessageId() {
        return this.nextBeforeMessageId;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return unacceptedGenerations
     */
    public java.util.List<UnacceptedGenerations> getUnacceptedGenerations() {
        return this.unacceptedGenerations;
    }

    public static final class Builder {
        private String blockedReason; 
        private Boolean canContinue; 
        private String code; 
        private Boolean hasMore; 
        private String initialAssistantMessageId; 
        private java.util.List<Items> items; 
        private String message; 
        private String nextBeforeFailedGenerationId; 
        private String nextBeforeMessageId; 
        private String requestId; 
        private java.util.List<UnacceptedGenerations> unacceptedGenerations; 

        private Builder() {
        } 

        private Builder(ListSessionScanMessagesResponseBody model) {
            this.blockedReason = model.blockedReason;
            this.canContinue = model.canContinue;
            this.code = model.code;
            this.hasMore = model.hasMore;
            this.initialAssistantMessageId = model.initialAssistantMessageId;
            this.items = model.items;
            this.message = model.message;
            this.nextBeforeFailedGenerationId = model.nextBeforeFailedGenerationId;
            this.nextBeforeMessageId = model.nextBeforeMessageId;
            this.requestId = model.requestId;
            this.unacceptedGenerations = model.unacceptedGenerations;
        } 

        /**
         * <p>The identifier of the reason why the operation cannot be performed currently. This parameter is empty if the operation can be performed.</p>
         * 
         * <strong>example:</strong>
         * <p>ANALYSIS_RESULT_NOT_READY</p>
         */
        public Builder blockedReason(String blockedReason) {
            this.blockedReason = blockedReason;
            return this;
        }

        /**
         * <p>Specifies whether the current execution allows a new round of follow-up questions. The value is always false for semantic optimization.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder canContinue(Boolean canContinue) {
            this.canContinue = canContinue;
            return this;
        }

        /**
         * <p>The business status code. A value of 200 indicates success. A backend error code such as ERR.* or InvalidParameter.* indicates failure.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>Specifies whether there are earlier messages.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder hasMore(Boolean hasMore) {
            this.hasMore = hasMore;
            return this;
        }

        /**
         * <p>The initial report message ID of the current execution.</p>
         * 
         * <strong>example:</strong>
         * <p>msg-01</p>
         */
        public Builder initialAssistantMessageId(String initialAssistantMessageId) {
            this.initialAssistantMessageId = initialAssistantMessageId;
            return this;
        }

        /**
         * <p>The list of result messages on the current page.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;messageId&quot;:&quot;msg-22&quot;,&quot;role&quot;:&quot;assistant&quot;,&quot;content&quot;:&quot;Summarize reasons by position&quot;,&quot;status&quot;:&quot;COMPLETED&quot;,&quot;createdAt&quot;:&quot;2026-12-14T01:00:00Z&quot;}]</p>
         */
        public Builder items(java.util.List<Items> items) {
            this.items = items;
            return this;
        }

        /**
         * <p>The error description. This parameter is empty if the request is successful.</p>
         * 
         * <strong>example:</strong>
         * <p>success</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>The cursor used to retrieve earlier failed turns.</p>
         * 
         * <strong>example:</strong>
         * <p>gen-03</p>
         */
        public Builder nextBeforeFailedGenerationId(String nextBeforeFailedGenerationId) {
            this.nextBeforeFailedGenerationId = nextBeforeFailedGenerationId;
            return this;
        }

        /**
         * <p>The cursor used to retrieve earlier messages.</p>
         * 
         * <strong>example:</strong>
         * <p>msg-21</p>
         */
        public Builder nextBeforeMessageId(String nextBeforeMessageId) {
            this.nextBeforeMessageId = nextBeforeMessageId;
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
         * <p>The failed turns that are not accepted by the generation service.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;generationId&quot;:&quot;gen-01&quot;,&quot;assistantMessageId&quot;:&quot;msg-22&quot;,&quot;generationStatus&quot;:&quot;SUCCESS&quot;,&quot;submitStatus&quot;:&quot;ACCEPTED&quot;}]</p>
         */
        public Builder unacceptedGenerations(java.util.List<UnacceptedGenerations> unacceptedGenerations) {
            this.unacceptedGenerations = unacceptedGenerations;
            return this;
        }

        public ListSessionScanMessagesResponseBody build() {
            return new ListSessionScanMessagesResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListSessionScanMessagesResponseBody} extends {@link TeaModel}
     *
     * <p>ListSessionScanMessagesResponseBody</p>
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
     * {@link ListSessionScanMessagesResponseBody} extends {@link TeaModel}
     *
     * <p>ListSessionScanMessagesResponseBody</p>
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
             * <p>The turn ID that generated the candidates, which is used as the confirmationTurnId during confirmation.</p>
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
     * {@link ListSessionScanMessagesResponseBody} extends {@link TeaModel}
     *
     * <p>ListSessionScanMessagesResponseBody</p>
     */
    public static class Items extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("content")
        private String content;

        @com.aliyun.core.annotation.NameInMap("createdAt")
        private String createdAt;

        @com.aliyun.core.annotation.NameInMap("creditConfirmation")
        private CreditConfirmation creditConfirmation;

        @com.aliyun.core.annotation.NameInMap("generationId")
        private String generationId;

        @com.aliyun.core.annotation.NameInMap("messageId")
        private String messageId;

        @com.aliyun.core.annotation.NameInMap("role")
        private String role;

        @com.aliyun.core.annotation.NameInMap("status")
        private String status;

        private Items(Builder builder) {
            this.content = builder.content;
            this.createdAt = builder.createdAt;
            this.creditConfirmation = builder.creditConfirmation;
            this.generationId = builder.generationId;
            this.messageId = builder.messageId;
            this.role = builder.role;
            this.status = builder.status;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Items create() {
            return builder().build();
        }

        /**
         * @return content
         */
        public String getContent() {
            return this.content;
        }

        /**
         * @return createdAt
         */
        public String getCreatedAt() {
            return this.createdAt;
        }

        /**
         * @return creditConfirmation
         */
        public CreditConfirmation getCreditConfirmation() {
            return this.creditConfirmation;
        }

        /**
         * @return generationId
         */
        public String getGenerationId() {
            return this.generationId;
        }

        /**
         * @return messageId
         */
        public String getMessageId() {
            return this.messageId;
        }

        /**
         * @return role
         */
        public String getRole() {
            return this.role;
        }

        /**
         * @return status
         */
        public String getStatus() {
            return this.status;
        }

        public static final class Builder {
            private String content; 
            private String createdAt; 
            private CreditConfirmation creditConfirmation; 
            private String generationId; 
            private String messageId; 
            private String role; 
            private String status; 

            private Builder() {
            } 

            private Builder(Items model) {
                this.content = model.content;
                this.createdAt = model.createdAt;
                this.creditConfirmation = model.creditConfirmation;
                this.generationId = model.generationId;
                this.messageId = model.messageId;
                this.role = model.role;
                this.status = model.status;
            } 

            /**
             * <p>The text content. The value cannot be empty and can contain up to 20,000 characters.</p>
             * 
             * <strong>example:</strong>
             * <p>Summarize reasons by position</p>
             */
            public Builder content(String content) {
                this.content = content;
                return this;
            }

            /**
             * <p>The time when the record was created. The time is displayed in UTC.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-12-14T01:00:00Z</p>
             */
            public Builder createdAt(String createdAt) {
                this.createdAt = createdAt;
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
             * <p>The turn ID of the custom analysis, which is used to locate the answer within the same execution.</p>
             * 
             * <strong>example:</strong>
             * <p>gen-01</p>
             */
            public Builder generationId(String generationId) {
                this.generationId = generationId;
                return this;
            }

            /**
             * <p>The message ID.</p>
             * 
             * <strong>example:</strong>
             * <p>msg-22</p>
             */
            public Builder messageId(String messageId) {
                this.messageId = messageId;
                return this;
            }

            /**
             * <p>The message role. A value of user indicates the questioner, and assistant indicates the assistant.</p>
             * 
             * <strong>example:</strong>
             * <p>assistant</p>
             */
            public Builder role(String role) {
                this.role = role;
                return this;
            }

            /**
             * <p>The message status. A value of COMPLETED indicates that the message is completed.</p>
             * 
             * <strong>example:</strong>
             * <p>COMPLETED</p>
             */
            public Builder status(String status) {
                this.status = status;
                return this;
            }

            public Items build() {
                return new Items(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListSessionScanMessagesResponseBody} extends {@link TeaModel}
     *
     * <p>ListSessionScanMessagesResponseBody</p>
     */
    public static class UnacceptedGenerations extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("assistantMessageId")
        private String assistantMessageId;

        @com.aliyun.core.annotation.NameInMap("createdAt")
        private String createdAt;

        @com.aliyun.core.annotation.NameInMap("failureReason")
        private String failureReason;

        @com.aliyun.core.annotation.NameInMap("generationId")
        private String generationId;

        @com.aliyun.core.annotation.NameInMap("generationStatus")
        private String generationStatus;

        @com.aliyun.core.annotation.NameInMap("phase")
        private String phase;

        @com.aliyun.core.annotation.NameInMap("question")
        private String question;

        @com.aliyun.core.annotation.NameInMap("submitStatus")
        private String submitStatus;

        private UnacceptedGenerations(Builder builder) {
            this.assistantMessageId = builder.assistantMessageId;
            this.createdAt = builder.createdAt;
            this.failureReason = builder.failureReason;
            this.generationId = builder.generationId;
            this.generationStatus = builder.generationStatus;
            this.phase = builder.phase;
            this.question = builder.question;
            this.submitStatus = builder.submitStatus;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static UnacceptedGenerations create() {
            return builder().build();
        }

        /**
         * @return assistantMessageId
         */
        public String getAssistantMessageId() {
            return this.assistantMessageId;
        }

        /**
         * @return createdAt
         */
        public String getCreatedAt() {
            return this.createdAt;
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
         * @return phase
         */
        public String getPhase() {
            return this.phase;
        }

        /**
         * @return question
         */
        public String getQuestion() {
            return this.question;
        }

        /**
         * @return submitStatus
         */
        public String getSubmitStatus() {
            return this.submitStatus;
        }

        public static final class Builder {
            private String assistantMessageId; 
            private String createdAt; 
            private String failureReason; 
            private String generationId; 
            private String generationStatus; 
            private String phase; 
            private String question; 
            private String submitStatus; 

            private Builder() {
            } 

            private Builder(UnacceptedGenerations model) {
                this.assistantMessageId = model.assistantMessageId;
                this.createdAt = model.createdAt;
                this.failureReason = model.failureReason;
                this.generationId = model.generationId;
                this.generationStatus = model.generationStatus;
                this.phase = model.phase;
                this.question = model.question;
                this.submitStatus = model.submitStatus;
            } 

            /**
             * <p>The message ID of the assistant&quot;s answer in the current turn.</p>
             * 
             * <strong>example:</strong>
             * <p>msg-22</p>
             */
            public Builder assistantMessageId(String assistantMessageId) {
                this.assistantMessageId = assistantMessageId;
                return this;
            }

            /**
             * <p>The time when the record was created. The time is displayed in UTC.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-12-14T01:00:00Z</p>
             */
            public Builder createdAt(String createdAt) {
                this.createdAt = createdAt;
                return this;
            }

            /**
             * <p>The public failure reason. This parameter is empty if the generation is successful.</p>
             * 
             * <strong>example:</strong>
             * <p>Analysis materials are unavailable</p>
             */
            public Builder failureReason(String failureReason) {
                this.failureReason = failureReason;
                return this;
            }

            /**
             * <p>The turn ID of the custom analysis, which is used to locate the answer within the same execution.</p>
             * 
             * <strong>example:</strong>
             * <p>gen-01</p>
             */
            public Builder generationId(String generationId) {
                this.generationId = generationId;
                return this;
            }

            /**
             * <p>The generation status. Valid values: QUEUED (queued), RUNNING (generating), SUCCESS (successful), FAILED (failed), and CANCELLED (canceled).</p>
             * 
             * <strong>example:</strong>
             * <p>SUCCESS</p>
             */
            public Builder generationStatus(String generationStatus) {
                this.generationStatus = generationStatus;
                return this;
            }

            /**
             * <p>The processing phase of the generation in the current turn.</p>
             * 
             * <strong>example:</strong>
             * <p>PREPARING</p>
             */
            public Builder phase(String phase) {
                this.phase = phase;
                return this;
            }

            /**
             * <p>The original question content, which is visible only to the original questioner.</p>
             * 
             * <strong>example:</strong>
             * <p>Summarize reasons by position</p>
             */
            public Builder question(String question) {
                this.question = question;
                return this;
            }

            /**
             * <p>The acceptance status of the generation request. A value of PENDING indicates pending acceptance, and ACCEPTED indicates accepted.</p>
             * 
             * <strong>example:</strong>
             * <p>ACCEPTED</p>
             */
            public Builder submitStatus(String submitStatus) {
                this.submitStatus = submitStatus;
                return this;
            }

            public UnacceptedGenerations build() {
                return new UnacceptedGenerations(this);
            } 

        } 

    }
}
