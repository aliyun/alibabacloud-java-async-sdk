// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.qualitycheck20190115.models;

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
 * {@link GetResultToReviewResponseBody} extends {@link TeaModel}
 *
 * <p>GetResultToReviewResponseBody</p>
 */
public class GetResultToReviewResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("Data")
    private Data data;

    @com.aliyun.core.annotation.NameInMap("Message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Success")
    private Boolean success;

    private GetResultToReviewResponseBody(Builder builder) {
        this.code = builder.code;
        this.data = builder.data;
        this.message = builder.message;
        this.requestId = builder.requestId;
        this.success = builder.success;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetResultToReviewResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return code
     */
    public String getCode() {
        return this.code;
    }

    /**
     * @return data
     */
    public Data getData() {
        return this.data;
    }

    /**
     * @return message
     */
    public String getMessage() {
        return this.message;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return success
     */
    public Boolean getSuccess() {
        return this.success;
    }

    public static final class Builder {
        private String code; 
        private Data data; 
        private String message; 
        private String requestId; 
        private Boolean success; 

        private Builder() {
        } 

        private Builder(GetResultToReviewResponseBody model) {
            this.code = model.code;
            this.data = model.data;
            this.message = model.message;
            this.requestId = model.requestId;
            this.success = model.success;
        } 

        /**
         * <p>The result code. A value of <strong>200</strong> indicates success, whereas any other value indicates failure. You can use this field to determine the cause of the failure.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The detailed response data.</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The error message. This field displays the error details when an error occurs, or <strong>successful</strong> when the request succeeds.</p>
         * 
         * <strong>example:</strong>
         * <p>successful</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>82C91484-B2D5-4D2A-A21F-A6D73F4***</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>Indicates whether the request is successful. You can use this field to determine the request status. A value of <strong>true</strong> indicates success, whereas <strong>false</strong> or <strong>null</strong> indicates failure.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        public GetResultToReviewResponseBody build() {
            return new GetResultToReviewResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetResultToReviewResponseBody} extends {@link TeaModel}
     *
     * <p>GetResultToReviewResponseBody</p>
     */
    public static class Dialogue extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Begin")
        private Long begin;

        @com.aliyun.core.annotation.NameInMap("BeginTime")
        private String beginTime;

        @com.aliyun.core.annotation.NameInMap("BeginTimeMs")
        private Long beginTimeMs;

        @com.aliyun.core.annotation.NameInMap("EmotionValue")
        private Integer emotionValue;

        @com.aliyun.core.annotation.NameInMap("End")
        private Long end;

        @com.aliyun.core.annotation.NameInMap("HourMinSec")
        private String hourMinSec;

        @com.aliyun.core.annotation.NameInMap("Identity")
        private String identity;

        @com.aliyun.core.annotation.NameInMap("Role")
        private String role;

        @com.aliyun.core.annotation.NameInMap("SilenceDuration")
        private Integer silenceDuration;

        @com.aliyun.core.annotation.NameInMap("SpeechRate")
        private Integer speechRate;

        @com.aliyun.core.annotation.NameInMap("Words")
        private String words;

        private Dialogue(Builder builder) {
            this.begin = builder.begin;
            this.beginTime = builder.beginTime;
            this.beginTimeMs = builder.beginTimeMs;
            this.emotionValue = builder.emotionValue;
            this.end = builder.end;
            this.hourMinSec = builder.hourMinSec;
            this.identity = builder.identity;
            this.role = builder.role;
            this.silenceDuration = builder.silenceDuration;
            this.speechRate = builder.speechRate;
            this.words = builder.words;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Dialogue create() {
            return builder().build();
        }

        /**
         * @return begin
         */
        public Long getBegin() {
            return this.begin;
        }

        /**
         * @return beginTime
         */
        public String getBeginTime() {
            return this.beginTime;
        }

        /**
         * @return beginTimeMs
         */
        public Long getBeginTimeMs() {
            return this.beginTimeMs;
        }

        /**
         * @return emotionValue
         */
        public Integer getEmotionValue() {
            return this.emotionValue;
        }

        /**
         * @return end
         */
        public Long getEnd() {
            return this.end;
        }

        /**
         * @return hourMinSec
         */
        public String getHourMinSec() {
            return this.hourMinSec;
        }

        /**
         * @return identity
         */
        public String getIdentity() {
            return this.identity;
        }

        /**
         * @return role
         */
        public String getRole() {
            return this.role;
        }

        /**
         * @return silenceDuration
         */
        public Integer getSilenceDuration() {
            return this.silenceDuration;
        }

        /**
         * @return speechRate
         */
        public Integer getSpeechRate() {
            return this.speechRate;
        }

        /**
         * @return words
         */
        public String getWords() {
            return this.words;
        }

        public static final class Builder {
            private Long begin; 
            private String beginTime; 
            private Long beginTimeMs; 
            private Integer emotionValue; 
            private Long end; 
            private String hourMinSec; 
            private String identity; 
            private String role; 
            private Integer silenceDuration; 
            private Integer speechRate; 
            private String words; 

            private Builder() {
            } 

            private Builder(Dialogue model) {
                this.begin = model.begin;
                this.beginTime = model.beginTime;
                this.beginTimeMs = model.beginTimeMs;
                this.emotionValue = model.emotionValue;
                this.end = model.end;
                this.hourMinSec = model.hourMinSec;
                this.identity = model.identity;
                this.role = model.role;
                this.silenceDuration = model.silenceDuration;
                this.speechRate = model.speechRate;
                this.words = model.words;
            } 

            /**
             * Begin.
             */
            public Builder begin(Long begin) {
                this.begin = begin;
                return this;
            }

            /**
             * BeginTime.
             */
            public Builder beginTime(String beginTime) {
                this.beginTime = beginTime;
                return this;
            }

            /**
             * BeginTimeMs.
             */
            public Builder beginTimeMs(Long beginTimeMs) {
                this.beginTimeMs = beginTimeMs;
                return this;
            }

            /**
             * EmotionValue.
             */
            public Builder emotionValue(Integer emotionValue) {
                this.emotionValue = emotionValue;
                return this;
            }

            /**
             * End.
             */
            public Builder end(Long end) {
                this.end = end;
                return this;
            }

            /**
             * HourMinSec.
             */
            public Builder hourMinSec(String hourMinSec) {
                this.hourMinSec = hourMinSec;
                return this;
            }

            /**
             * Identity.
             */
            public Builder identity(String identity) {
                this.identity = identity;
                return this;
            }

            /**
             * Role.
             */
            public Builder role(String role) {
                this.role = role;
                return this;
            }

            /**
             * SilenceDuration.
             */
            public Builder silenceDuration(Integer silenceDuration) {
                this.silenceDuration = silenceDuration;
                return this;
            }

            /**
             * SpeechRate.
             */
            public Builder speechRate(Integer speechRate) {
                this.speechRate = speechRate;
                return this;
            }

            /**
             * Words.
             */
            public Builder words(String words) {
                this.words = words;
                return this;
            }

            public Dialogue build() {
                return new Dialogue(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetResultToReviewResponseBody} extends {@link TeaModel}
     *
     * <p>GetResultToReviewResponseBody</p>
     */
    public static class Dialogues extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Dialogue")
        private java.util.List<Dialogue> dialogue;

        private Dialogues(Builder builder) {
            this.dialogue = builder.dialogue;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Dialogues create() {
            return builder().build();
        }

        /**
         * @return dialogue
         */
        public java.util.List<Dialogue> getDialogue() {
            return this.dialogue;
        }

        public static final class Builder {
            private java.util.List<Dialogue> dialogue; 

            private Builder() {
            } 

            private Builder(Dialogues model) {
                this.dialogue = model.dialogue;
            } 

            /**
             * Dialogue.
             */
            public Builder dialogue(java.util.List<Dialogue> dialogue) {
                this.dialogue = dialogue;
                return this;
            }

            public Dialogues build() {
                return new Dialogues(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetResultToReviewResponseBody} extends {@link TeaModel}
     *
     * <p>GetResultToReviewResponseBody</p>
     */
    public static class ComplainHistories extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Comments")
        private String comments;

        @com.aliyun.core.annotation.NameInMap("OperationTime")
        private String operationTime;

        @com.aliyun.core.annotation.NameInMap("OperationType")
        private Integer operationType;

        @com.aliyun.core.annotation.NameInMap("Operator")
        private Long operator;

        @com.aliyun.core.annotation.NameInMap("OperatorName")
        private String operatorName;

        private ComplainHistories(Builder builder) {
            this.comments = builder.comments;
            this.operationTime = builder.operationTime;
            this.operationType = builder.operationType;
            this.operator = builder.operator;
            this.operatorName = builder.operatorName;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ComplainHistories create() {
            return builder().build();
        }

        /**
         * @return comments
         */
        public String getComments() {
            return this.comments;
        }

        /**
         * @return operationTime
         */
        public String getOperationTime() {
            return this.operationTime;
        }

        /**
         * @return operationType
         */
        public Integer getOperationType() {
            return this.operationType;
        }

        /**
         * @return operator
         */
        public Long getOperator() {
            return this.operator;
        }

        /**
         * @return operatorName
         */
        public String getOperatorName() {
            return this.operatorName;
        }

        public static final class Builder {
            private String comments; 
            private String operationTime; 
            private Integer operationType; 
            private Long operator; 
            private String operatorName; 

            private Builder() {
            } 

            private Builder(ComplainHistories model) {
                this.comments = model.comments;
                this.operationTime = model.operationTime;
                this.operationType = model.operationType;
                this.operator = model.operator;
                this.operatorName = model.operatorName;
            } 

            /**
             * Comments.
             */
            public Builder comments(String comments) {
                this.comments = comments;
                return this;
            }

            /**
             * OperationTime.
             */
            public Builder operationTime(String operationTime) {
                this.operationTime = operationTime;
                return this;
            }

            /**
             * OperationType.
             */
            public Builder operationType(Integer operationType) {
                this.operationType = operationType;
                return this;
            }

            /**
             * Operator.
             */
            public Builder operator(Long operator) {
                this.operator = operator;
                return this;
            }

            /**
             * OperatorName.
             */
            public Builder operatorName(String operatorName) {
                this.operatorName = operatorName;
                return this;
            }

            public ComplainHistories build() {
                return new ComplainHistories(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetResultToReviewResponseBody} extends {@link TeaModel}
     *
     * <p>GetResultToReviewResponseBody</p>
     */
    public static class HitRuleReviewInfoComplainHistories extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ComplainHistories")
        private java.util.List<ComplainHistories> complainHistories;

        private HitRuleReviewInfoComplainHistories(Builder builder) {
            this.complainHistories = builder.complainHistories;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static HitRuleReviewInfoComplainHistories create() {
            return builder().build();
        }

        /**
         * @return complainHistories
         */
        public java.util.List<ComplainHistories> getComplainHistories() {
            return this.complainHistories;
        }

        public static final class Builder {
            private java.util.List<ComplainHistories> complainHistories; 

            private Builder() {
            } 

            private Builder(HitRuleReviewInfoComplainHistories model) {
                this.complainHistories = model.complainHistories;
            } 

            /**
             * ComplainHistories.
             */
            public Builder complainHistories(java.util.List<ComplainHistories> complainHistories) {
                this.complainHistories = complainHistories;
                return this;
            }

            public HitRuleReviewInfoComplainHistories build() {
                return new HitRuleReviewInfoComplainHistories(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetResultToReviewResponseBody} extends {@link TeaModel}
     *
     * <p>GetResultToReviewResponseBody</p>
     */
    public static class Cid extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Cid")
        private java.util.List<String> cid;

        private Cid(Builder builder) {
            this.cid = builder.cid;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Cid create() {
            return builder().build();
        }

        /**
         * @return cid
         */
        public java.util.List<String> getCid() {
            return this.cid;
        }

        public static final class Builder {
            private java.util.List<String> cid; 

            private Builder() {
            } 

            private Builder(Cid model) {
                this.cid = model.cid;
            } 

            /**
             * Cid.
             */
            public Builder cid(java.util.List<String> cid) {
                this.cid = cid;
                return this;
            }

            public Cid build() {
                return new Cid(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetResultToReviewResponseBody} extends {@link TeaModel}
     *
     * <p>GetResultToReviewResponseBody</p>
     */
    public static class KeyWord extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Cid")
        private String cid;

        @com.aliyun.core.annotation.NameInMap("CustomizeCode")
        private String customizeCode;

        @com.aliyun.core.annotation.NameInMap("From")
        private Integer from;

        @com.aliyun.core.annotation.NameInMap("IsMatch")
        private Boolean isMatch;

        @com.aliyun.core.annotation.NameInMap("Pid")
        private Integer pid;

        @com.aliyun.core.annotation.NameInMap("Tid")
        private String tid;

        @com.aliyun.core.annotation.NameInMap("To")
        private Integer to;

        @com.aliyun.core.annotation.NameInMap("Val")
        private String val;

        private KeyWord(Builder builder) {
            this.cid = builder.cid;
            this.customizeCode = builder.customizeCode;
            this.from = builder.from;
            this.isMatch = builder.isMatch;
            this.pid = builder.pid;
            this.tid = builder.tid;
            this.to = builder.to;
            this.val = builder.val;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static KeyWord create() {
            return builder().build();
        }

        /**
         * @return cid
         */
        public String getCid() {
            return this.cid;
        }

        /**
         * @return customizeCode
         */
        public String getCustomizeCode() {
            return this.customizeCode;
        }

        /**
         * @return from
         */
        public Integer getFrom() {
            return this.from;
        }

        /**
         * @return isMatch
         */
        public Boolean getIsMatch() {
            return this.isMatch;
        }

        /**
         * @return pid
         */
        public Integer getPid() {
            return this.pid;
        }

        /**
         * @return tid
         */
        public String getTid() {
            return this.tid;
        }

        /**
         * @return to
         */
        public Integer getTo() {
            return this.to;
        }

        /**
         * @return val
         */
        public String getVal() {
            return this.val;
        }

        public static final class Builder {
            private String cid; 
            private String customizeCode; 
            private Integer from; 
            private Boolean isMatch; 
            private Integer pid; 
            private String tid; 
            private Integer to; 
            private String val; 

            private Builder() {
            } 

            private Builder(KeyWord model) {
                this.cid = model.cid;
                this.customizeCode = model.customizeCode;
                this.from = model.from;
                this.isMatch = model.isMatch;
                this.pid = model.pid;
                this.tid = model.tid;
                this.to = model.to;
                this.val = model.val;
            } 

            /**
             * Cid.
             */
            public Builder cid(String cid) {
                this.cid = cid;
                return this;
            }

            /**
             * CustomizeCode.
             */
            public Builder customizeCode(String customizeCode) {
                this.customizeCode = customizeCode;
                return this;
            }

            /**
             * From.
             */
            public Builder from(Integer from) {
                this.from = from;
                return this;
            }

            /**
             * IsMatch.
             */
            public Builder isMatch(Boolean isMatch) {
                this.isMatch = isMatch;
                return this;
            }

            /**
             * Pid.
             */
            public Builder pid(Integer pid) {
                this.pid = pid;
                return this;
            }

            /**
             * Tid.
             */
            public Builder tid(String tid) {
                this.tid = tid;
                return this;
            }

            /**
             * To.
             */
            public Builder to(Integer to) {
                this.to = to;
                return this;
            }

            /**
             * Val.
             */
            public Builder val(String val) {
                this.val = val;
                return this;
            }

            public KeyWord build() {
                return new KeyWord(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetResultToReviewResponseBody} extends {@link TeaModel}
     *
     * <p>GetResultToReviewResponseBody</p>
     */
    public static class KeyWords extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("KeyWord")
        private java.util.List<KeyWord> keyWord;

        private KeyWords(Builder builder) {
            this.keyWord = builder.keyWord;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static KeyWords create() {
            return builder().build();
        }

        /**
         * @return keyWord
         */
        public java.util.List<KeyWord> getKeyWord() {
            return this.keyWord;
        }

        public static final class Builder {
            private java.util.List<KeyWord> keyWord; 

            private Builder() {
            } 

            private Builder(KeyWords model) {
                this.keyWord = model.keyWord;
            } 

            /**
             * KeyWord.
             */
            public Builder keyWord(java.util.List<KeyWord> keyWord) {
                this.keyWord = keyWord;
                return this;
            }

            public KeyWords build() {
                return new KeyWords(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetResultToReviewResponseBody} extends {@link TeaModel}
     *
     * <p>GetResultToReviewResponseBody</p>
     */
    public static class Phrase extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Begin")
        private Long begin;

        @com.aliyun.core.annotation.NameInMap("EmotionValue")
        private Integer emotionValue;

        @com.aliyun.core.annotation.NameInMap("End")
        private Long end;

        @com.aliyun.core.annotation.NameInMap("Identity")
        private String identity;

        @com.aliyun.core.annotation.NameInMap("Pid")
        private Integer pid;

        @com.aliyun.core.annotation.NameInMap("Role")
        private String role;

        @com.aliyun.core.annotation.NameInMap("Words")
        private String words;

        private Phrase(Builder builder) {
            this.begin = builder.begin;
            this.emotionValue = builder.emotionValue;
            this.end = builder.end;
            this.identity = builder.identity;
            this.pid = builder.pid;
            this.role = builder.role;
            this.words = builder.words;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Phrase create() {
            return builder().build();
        }

        /**
         * @return begin
         */
        public Long getBegin() {
            return this.begin;
        }

        /**
         * @return emotionValue
         */
        public Integer getEmotionValue() {
            return this.emotionValue;
        }

        /**
         * @return end
         */
        public Long getEnd() {
            return this.end;
        }

        /**
         * @return identity
         */
        public String getIdentity() {
            return this.identity;
        }

        /**
         * @return pid
         */
        public Integer getPid() {
            return this.pid;
        }

        /**
         * @return role
         */
        public String getRole() {
            return this.role;
        }

        /**
         * @return words
         */
        public String getWords() {
            return this.words;
        }

        public static final class Builder {
            private Long begin; 
            private Integer emotionValue; 
            private Long end; 
            private String identity; 
            private Integer pid; 
            private String role; 
            private String words; 

            private Builder() {
            } 

            private Builder(Phrase model) {
                this.begin = model.begin;
                this.emotionValue = model.emotionValue;
                this.end = model.end;
                this.identity = model.identity;
                this.pid = model.pid;
                this.role = model.role;
                this.words = model.words;
            } 

            /**
             * Begin.
             */
            public Builder begin(Long begin) {
                this.begin = begin;
                return this;
            }

            /**
             * EmotionValue.
             */
            public Builder emotionValue(Integer emotionValue) {
                this.emotionValue = emotionValue;
                return this;
            }

            /**
             * End.
             */
            public Builder end(Long end) {
                this.end = end;
                return this;
            }

            /**
             * Identity.
             */
            public Builder identity(String identity) {
                this.identity = identity;
                return this;
            }

            /**
             * Pid.
             */
            public Builder pid(Integer pid) {
                this.pid = pid;
                return this;
            }

            /**
             * Role.
             */
            public Builder role(String role) {
                this.role = role;
                return this;
            }

            /**
             * Words.
             */
            public Builder words(String words) {
                this.words = words;
                return this;
            }

            public Phrase build() {
                return new Phrase(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetResultToReviewResponseBody} extends {@link TeaModel}
     *
     * <p>GetResultToReviewResponseBody</p>
     */
    public static class ConditionHitInfo extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Cid")
        private Cid cid;

        @com.aliyun.core.annotation.NameInMap("KeyWords")
        private KeyWords keyWords;

        @com.aliyun.core.annotation.NameInMap("Phrase")
        private Phrase phrase;

        private ConditionHitInfo(Builder builder) {
            this.cid = builder.cid;
            this.keyWords = builder.keyWords;
            this.phrase = builder.phrase;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ConditionHitInfo create() {
            return builder().build();
        }

        /**
         * @return cid
         */
        public Cid getCid() {
            return this.cid;
        }

        /**
         * @return keyWords
         */
        public KeyWords getKeyWords() {
            return this.keyWords;
        }

        /**
         * @return phrase
         */
        public Phrase getPhrase() {
            return this.phrase;
        }

        public static final class Builder {
            private Cid cid; 
            private KeyWords keyWords; 
            private Phrase phrase; 

            private Builder() {
            } 

            private Builder(ConditionHitInfo model) {
                this.cid = model.cid;
                this.keyWords = model.keyWords;
                this.phrase = model.phrase;
            } 

            /**
             * Cid.
             */
            public Builder cid(Cid cid) {
                this.cid = cid;
                return this;
            }

            /**
             * KeyWords.
             */
            public Builder keyWords(KeyWords keyWords) {
                this.keyWords = keyWords;
                return this;
            }

            /**
             * Phrase.
             */
            public Builder phrase(Phrase phrase) {
                this.phrase = phrase;
                return this;
            }

            public ConditionHitInfo build() {
                return new ConditionHitInfo(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetResultToReviewResponseBody} extends {@link TeaModel}
     *
     * <p>GetResultToReviewResponseBody</p>
     */
    public static class ConditionHitInfoList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ConditionHitInfo")
        private java.util.List<ConditionHitInfo> conditionHitInfo;

        private ConditionHitInfoList(Builder builder) {
            this.conditionHitInfo = builder.conditionHitInfo;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ConditionHitInfoList create() {
            return builder().build();
        }

        /**
         * @return conditionHitInfo
         */
        public java.util.List<ConditionHitInfo> getConditionHitInfo() {
            return this.conditionHitInfo;
        }

        public static final class Builder {
            private java.util.List<ConditionHitInfo> conditionHitInfo; 

            private Builder() {
            } 

            private Builder(ConditionHitInfoList model) {
                this.conditionHitInfo = model.conditionHitInfo;
            } 

            /**
             * ConditionHitInfo.
             */
            public Builder conditionHitInfo(java.util.List<ConditionHitInfo> conditionHitInfo) {
                this.conditionHitInfo = conditionHitInfo;
                return this;
            }

            public ConditionHitInfoList build() {
                return new ConditionHitInfoList(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetResultToReviewResponseBody} extends {@link TeaModel}
     *
     * <p>GetResultToReviewResponseBody</p>
     */
    public static class SentenceReviewResults extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Changed")
        private Boolean changed;

        @com.aliyun.core.annotation.NameInMap("Cid")
        private Long cid;

        @com.aliyun.core.annotation.NameInMap("Comment")
        private String comment;

        @com.aliyun.core.annotation.NameInMap("HitStatus")
        private Integer hitStatus;

        @com.aliyun.core.annotation.NameInMap("OriginTaskId")
        private String originTaskId;

        @com.aliyun.core.annotation.NameInMap("OriginVid")
        private String originVid;

        @com.aliyun.core.annotation.NameInMap("Pid")
        private String pid;

        @com.aliyun.core.annotation.NameInMap("ReviewDimensionType")
        private String reviewDimensionType;

        @com.aliyun.core.annotation.NameInMap("Rid")
        private Long rid;

        @com.aliyun.core.annotation.NameInMap("Sid")
        private Long sid;

        private SentenceReviewResults(Builder builder) {
            this.changed = builder.changed;
            this.cid = builder.cid;
            this.comment = builder.comment;
            this.hitStatus = builder.hitStatus;
            this.originTaskId = builder.originTaskId;
            this.originVid = builder.originVid;
            this.pid = builder.pid;
            this.reviewDimensionType = builder.reviewDimensionType;
            this.rid = builder.rid;
            this.sid = builder.sid;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static SentenceReviewResults create() {
            return builder().build();
        }

        /**
         * @return changed
         */
        public Boolean getChanged() {
            return this.changed;
        }

        /**
         * @return cid
         */
        public Long getCid() {
            return this.cid;
        }

        /**
         * @return comment
         */
        public String getComment() {
            return this.comment;
        }

        /**
         * @return hitStatus
         */
        public Integer getHitStatus() {
            return this.hitStatus;
        }

        /**
         * @return originTaskId
         */
        public String getOriginTaskId() {
            return this.originTaskId;
        }

        /**
         * @return originVid
         */
        public String getOriginVid() {
            return this.originVid;
        }

        /**
         * @return pid
         */
        public String getPid() {
            return this.pid;
        }

        /**
         * @return reviewDimensionType
         */
        public String getReviewDimensionType() {
            return this.reviewDimensionType;
        }

        /**
         * @return rid
         */
        public Long getRid() {
            return this.rid;
        }

        /**
         * @return sid
         */
        public Long getSid() {
            return this.sid;
        }

        public static final class Builder {
            private Boolean changed; 
            private Long cid; 
            private String comment; 
            private Integer hitStatus; 
            private String originTaskId; 
            private String originVid; 
            private String pid; 
            private String reviewDimensionType; 
            private Long rid; 
            private Long sid; 

            private Builder() {
            } 

            private Builder(SentenceReviewResults model) {
                this.changed = model.changed;
                this.cid = model.cid;
                this.comment = model.comment;
                this.hitStatus = model.hitStatus;
                this.originTaskId = model.originTaskId;
                this.originVid = model.originVid;
                this.pid = model.pid;
                this.reviewDimensionType = model.reviewDimensionType;
                this.rid = model.rid;
                this.sid = model.sid;
            } 

            /**
             * Changed.
             */
            public Builder changed(Boolean changed) {
                this.changed = changed;
                return this;
            }

            /**
             * Cid.
             */
            public Builder cid(Long cid) {
                this.cid = cid;
                return this;
            }

            /**
             * Comment.
             */
            public Builder comment(String comment) {
                this.comment = comment;
                return this;
            }

            /**
             * HitStatus.
             */
            public Builder hitStatus(Integer hitStatus) {
                this.hitStatus = hitStatus;
                return this;
            }

            /**
             * OriginTaskId.
             */
            public Builder originTaskId(String originTaskId) {
                this.originTaskId = originTaskId;
                return this;
            }

            /**
             * OriginVid.
             */
            public Builder originVid(String originVid) {
                this.originVid = originVid;
                return this;
            }

            /**
             * Pid.
             */
            public Builder pid(String pid) {
                this.pid = pid;
                return this;
            }

            /**
             * ReviewDimensionType.
             */
            public Builder reviewDimensionType(String reviewDimensionType) {
                this.reviewDimensionType = reviewDimensionType;
                return this;
            }

            /**
             * Rid.
             */
            public Builder rid(Long rid) {
                this.rid = rid;
                return this;
            }

            /**
             * Sid.
             */
            public Builder sid(Long sid) {
                this.sid = sid;
                return this;
            }

            public SentenceReviewResults build() {
                return new SentenceReviewResults(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetResultToReviewResponseBody} extends {@link TeaModel}
     *
     * <p>GetResultToReviewResponseBody</p>
     */
    public static class ReviewInfoSentenceReviewResults extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("SentenceReviewResults")
        private java.util.List<SentenceReviewResults> sentenceReviewResults;

        private ReviewInfoSentenceReviewResults(Builder builder) {
            this.sentenceReviewResults = builder.sentenceReviewResults;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ReviewInfoSentenceReviewResults create() {
            return builder().build();
        }

        /**
         * @return sentenceReviewResults
         */
        public java.util.List<SentenceReviewResults> getSentenceReviewResults() {
            return this.sentenceReviewResults;
        }

        public static final class Builder {
            private java.util.List<SentenceReviewResults> sentenceReviewResults; 

            private Builder() {
            } 

            private Builder(ReviewInfoSentenceReviewResults model) {
                this.sentenceReviewResults = model.sentenceReviewResults;
            } 

            /**
             * SentenceReviewResults.
             */
            public Builder sentenceReviewResults(java.util.List<SentenceReviewResults> sentenceReviewResults) {
                this.sentenceReviewResults = sentenceReviewResults;
                return this;
            }

            public ReviewInfoSentenceReviewResults build() {
                return new ReviewInfoSentenceReviewResults(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetResultToReviewResponseBody} extends {@link TeaModel}
     *
     * <p>GetResultToReviewResponseBody</p>
     */
    public static class ReviewInfo extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Comment")
        private String comment;

        @com.aliyun.core.annotation.NameInMap("HitId")
        private String hitId;

        @com.aliyun.core.annotation.NameInMap("ReviewResult")
        private Integer reviewResult;

        @com.aliyun.core.annotation.NameInMap("ReviewTime")
        private String reviewTime;

        @com.aliyun.core.annotation.NameInMap("Reviewer")
        private String reviewer;

        @com.aliyun.core.annotation.NameInMap("Rid")
        private Long rid;

        @com.aliyun.core.annotation.NameInMap("SentenceReviewResults")
        private ReviewInfoSentenceReviewResults sentenceReviewResults;

        private ReviewInfo(Builder builder) {
            this.comment = builder.comment;
            this.hitId = builder.hitId;
            this.reviewResult = builder.reviewResult;
            this.reviewTime = builder.reviewTime;
            this.reviewer = builder.reviewer;
            this.rid = builder.rid;
            this.sentenceReviewResults = builder.sentenceReviewResults;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ReviewInfo create() {
            return builder().build();
        }

        /**
         * @return comment
         */
        public String getComment() {
            return this.comment;
        }

        /**
         * @return hitId
         */
        public String getHitId() {
            return this.hitId;
        }

        /**
         * @return reviewResult
         */
        public Integer getReviewResult() {
            return this.reviewResult;
        }

        /**
         * @return reviewTime
         */
        public String getReviewTime() {
            return this.reviewTime;
        }

        /**
         * @return reviewer
         */
        public String getReviewer() {
            return this.reviewer;
        }

        /**
         * @return rid
         */
        public Long getRid() {
            return this.rid;
        }

        /**
         * @return sentenceReviewResults
         */
        public ReviewInfoSentenceReviewResults getSentenceReviewResults() {
            return this.sentenceReviewResults;
        }

        public static final class Builder {
            private String comment; 
            private String hitId; 
            private Integer reviewResult; 
            private String reviewTime; 
            private String reviewer; 
            private Long rid; 
            private ReviewInfoSentenceReviewResults sentenceReviewResults; 

            private Builder() {
            } 

            private Builder(ReviewInfo model) {
                this.comment = model.comment;
                this.hitId = model.hitId;
                this.reviewResult = model.reviewResult;
                this.reviewTime = model.reviewTime;
                this.reviewer = model.reviewer;
                this.rid = model.rid;
                this.sentenceReviewResults = model.sentenceReviewResults;
            } 

            /**
             * Comment.
             */
            public Builder comment(String comment) {
                this.comment = comment;
                return this;
            }

            /**
             * HitId.
             */
            public Builder hitId(String hitId) {
                this.hitId = hitId;
                return this;
            }

            /**
             * ReviewResult.
             */
            public Builder reviewResult(Integer reviewResult) {
                this.reviewResult = reviewResult;
                return this;
            }

            /**
             * ReviewTime.
             */
            public Builder reviewTime(String reviewTime) {
                this.reviewTime = reviewTime;
                return this;
            }

            /**
             * Reviewer.
             */
            public Builder reviewer(String reviewer) {
                this.reviewer = reviewer;
                return this;
            }

            /**
             * Rid.
             */
            public Builder rid(Long rid) {
                this.rid = rid;
                return this;
            }

            /**
             * SentenceReviewResults.
             */
            public Builder sentenceReviewResults(ReviewInfoSentenceReviewResults sentenceReviewResults) {
                this.sentenceReviewResults = sentenceReviewResults;
                return this;
            }

            public ReviewInfo build() {
                return new ReviewInfo(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetResultToReviewResponseBody} extends {@link TeaModel}
     *
     * <p>GetResultToReviewResponseBody</p>
     */
    public static class HitRuleReviewInfo extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AutoReview")
        private Integer autoReview;

        @com.aliyun.core.annotation.NameInMap("ComplainHistories")
        private HitRuleReviewInfoComplainHistories complainHistories;

        @com.aliyun.core.annotation.NameInMap("Complainable")
        private Boolean complainable;

        @com.aliyun.core.annotation.NameInMap("ConditionHitInfoList")
        private ConditionHitInfoList conditionHitInfoList;

        @com.aliyun.core.annotation.NameInMap("MachineHitResult")
        private Integer machineHitResult;

        @com.aliyun.core.annotation.NameInMap("ReviewHitResult")
        private Integer reviewHitResult;

        @com.aliyun.core.annotation.NameInMap("ReviewInfo")
        private ReviewInfo reviewInfo;

        @com.aliyun.core.annotation.NameInMap("Rid")
        private Long rid;

        @com.aliyun.core.annotation.NameInMap("RuleName")
        private String ruleName;

        @com.aliyun.core.annotation.NameInMap("ScoreId")
        private Long scoreId;

        @com.aliyun.core.annotation.NameInMap("ScoreNum")
        private Integer scoreNum;

        @com.aliyun.core.annotation.NameInMap("ScoreSubId")
        private Long scoreSubId;

        @com.aliyun.core.annotation.NameInMap("ScoreSubName")
        private String scoreSubName;

        private HitRuleReviewInfo(Builder builder) {
            this.autoReview = builder.autoReview;
            this.complainHistories = builder.complainHistories;
            this.complainable = builder.complainable;
            this.conditionHitInfoList = builder.conditionHitInfoList;
            this.machineHitResult = builder.machineHitResult;
            this.reviewHitResult = builder.reviewHitResult;
            this.reviewInfo = builder.reviewInfo;
            this.rid = builder.rid;
            this.ruleName = builder.ruleName;
            this.scoreId = builder.scoreId;
            this.scoreNum = builder.scoreNum;
            this.scoreSubId = builder.scoreSubId;
            this.scoreSubName = builder.scoreSubName;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static HitRuleReviewInfo create() {
            return builder().build();
        }

        /**
         * @return autoReview
         */
        public Integer getAutoReview() {
            return this.autoReview;
        }

        /**
         * @return complainHistories
         */
        public HitRuleReviewInfoComplainHistories getComplainHistories() {
            return this.complainHistories;
        }

        /**
         * @return complainable
         */
        public Boolean getComplainable() {
            return this.complainable;
        }

        /**
         * @return conditionHitInfoList
         */
        public ConditionHitInfoList getConditionHitInfoList() {
            return this.conditionHitInfoList;
        }

        /**
         * @return machineHitResult
         */
        public Integer getMachineHitResult() {
            return this.machineHitResult;
        }

        /**
         * @return reviewHitResult
         */
        public Integer getReviewHitResult() {
            return this.reviewHitResult;
        }

        /**
         * @return reviewInfo
         */
        public ReviewInfo getReviewInfo() {
            return this.reviewInfo;
        }

        /**
         * @return rid
         */
        public Long getRid() {
            return this.rid;
        }

        /**
         * @return ruleName
         */
        public String getRuleName() {
            return this.ruleName;
        }

        /**
         * @return scoreId
         */
        public Long getScoreId() {
            return this.scoreId;
        }

        /**
         * @return scoreNum
         */
        public Integer getScoreNum() {
            return this.scoreNum;
        }

        /**
         * @return scoreSubId
         */
        public Long getScoreSubId() {
            return this.scoreSubId;
        }

        /**
         * @return scoreSubName
         */
        public String getScoreSubName() {
            return this.scoreSubName;
        }

        public static final class Builder {
            private Integer autoReview; 
            private HitRuleReviewInfoComplainHistories complainHistories; 
            private Boolean complainable; 
            private ConditionHitInfoList conditionHitInfoList; 
            private Integer machineHitResult; 
            private Integer reviewHitResult; 
            private ReviewInfo reviewInfo; 
            private Long rid; 
            private String ruleName; 
            private Long scoreId; 
            private Integer scoreNum; 
            private Long scoreSubId; 
            private String scoreSubName; 

            private Builder() {
            } 

            private Builder(HitRuleReviewInfo model) {
                this.autoReview = model.autoReview;
                this.complainHistories = model.complainHistories;
                this.complainable = model.complainable;
                this.conditionHitInfoList = model.conditionHitInfoList;
                this.machineHitResult = model.machineHitResult;
                this.reviewHitResult = model.reviewHitResult;
                this.reviewInfo = model.reviewInfo;
                this.rid = model.rid;
                this.ruleName = model.ruleName;
                this.scoreId = model.scoreId;
                this.scoreNum = model.scoreNum;
                this.scoreSubId = model.scoreSubId;
                this.scoreSubName = model.scoreSubName;
            } 

            /**
             * AutoReview.
             */
            public Builder autoReview(Integer autoReview) {
                this.autoReview = autoReview;
                return this;
            }

            /**
             * ComplainHistories.
             */
            public Builder complainHistories(HitRuleReviewInfoComplainHistories complainHistories) {
                this.complainHistories = complainHistories;
                return this;
            }

            /**
             * Complainable.
             */
            public Builder complainable(Boolean complainable) {
                this.complainable = complainable;
                return this;
            }

            /**
             * ConditionHitInfoList.
             */
            public Builder conditionHitInfoList(ConditionHitInfoList conditionHitInfoList) {
                this.conditionHitInfoList = conditionHitInfoList;
                return this;
            }

            /**
             * MachineHitResult.
             */
            public Builder machineHitResult(Integer machineHitResult) {
                this.machineHitResult = machineHitResult;
                return this;
            }

            /**
             * ReviewHitResult.
             */
            public Builder reviewHitResult(Integer reviewHitResult) {
                this.reviewHitResult = reviewHitResult;
                return this;
            }

            /**
             * ReviewInfo.
             */
            public Builder reviewInfo(ReviewInfo reviewInfo) {
                this.reviewInfo = reviewInfo;
                return this;
            }

            /**
             * Rid.
             */
            public Builder rid(Long rid) {
                this.rid = rid;
                return this;
            }

            /**
             * RuleName.
             */
            public Builder ruleName(String ruleName) {
                this.ruleName = ruleName;
                return this;
            }

            /**
             * ScoreId.
             */
            public Builder scoreId(Long scoreId) {
                this.scoreId = scoreId;
                return this;
            }

            /**
             * ScoreNum.
             */
            public Builder scoreNum(Integer scoreNum) {
                this.scoreNum = scoreNum;
                return this;
            }

            /**
             * ScoreSubId.
             */
            public Builder scoreSubId(Long scoreSubId) {
                this.scoreSubId = scoreSubId;
                return this;
            }

            /**
             * ScoreSubName.
             */
            public Builder scoreSubName(String scoreSubName) {
                this.scoreSubName = scoreSubName;
                return this;
            }

            public HitRuleReviewInfo build() {
                return new HitRuleReviewInfo(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetResultToReviewResponseBody} extends {@link TeaModel}
     *
     * <p>GetResultToReviewResponseBody</p>
     */
    public static class HitRuleReviewInfoList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("HitRuleReviewInfo")
        private java.util.List<HitRuleReviewInfo> hitRuleReviewInfo;

        private HitRuleReviewInfoList(Builder builder) {
            this.hitRuleReviewInfo = builder.hitRuleReviewInfo;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static HitRuleReviewInfoList create() {
            return builder().build();
        }

        /**
         * @return hitRuleReviewInfo
         */
        public java.util.List<HitRuleReviewInfo> getHitRuleReviewInfo() {
            return this.hitRuleReviewInfo;
        }

        public static final class Builder {
            private java.util.List<HitRuleReviewInfo> hitRuleReviewInfo; 

            private Builder() {
            } 

            private Builder(HitRuleReviewInfoList model) {
                this.hitRuleReviewInfo = model.hitRuleReviewInfo;
            } 

            /**
             * HitRuleReviewInfo.
             */
            public Builder hitRuleReviewInfo(java.util.List<HitRuleReviewInfo> hitRuleReviewInfo) {
                this.hitRuleReviewInfo = hitRuleReviewInfo;
                return this;
            }

            public HitRuleReviewInfoList build() {
                return new HitRuleReviewInfoList(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetResultToReviewResponseBody} extends {@link TeaModel}
     *
     * <p>GetResultToReviewResponseBody</p>
     */
    public static class ComplainHistoriesComplainHistories extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Comments")
        private String comments;

        @com.aliyun.core.annotation.NameInMap("OperationTime")
        private String operationTime;

        @com.aliyun.core.annotation.NameInMap("OperationType")
        private Integer operationType;

        @com.aliyun.core.annotation.NameInMap("Operator")
        private Long operator;

        @com.aliyun.core.annotation.NameInMap("OperatorName")
        private String operatorName;

        private ComplainHistoriesComplainHistories(Builder builder) {
            this.comments = builder.comments;
            this.operationTime = builder.operationTime;
            this.operationType = builder.operationType;
            this.operator = builder.operator;
            this.operatorName = builder.operatorName;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ComplainHistoriesComplainHistories create() {
            return builder().build();
        }

        /**
         * @return comments
         */
        public String getComments() {
            return this.comments;
        }

        /**
         * @return operationTime
         */
        public String getOperationTime() {
            return this.operationTime;
        }

        /**
         * @return operationType
         */
        public Integer getOperationType() {
            return this.operationType;
        }

        /**
         * @return operator
         */
        public Long getOperator() {
            return this.operator;
        }

        /**
         * @return operatorName
         */
        public String getOperatorName() {
            return this.operatorName;
        }

        public static final class Builder {
            private String comments; 
            private String operationTime; 
            private Integer operationType; 
            private Long operator; 
            private String operatorName; 

            private Builder() {
            } 

            private Builder(ComplainHistoriesComplainHistories model) {
                this.comments = model.comments;
                this.operationTime = model.operationTime;
                this.operationType = model.operationType;
                this.operator = model.operator;
                this.operatorName = model.operatorName;
            } 

            /**
             * Comments.
             */
            public Builder comments(String comments) {
                this.comments = comments;
                return this;
            }

            /**
             * OperationTime.
             */
            public Builder operationTime(String operationTime) {
                this.operationTime = operationTime;
                return this;
            }

            /**
             * OperationType.
             */
            public Builder operationType(Integer operationType) {
                this.operationType = operationType;
                return this;
            }

            /**
             * Operator.
             */
            public Builder operator(Long operator) {
                this.operator = operator;
                return this;
            }

            /**
             * OperatorName.
             */
            public Builder operatorName(String operatorName) {
                this.operatorName = operatorName;
                return this;
            }

            public ComplainHistoriesComplainHistories build() {
                return new ComplainHistoriesComplainHistories(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetResultToReviewResponseBody} extends {@link TeaModel}
     *
     * <p>GetResultToReviewResponseBody</p>
     */
    public static class ManualScoreInfoComplainHistories extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ComplainHistories")
        private java.util.List<ComplainHistoriesComplainHistories> complainHistories;

        private ManualScoreInfoComplainHistories(Builder builder) {
            this.complainHistories = builder.complainHistories;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ManualScoreInfoComplainHistories create() {
            return builder().build();
        }

        /**
         * @return complainHistories
         */
        public java.util.List<ComplainHistoriesComplainHistories> getComplainHistories() {
            return this.complainHistories;
        }

        public static final class Builder {
            private java.util.List<ComplainHistoriesComplainHistories> complainHistories; 

            private Builder() {
            } 

            private Builder(ManualScoreInfoComplainHistories model) {
                this.complainHistories = model.complainHistories;
            } 

            /**
             * ComplainHistories.
             */
            public Builder complainHistories(java.util.List<ComplainHistoriesComplainHistories> complainHistories) {
                this.complainHistories = complainHistories;
                return this;
            }

            public ManualScoreInfoComplainHistories build() {
                return new ManualScoreInfoComplainHistories(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetResultToReviewResponseBody} extends {@link TeaModel}
     *
     * <p>GetResultToReviewResponseBody</p>
     */
    public static class ManualScoreInfo extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ComplainHistories")
        private ManualScoreInfoComplainHistories complainHistories;

        @com.aliyun.core.annotation.NameInMap("Complainable")
        private Boolean complainable;

        @com.aliyun.core.annotation.NameInMap("Rid")
        private Long rid;

        @com.aliyun.core.annotation.NameInMap("RuleName")
        private String ruleName;

        @com.aliyun.core.annotation.NameInMap("ScoreId")
        private Long scoreId;

        @com.aliyun.core.annotation.NameInMap("ScoreNum")
        private Integer scoreNum;

        @com.aliyun.core.annotation.NameInMap("ScoreSubId")
        private Long scoreSubId;

        @com.aliyun.core.annotation.NameInMap("ScoreSubName")
        private String scoreSubName;

        private ManualScoreInfo(Builder builder) {
            this.complainHistories = builder.complainHistories;
            this.complainable = builder.complainable;
            this.rid = builder.rid;
            this.ruleName = builder.ruleName;
            this.scoreId = builder.scoreId;
            this.scoreNum = builder.scoreNum;
            this.scoreSubId = builder.scoreSubId;
            this.scoreSubName = builder.scoreSubName;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ManualScoreInfo create() {
            return builder().build();
        }

        /**
         * @return complainHistories
         */
        public ManualScoreInfoComplainHistories getComplainHistories() {
            return this.complainHistories;
        }

        /**
         * @return complainable
         */
        public Boolean getComplainable() {
            return this.complainable;
        }

        /**
         * @return rid
         */
        public Long getRid() {
            return this.rid;
        }

        /**
         * @return ruleName
         */
        public String getRuleName() {
            return this.ruleName;
        }

        /**
         * @return scoreId
         */
        public Long getScoreId() {
            return this.scoreId;
        }

        /**
         * @return scoreNum
         */
        public Integer getScoreNum() {
            return this.scoreNum;
        }

        /**
         * @return scoreSubId
         */
        public Long getScoreSubId() {
            return this.scoreSubId;
        }

        /**
         * @return scoreSubName
         */
        public String getScoreSubName() {
            return this.scoreSubName;
        }

        public static final class Builder {
            private ManualScoreInfoComplainHistories complainHistories; 
            private Boolean complainable; 
            private Long rid; 
            private String ruleName; 
            private Long scoreId; 
            private Integer scoreNum; 
            private Long scoreSubId; 
            private String scoreSubName; 

            private Builder() {
            } 

            private Builder(ManualScoreInfo model) {
                this.complainHistories = model.complainHistories;
                this.complainable = model.complainable;
                this.rid = model.rid;
                this.ruleName = model.ruleName;
                this.scoreId = model.scoreId;
                this.scoreNum = model.scoreNum;
                this.scoreSubId = model.scoreSubId;
                this.scoreSubName = model.scoreSubName;
            } 

            /**
             * ComplainHistories.
             */
            public Builder complainHistories(ManualScoreInfoComplainHistories complainHistories) {
                this.complainHistories = complainHistories;
                return this;
            }

            /**
             * Complainable.
             */
            public Builder complainable(Boolean complainable) {
                this.complainable = complainable;
                return this;
            }

            /**
             * Rid.
             */
            public Builder rid(Long rid) {
                this.rid = rid;
                return this;
            }

            /**
             * RuleName.
             */
            public Builder ruleName(String ruleName) {
                this.ruleName = ruleName;
                return this;
            }

            /**
             * ScoreId.
             */
            public Builder scoreId(Long scoreId) {
                this.scoreId = scoreId;
                return this;
            }

            /**
             * ScoreNum.
             */
            public Builder scoreNum(Integer scoreNum) {
                this.scoreNum = scoreNum;
                return this;
            }

            /**
             * ScoreSubId.
             */
            public Builder scoreSubId(Long scoreSubId) {
                this.scoreSubId = scoreSubId;
                return this;
            }

            /**
             * ScoreSubName.
             */
            public Builder scoreSubName(String scoreSubName) {
                this.scoreSubName = scoreSubName;
                return this;
            }

            public ManualScoreInfo build() {
                return new ManualScoreInfo(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetResultToReviewResponseBody} extends {@link TeaModel}
     *
     * <p>GetResultToReviewResponseBody</p>
     */
    public static class ManualScoreInfoList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ManualScoreInfo")
        private java.util.List<ManualScoreInfo> manualScoreInfo;

        private ManualScoreInfoList(Builder builder) {
            this.manualScoreInfo = builder.manualScoreInfo;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ManualScoreInfoList create() {
            return builder().build();
        }

        /**
         * @return manualScoreInfo
         */
        public java.util.List<ManualScoreInfo> getManualScoreInfo() {
            return this.manualScoreInfo;
        }

        public static final class Builder {
            private java.util.List<ManualScoreInfo> manualScoreInfo; 

            private Builder() {
            } 

            private Builder(ManualScoreInfoList model) {
                this.manualScoreInfo = model.manualScoreInfo;
            } 

            /**
             * ManualScoreInfo.
             */
            public Builder manualScoreInfo(java.util.List<ManualScoreInfo> manualScoreInfo) {
                this.manualScoreInfo = manualScoreInfo;
                return this;
            }

            public ManualScoreInfoList build() {
                return new ManualScoreInfoList(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetResultToReviewResponseBody} extends {@link TeaModel}
     *
     * <p>GetResultToReviewResponseBody</p>
     */
    public static class ReviewErrorRule extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Rid")
        private Long rid;

        private ReviewErrorRule(Builder builder) {
            this.rid = builder.rid;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ReviewErrorRule create() {
            return builder().build();
        }

        /**
         * @return rid
         */
        public Long getRid() {
            return this.rid;
        }

        public static final class Builder {
            private Long rid; 

            private Builder() {
            } 

            private Builder(ReviewErrorRule model) {
                this.rid = model.rid;
            } 

            /**
             * Rid.
             */
            public Builder rid(Long rid) {
                this.rid = rid;
                return this;
            }

            public ReviewErrorRule build() {
                return new ReviewErrorRule(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetResultToReviewResponseBody} extends {@link TeaModel}
     *
     * <p>GetResultToReviewResponseBody</p>
     */
    public static class ReviewHistoryReviewErrorRule extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("reviewErrorRule")
        private java.util.List<ReviewErrorRule> reviewErrorRule;

        private ReviewHistoryReviewErrorRule(Builder builder) {
            this.reviewErrorRule = builder.reviewErrorRule;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ReviewHistoryReviewErrorRule create() {
            return builder().build();
        }

        /**
         * @return reviewErrorRule
         */
        public java.util.List<ReviewErrorRule> getReviewErrorRule() {
            return this.reviewErrorRule;
        }

        public static final class Builder {
            private java.util.List<ReviewErrorRule> reviewErrorRule; 

            private Builder() {
            } 

            private Builder(ReviewHistoryReviewErrorRule model) {
                this.reviewErrorRule = model.reviewErrorRule;
            } 

            /**
             * reviewErrorRule.
             */
            public Builder reviewErrorRule(java.util.List<ReviewErrorRule> reviewErrorRule) {
                this.reviewErrorRule = reviewErrorRule;
                return this;
            }

            public ReviewHistoryReviewErrorRule build() {
                return new ReviewHistoryReviewErrorRule(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetResultToReviewResponseBody} extends {@link TeaModel}
     *
     * <p>GetResultToReviewResponseBody</p>
     */
    public static class ReviewRightRule extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("rid")
        private Long rid;

        @com.aliyun.core.annotation.NameInMap("ruleName")
        private String ruleName;

        private ReviewRightRule(Builder builder) {
            this.rid = builder.rid;
            this.ruleName = builder.ruleName;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ReviewRightRule create() {
            return builder().build();
        }

        /**
         * @return rid
         */
        public Long getRid() {
            return this.rid;
        }

        /**
         * @return ruleName
         */
        public String getRuleName() {
            return this.ruleName;
        }

        public static final class Builder {
            private Long rid; 
            private String ruleName; 

            private Builder() {
            } 

            private Builder(ReviewRightRule model) {
                this.rid = model.rid;
                this.ruleName = model.ruleName;
            } 

            /**
             * rid.
             */
            public Builder rid(Long rid) {
                this.rid = rid;
                return this;
            }

            /**
             * ruleName.
             */
            public Builder ruleName(String ruleName) {
                this.ruleName = ruleName;
                return this;
            }

            public ReviewRightRule build() {
                return new ReviewRightRule(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetResultToReviewResponseBody} extends {@link TeaModel}
     *
     * <p>GetResultToReviewResponseBody</p>
     */
    public static class ReviewHistoryReviewRightRule extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ReviewRightRule")
        private java.util.List<ReviewRightRule> reviewRightRule;

        private ReviewHistoryReviewRightRule(Builder builder) {
            this.reviewRightRule = builder.reviewRightRule;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ReviewHistoryReviewRightRule create() {
            return builder().build();
        }

        /**
         * @return reviewRightRule
         */
        public java.util.List<ReviewRightRule> getReviewRightRule() {
            return this.reviewRightRule;
        }

        public static final class Builder {
            private java.util.List<ReviewRightRule> reviewRightRule; 

            private Builder() {
            } 

            private Builder(ReviewHistoryReviewRightRule model) {
                this.reviewRightRule = model.reviewRightRule;
            } 

            /**
             * ReviewRightRule.
             */
            public Builder reviewRightRule(java.util.List<ReviewRightRule> reviewRightRule) {
                this.reviewRightRule = reviewRightRule;
                return this;
            }

            public ReviewHistoryReviewRightRule build() {
                return new ReviewHistoryReviewRightRule(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetResultToReviewResponseBody} extends {@link TeaModel}
     *
     * <p>GetResultToReviewResponseBody</p>
     */
    public static class ReviewHistory extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Comments")
        private String comments;

        @com.aliyun.core.annotation.NameInMap("ComplainResult")
        private Integer complainResult;

        @com.aliyun.core.annotation.NameInMap("OldScore")
        private Integer oldScore;

        @com.aliyun.core.annotation.NameInMap("Operator")
        private Long operator;

        @com.aliyun.core.annotation.NameInMap("OperatorName")
        private String operatorName;

        @com.aliyun.core.annotation.NameInMap("ReviewErrorRule")
        private ReviewHistoryReviewErrorRule reviewErrorRule;

        @com.aliyun.core.annotation.NameInMap("ReviewManagerType")
        private String reviewManagerType;

        @com.aliyun.core.annotation.NameInMap("ReviewResult")
        private Integer reviewResult;

        @com.aliyun.core.annotation.NameInMap("ReviewRightRule")
        private ReviewHistoryReviewRightRule reviewRightRule;

        @com.aliyun.core.annotation.NameInMap("Score")
        private Integer score;

        @com.aliyun.core.annotation.NameInMap("Time")
        private Long time;

        @com.aliyun.core.annotation.NameInMap("TimeStr")
        private String timeStr;

        @com.aliyun.core.annotation.NameInMap("Type")
        private Integer type;

        private ReviewHistory(Builder builder) {
            this.comments = builder.comments;
            this.complainResult = builder.complainResult;
            this.oldScore = builder.oldScore;
            this.operator = builder.operator;
            this.operatorName = builder.operatorName;
            this.reviewErrorRule = builder.reviewErrorRule;
            this.reviewManagerType = builder.reviewManagerType;
            this.reviewResult = builder.reviewResult;
            this.reviewRightRule = builder.reviewRightRule;
            this.score = builder.score;
            this.time = builder.time;
            this.timeStr = builder.timeStr;
            this.type = builder.type;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ReviewHistory create() {
            return builder().build();
        }

        /**
         * @return comments
         */
        public String getComments() {
            return this.comments;
        }

        /**
         * @return complainResult
         */
        public Integer getComplainResult() {
            return this.complainResult;
        }

        /**
         * @return oldScore
         */
        public Integer getOldScore() {
            return this.oldScore;
        }

        /**
         * @return operator
         */
        public Long getOperator() {
            return this.operator;
        }

        /**
         * @return operatorName
         */
        public String getOperatorName() {
            return this.operatorName;
        }

        /**
         * @return reviewErrorRule
         */
        public ReviewHistoryReviewErrorRule getReviewErrorRule() {
            return this.reviewErrorRule;
        }

        /**
         * @return reviewManagerType
         */
        public String getReviewManagerType() {
            return this.reviewManagerType;
        }

        /**
         * @return reviewResult
         */
        public Integer getReviewResult() {
            return this.reviewResult;
        }

        /**
         * @return reviewRightRule
         */
        public ReviewHistoryReviewRightRule getReviewRightRule() {
            return this.reviewRightRule;
        }

        /**
         * @return score
         */
        public Integer getScore() {
            return this.score;
        }

        /**
         * @return time
         */
        public Long getTime() {
            return this.time;
        }

        /**
         * @return timeStr
         */
        public String getTimeStr() {
            return this.timeStr;
        }

        /**
         * @return type
         */
        public Integer getType() {
            return this.type;
        }

        public static final class Builder {
            private String comments; 
            private Integer complainResult; 
            private Integer oldScore; 
            private Long operator; 
            private String operatorName; 
            private ReviewHistoryReviewErrorRule reviewErrorRule; 
            private String reviewManagerType; 
            private Integer reviewResult; 
            private ReviewHistoryReviewRightRule reviewRightRule; 
            private Integer score; 
            private Long time; 
            private String timeStr; 
            private Integer type; 

            private Builder() {
            } 

            private Builder(ReviewHistory model) {
                this.comments = model.comments;
                this.complainResult = model.complainResult;
                this.oldScore = model.oldScore;
                this.operator = model.operator;
                this.operatorName = model.operatorName;
                this.reviewErrorRule = model.reviewErrorRule;
                this.reviewManagerType = model.reviewManagerType;
                this.reviewResult = model.reviewResult;
                this.reviewRightRule = model.reviewRightRule;
                this.score = model.score;
                this.time = model.time;
                this.timeStr = model.timeStr;
                this.type = model.type;
            } 

            /**
             * Comments.
             */
            public Builder comments(String comments) {
                this.comments = comments;
                return this;
            }

            /**
             * ComplainResult.
             */
            public Builder complainResult(Integer complainResult) {
                this.complainResult = complainResult;
                return this;
            }

            /**
             * OldScore.
             */
            public Builder oldScore(Integer oldScore) {
                this.oldScore = oldScore;
                return this;
            }

            /**
             * Operator.
             */
            public Builder operator(Long operator) {
                this.operator = operator;
                return this;
            }

            /**
             * OperatorName.
             */
            public Builder operatorName(String operatorName) {
                this.operatorName = operatorName;
                return this;
            }

            /**
             * ReviewErrorRule.
             */
            public Builder reviewErrorRule(ReviewHistoryReviewErrorRule reviewErrorRule) {
                this.reviewErrorRule = reviewErrorRule;
                return this;
            }

            /**
             * ReviewManagerType.
             */
            public Builder reviewManagerType(String reviewManagerType) {
                this.reviewManagerType = reviewManagerType;
                return this;
            }

            /**
             * ReviewResult.
             */
            public Builder reviewResult(Integer reviewResult) {
                this.reviewResult = reviewResult;
                return this;
            }

            /**
             * ReviewRightRule.
             */
            public Builder reviewRightRule(ReviewHistoryReviewRightRule reviewRightRule) {
                this.reviewRightRule = reviewRightRule;
                return this;
            }

            /**
             * Score.
             */
            public Builder score(Integer score) {
                this.score = score;
                return this;
            }

            /**
             * Time.
             */
            public Builder time(Long time) {
                this.time = time;
                return this;
            }

            /**
             * TimeStr.
             */
            public Builder timeStr(String timeStr) {
                this.timeStr = timeStr;
                return this;
            }

            /**
             * Type.
             */
            public Builder type(Integer type) {
                this.type = type;
                return this;
            }

            public ReviewHistory build() {
                return new ReviewHistory(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetResultToReviewResponseBody} extends {@link TeaModel}
     *
     * <p>GetResultToReviewResponseBody</p>
     */
    public static class ReviewHistoryList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ReviewHistory")
        private java.util.List<ReviewHistory> reviewHistory;

        private ReviewHistoryList(Builder builder) {
            this.reviewHistory = builder.reviewHistory;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ReviewHistoryList create() {
            return builder().build();
        }

        /**
         * @return reviewHistory
         */
        public java.util.List<ReviewHistory> getReviewHistory() {
            return this.reviewHistory;
        }

        public static final class Builder {
            private java.util.List<ReviewHistory> reviewHistory; 

            private Builder() {
            } 

            private Builder(ReviewHistoryList model) {
                this.reviewHistory = model.reviewHistory;
            } 

            /**
             * ReviewHistory.
             */
            public Builder reviewHistory(java.util.List<ReviewHistory> reviewHistory) {
                this.reviewHistory = reviewHistory;
                return this;
            }

            public ReviewHistoryList build() {
                return new ReviewHistoryList(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetResultToReviewResponseBody} extends {@link TeaModel}
     *
     * <p>GetResultToReviewResponseBody</p>
     */
    public static class ReviewKeyIdList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ReviewKeyIdList")
        private java.util.List<Long> reviewKeyIdList;

        private ReviewKeyIdList(Builder builder) {
            this.reviewKeyIdList = builder.reviewKeyIdList;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ReviewKeyIdList create() {
            return builder().build();
        }

        /**
         * @return reviewKeyIdList
         */
        public java.util.List<Long> getReviewKeyIdList() {
            return this.reviewKeyIdList;
        }

        public static final class Builder {
            private java.util.List<Long> reviewKeyIdList; 

            private Builder() {
            } 

            private Builder(ReviewKeyIdList model) {
                this.reviewKeyIdList = model.reviewKeyIdList;
            } 

            /**
             * ReviewKeyIdList.
             */
            public Builder reviewKeyIdList(java.util.List<Long> reviewKeyIdList) {
                this.reviewKeyIdList = reviewKeyIdList;
                return this;
            }

            public ReviewKeyIdList build() {
                return new ReviewKeyIdList(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetResultToReviewResponseBody} extends {@link TeaModel}
     *
     * <p>GetResultToReviewResponseBody</p>
     */
    public static class ReviewTypeIdList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ReviewKeyIdList")
        private ReviewKeyIdList reviewKeyIdList;

        @com.aliyun.core.annotation.NameInMap("ReviewTypeId")
        private Long reviewTypeId;

        private ReviewTypeIdList(Builder builder) {
            this.reviewKeyIdList = builder.reviewKeyIdList;
            this.reviewTypeId = builder.reviewTypeId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ReviewTypeIdList create() {
            return builder().build();
        }

        /**
         * @return reviewKeyIdList
         */
        public ReviewKeyIdList getReviewKeyIdList() {
            return this.reviewKeyIdList;
        }

        /**
         * @return reviewTypeId
         */
        public Long getReviewTypeId() {
            return this.reviewTypeId;
        }

        public static final class Builder {
            private ReviewKeyIdList reviewKeyIdList; 
            private Long reviewTypeId; 

            private Builder() {
            } 

            private Builder(ReviewTypeIdList model) {
                this.reviewKeyIdList = model.reviewKeyIdList;
                this.reviewTypeId = model.reviewTypeId;
            } 

            /**
             * ReviewKeyIdList.
             */
            public Builder reviewKeyIdList(ReviewKeyIdList reviewKeyIdList) {
                this.reviewKeyIdList = reviewKeyIdList;
                return this;
            }

            /**
             * ReviewTypeId.
             */
            public Builder reviewTypeId(Long reviewTypeId) {
                this.reviewTypeId = reviewTypeId;
                return this;
            }

            public ReviewTypeIdList build() {
                return new ReviewTypeIdList(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetResultToReviewResponseBody} extends {@link TeaModel}
     *
     * <p>GetResultToReviewResponseBody</p>
     */
    public static class DataReviewTypeIdList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ReviewTypeIdList")
        private java.util.List<ReviewTypeIdList> reviewTypeIdList;

        private DataReviewTypeIdList(Builder builder) {
            this.reviewTypeIdList = builder.reviewTypeIdList;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static DataReviewTypeIdList create() {
            return builder().build();
        }

        /**
         * @return reviewTypeIdList
         */
        public java.util.List<ReviewTypeIdList> getReviewTypeIdList() {
            return this.reviewTypeIdList;
        }

        public static final class Builder {
            private java.util.List<ReviewTypeIdList> reviewTypeIdList; 

            private Builder() {
            } 

            private Builder(DataReviewTypeIdList model) {
                this.reviewTypeIdList = model.reviewTypeIdList;
            } 

            /**
             * ReviewTypeIdList.
             */
            public Builder reviewTypeIdList(java.util.List<ReviewTypeIdList> reviewTypeIdList) {
                this.reviewTypeIdList = reviewTypeIdList;
                return this;
            }

            public DataReviewTypeIdList build() {
                return new DataReviewTypeIdList(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetResultToReviewResponseBody} extends {@link TeaModel}
     *
     * <p>GetResultToReviewResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ArtificialScore")
        private Float artificialScore;

        @com.aliyun.core.annotation.NameInMap("AudioScheme")
        private String audioScheme;

        @com.aliyun.core.annotation.NameInMap("AudioURL")
        private String audioURL;

        @com.aliyun.core.annotation.NameInMap("Comments")
        private String comments;

        @com.aliyun.core.annotation.NameInMap("Dialogues")
        private Dialogues dialogues;

        @com.aliyun.core.annotation.NameInMap("FileId")
        private String fileId;

        @com.aliyun.core.annotation.NameInMap("FileMergeName")
        private String fileMergeName;

        @com.aliyun.core.annotation.NameInMap("HitRuleReviewInfoList")
        private HitRuleReviewInfoList hitRuleReviewInfoList;

        @com.aliyun.core.annotation.NameInMap("ManualScoreInfoList")
        private ManualScoreInfoList manualScoreInfoList;

        @com.aliyun.core.annotation.NameInMap("ReviewHistoryList")
        private ReviewHistoryList reviewHistoryList;

        @com.aliyun.core.annotation.NameInMap("ReviewTypeIdList")
        private DataReviewTypeIdList reviewTypeIdList;

        @com.aliyun.core.annotation.NameInMap("SmartCheckScore")
        private Float smartCheckScore;

        @com.aliyun.core.annotation.NameInMap("Status")
        private Integer status;

        @com.aliyun.core.annotation.NameInMap("TotalScore")
        private Integer totalScore;

        @com.aliyun.core.annotation.NameInMap("Vid")
        private String vid;

        private Data(Builder builder) {
            this.artificialScore = builder.artificialScore;
            this.audioScheme = builder.audioScheme;
            this.audioURL = builder.audioURL;
            this.comments = builder.comments;
            this.dialogues = builder.dialogues;
            this.fileId = builder.fileId;
            this.fileMergeName = builder.fileMergeName;
            this.hitRuleReviewInfoList = builder.hitRuleReviewInfoList;
            this.manualScoreInfoList = builder.manualScoreInfoList;
            this.reviewHistoryList = builder.reviewHistoryList;
            this.reviewTypeIdList = builder.reviewTypeIdList;
            this.smartCheckScore = builder.smartCheckScore;
            this.status = builder.status;
            this.totalScore = builder.totalScore;
            this.vid = builder.vid;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return artificialScore
         */
        public Float getArtificialScore() {
            return this.artificialScore;
        }

        /**
         * @return audioScheme
         */
        public String getAudioScheme() {
            return this.audioScheme;
        }

        /**
         * @return audioURL
         */
        public String getAudioURL() {
            return this.audioURL;
        }

        /**
         * @return comments
         */
        public String getComments() {
            return this.comments;
        }

        /**
         * @return dialogues
         */
        public Dialogues getDialogues() {
            return this.dialogues;
        }

        /**
         * @return fileId
         */
        public String getFileId() {
            return this.fileId;
        }

        /**
         * @return fileMergeName
         */
        public String getFileMergeName() {
            return this.fileMergeName;
        }

        /**
         * @return hitRuleReviewInfoList
         */
        public HitRuleReviewInfoList getHitRuleReviewInfoList() {
            return this.hitRuleReviewInfoList;
        }

        /**
         * @return manualScoreInfoList
         */
        public ManualScoreInfoList getManualScoreInfoList() {
            return this.manualScoreInfoList;
        }

        /**
         * @return reviewHistoryList
         */
        public ReviewHistoryList getReviewHistoryList() {
            return this.reviewHistoryList;
        }

        /**
         * @return reviewTypeIdList
         */
        public DataReviewTypeIdList getReviewTypeIdList() {
            return this.reviewTypeIdList;
        }

        /**
         * @return smartCheckScore
         */
        public Float getSmartCheckScore() {
            return this.smartCheckScore;
        }

        /**
         * @return status
         */
        public Integer getStatus() {
            return this.status;
        }

        /**
         * @return totalScore
         */
        public Integer getTotalScore() {
            return this.totalScore;
        }

        /**
         * @return vid
         */
        public String getVid() {
            return this.vid;
        }

        public static final class Builder {
            private Float artificialScore; 
            private String audioScheme; 
            private String audioURL; 
            private String comments; 
            private Dialogues dialogues; 
            private String fileId; 
            private String fileMergeName; 
            private HitRuleReviewInfoList hitRuleReviewInfoList; 
            private ManualScoreInfoList manualScoreInfoList; 
            private ReviewHistoryList reviewHistoryList; 
            private DataReviewTypeIdList reviewTypeIdList; 
            private Float smartCheckScore; 
            private Integer status; 
            private Integer totalScore; 
            private String vid; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.artificialScore = model.artificialScore;
                this.audioScheme = model.audioScheme;
                this.audioURL = model.audioURL;
                this.comments = model.comments;
                this.dialogues = model.dialogues;
                this.fileId = model.fileId;
                this.fileMergeName = model.fileMergeName;
                this.hitRuleReviewInfoList = model.hitRuleReviewInfoList;
                this.manualScoreInfoList = model.manualScoreInfoList;
                this.reviewHistoryList = model.reviewHistoryList;
                this.reviewTypeIdList = model.reviewTypeIdList;
                this.smartCheckScore = model.smartCheckScore;
                this.status = model.status;
                this.totalScore = model.totalScore;
                this.vid = model.vid;
            } 

            /**
             * <p>The manual review score.</p>
             * 
             * <strong>example:</strong>
             * <p>100</p>
             */
            public Builder artificialScore(Float artificialScore) {
                this.artificialScore = artificialScore;
                return this;
            }

            /**
             * <p>The protocol of the audio URL. Valid values: http and https.</p>
             * 
             * <strong>example:</strong>
             * <p>https</p>
             */
            public Builder audioScheme(String audioScheme) {
                this.audioScheme = audioScheme;
                return this;
            }

            /**
             * <p>The audio URL. This value does not include http:// or https:// and forms a complete URL with AudioScheme.</p>
             * 
             * <strong>example:</strong>
             * <p>sca-ccc-test.oss-cn-beijing.aliyuncs.com/xxxxx</p>
             */
            public Builder audioURL(String audioURL) {
                this.audioURL = audioURL;
                return this;
            }

            /**
             * <p>The review comments.</p>
             * 
             * <strong>example:</strong>
             * <p>Approved</p>
             */
            public Builder comments(String comments) {
                this.comments = comments;
                return this;
            }

            /**
             * Dialogues.
             */
            public Builder dialogues(Dialogues dialogues) {
                this.dialogues = dialogues;
                return this;
            }

            /**
             * <p>The file ID.</p>
             * 
             * <strong>example:</strong>
             * <p>e790e6c919d84b82b64ee*****</p>
             */
            public Builder fileId(String fileId) {
                this.fileId = fileId;
                return this;
            }

            /**
             * <p>The file name.</p>
             * 
             * <strong>example:</strong>
             * <p>xxx.wav</p>
             */
            public Builder fileMergeName(String fileMergeName) {
                this.fileMergeName = fileMergeName;
                return this;
            }

            /**
             * HitRuleReviewInfoList.
             */
            public Builder hitRuleReviewInfoList(HitRuleReviewInfoList hitRuleReviewInfoList) {
                this.hitRuleReviewInfoList = hitRuleReviewInfoList;
                return this;
            }

            /**
             * ManualScoreInfoList.
             */
            public Builder manualScoreInfoList(ManualScoreInfoList manualScoreInfoList) {
                this.manualScoreInfoList = manualScoreInfoList;
                return this;
            }

            /**
             * ReviewHistoryList.
             */
            public Builder reviewHistoryList(ReviewHistoryList reviewHistoryList) {
                this.reviewHistoryList = reviewHistoryList;
                return this;
            }

            /**
             * ReviewTypeIdList.
             */
            public Builder reviewTypeIdList(DataReviewTypeIdList reviewTypeIdList) {
                this.reviewTypeIdList = reviewTypeIdList;
                return this;
            }

            /**
             * <p>The automated check score.</p>
             * 
             * <strong>example:</strong>
             * <p>100</p>
             */
            public Builder smartCheckScore(Float smartCheckScore) {
                this.smartCheckScore = smartCheckScore;
                return this;
            }

            /**
             * <p>The current status of the task. You can use this field to determine whether the task is complete. Valid values:</p>
             * <ul>
             * <li>0: The task is not complete.</li>
             * <li>1: The task is complete.
             * Any other value indicates an error.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder status(Integer status) {
                this.status = status;
                return this;
            }

            /**
             * <p>The quality inspection score.</p>
             * 
             * <strong>example:</strong>
             * <p>99</p>
             */
            public Builder totalScore(Integer totalScore) {
                this.totalScore = totalScore;
                return this;
            }

            /**
             * <p>The file ID.</p>
             * 
             * <strong>example:</strong>
             * <p>6fa76916-3ce6-45d8-ac64-01b7f31***</p>
             */
            public Builder vid(String vid) {
                this.vid = vid;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
