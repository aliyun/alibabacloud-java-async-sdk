// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.green20220302.models;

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
 * {@link TextModerationPlusResponseBody} extends {@link TeaModel}
 *
 * <p>TextModerationPlusResponseBody</p>
 */
public class TextModerationPlusResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Code")
    private Integer code;

    @com.aliyun.core.annotation.NameInMap("Data")
    private Data data;

    @com.aliyun.core.annotation.NameInMap("Message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    private TextModerationPlusResponseBody(Builder builder) {
        this.code = builder.code;
        this.data = builder.data;
        this.message = builder.message;
        this.requestId = builder.requestId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static TextModerationPlusResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return code
     */
    public Integer getCode() {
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

    public static final class Builder {
        private Integer code; 
        private Data data; 
        private String message; 
        private String requestId; 

        private Builder() {
        } 

        private Builder(TextModerationPlusResponseBody model) {
            this.code = model.code;
            this.data = model.data;
            this.message = model.message;
            this.requestId = model.requestId;
        } 

        /**
         * <p>The return code. A value of 200 indicates success.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder code(Integer code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The moderation result data.</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The error message.</p>
         * 
         * <strong>example:</strong>
         * <p>OK</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>Id of the request</p>
         * 
         * <strong>example:</strong>
         * <p>AAAAAA-BBBB-CCCCC-DDDD-EEEEEEEE****</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        public TextModerationPlusResponseBody build() {
            return new TextModerationPlusResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link TextModerationPlusResponseBody} extends {@link TeaModel}
     *
     * <p>TextModerationPlusResponseBody</p>
     */
    public static class Advice extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Answer")
        private String answer;

        @com.aliyun.core.annotation.NameInMap("HitLabel")
        private String hitLabel;

        @com.aliyun.core.annotation.NameInMap("HitLibName")
        private String hitLibName;

        private Advice(Builder builder) {
            this.answer = builder.answer;
            this.hitLabel = builder.hitLabel;
            this.hitLibName = builder.hitLibName;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Advice create() {
            return builder().build();
        }

        /**
         * @return answer
         */
        public String getAnswer() {
            return this.answer;
        }

        /**
         * @return hitLabel
         */
        public String getHitLabel() {
            return this.hitLabel;
        }

        /**
         * @return hitLibName
         */
        public String getHitLibName() {
            return this.hitLibName;
        }

        public static final class Builder {
            private String answer; 
            private String hitLabel; 
            private String hitLibName; 

            private Builder() {
            } 

            private Builder(Advice model) {
                this.answer = model.answer;
                this.hitLabel = model.hitLabel;
                this.hitLibName = model.hitLibName;
            } 

            /**
             * <p>The answer.</p>
             * 
             * <strong>example:</strong>
             * <p>This is a sample answer</p>
             */
            public Builder answer(String answer) {
                this.answer = answer;
                return this;
            }

            /**
             * <p>The matched label.</p>
             * 
             * <strong>example:</strong>
             * <p>inappropriate_profanity</p>
             */
            public Builder hitLabel(String hitLabel) {
                this.hitLabel = hitLabel;
                return this;
            }

            /**
             * <p>The name of the matched library.</p>
             * 
             * <strong>example:</strong>
             * <p>Sample keyword dictionary</p>
             */
            public Builder hitLibName(String hitLibName) {
                this.hitLibName = hitLibName;
                return this;
            }

            public Advice build() {
                return new Advice(this);
            } 

        } 

    }
    /**
     * 
     * {@link TextModerationPlusResponseBody} extends {@link TeaModel}
     *
     * <p>TextModerationPlusResponseBody</p>
     */
    public static class AttackResult extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AttackLevel")
        private String attackLevel;

        @com.aliyun.core.annotation.NameInMap("Confidence")
        private Float confidence;

        @com.aliyun.core.annotation.NameInMap("Description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("Label")
        private String label;

        private AttackResult(Builder builder) {
            this.attackLevel = builder.attackLevel;
            this.confidence = builder.confidence;
            this.description = builder.description;
            this.label = builder.label;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static AttackResult create() {
            return builder().build();
        }

        /**
         * @return attackLevel
         */
        public String getAttackLevel() {
            return this.attackLevel;
        }

        /**
         * @return confidence
         */
        public Float getConfidence() {
            return this.confidence;
        }

        /**
         * @return description
         */
        public String getDescription() {
            return this.description;
        }

        /**
         * @return label
         */
        public String getLabel() {
            return this.label;
        }

        public static final class Builder {
            private String attackLevel; 
            private Float confidence; 
            private String description; 
            private String label; 

            private Builder() {
            } 

            private Builder(AttackResult model) {
                this.attackLevel = model.attackLevel;
                this.confidence = model.confidence;
                this.description = model.description;
                this.label = model.label;
            } 

            /**
             * <p>The attack level.</p>
             * 
             * <strong>example:</strong>
             * <p>none</p>
             */
            public Builder attackLevel(String attackLevel) {
                this.attackLevel = attackLevel;
                return this;
            }

            /**
             * <p>The confidence score.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder confidence(Float confidence) {
                this.confidence = confidence;
                return this;
            }

            /**
             * <p>The description.</p>
             * 
             * <strong>example:</strong>
             * <p>safe</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>The label.</p>
             * 
             * <strong>example:</strong>
             * <p>safe</p>
             */
            public Builder label(String label) {
                this.label = label;
                return this;
            }

            public AttackResult build() {
                return new AttackResult(this);
            } 

        } 

    }
    /**
     * 
     * {@link TextModerationPlusResponseBody} extends {@link TeaModel}
     *
     * <p>TextModerationPlusResponseBody</p>
     */
    public static class LlmContent extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("OutputText")
        private String outputText;

        private LlmContent(Builder builder) {
            this.outputText = builder.outputText;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static LlmContent create() {
            return builder().build();
        }

        /**
         * @return outputText
         */
        public String getOutputText() {
            return this.outputText;
        }

        public static final class Builder {
            private String outputText; 

            private Builder() {
            } 

            private Builder(LlmContent model) {
                this.outputText = model.outputText;
            } 

            /**
             * <p>The output content.</p>
             * 
             * <strong>example:</strong>
             * <p>Normal. The text contains no risky content</p>
             */
            public Builder outputText(String outputText) {
                this.outputText = outputText;
                return this;
            }

            public LlmContent build() {
                return new LlmContent(this);
            } 

        } 

    }
    /**
     * 
     * {@link TextModerationPlusResponseBody} extends {@link TeaModel}
     *
     * <p>TextModerationPlusResponseBody</p>
     */
    public static class Ext extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("LlmContent")
        private LlmContent llmContent;

        private Ext(Builder builder) {
            this.llmContent = builder.llmContent;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Ext create() {
            return builder().build();
        }

        /**
         * @return llmContent
         */
        public LlmContent getLlmContent() {
            return this.llmContent;
        }

        public static final class Builder {
            private LlmContent llmContent; 

            private Builder() {
            } 

            private Builder(Ext model) {
                this.llmContent = model.llmContent;
            } 

            /**
             * <p>The output content of the large language model.</p>
             */
            public Builder llmContent(LlmContent llmContent) {
                this.llmContent = llmContent;
                return this;
            }

            public Ext build() {
                return new Ext(this);
            } 

        } 

    }
    /**
     * 
     * {@link TextModerationPlusResponseBody} extends {@link TeaModel}
     *
     * <p>TextModerationPlusResponseBody</p>
     */
    public static class CustomizedHit extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("KeyWords")
        private String keyWords;

        @com.aliyun.core.annotation.NameInMap("LibName")
        private String libName;

        private CustomizedHit(Builder builder) {
            this.keyWords = builder.keyWords;
            this.libName = builder.libName;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static CustomizedHit create() {
            return builder().build();
        }

        /**
         * @return keyWords
         */
        public String getKeyWords() {
            return this.keyWords;
        }

        /**
         * @return libName
         */
        public String getLibName() {
            return this.libName;
        }

        public static final class Builder {
            private String keyWords; 
            private String libName; 

            private Builder() {
            } 

            private Builder(CustomizedHit model) {
                this.keyWords = model.keyWords;
                this.libName = model.libName;
            } 

            /**
             * <p>The matched keywords, separated by commas.</p>
             * 
             * <strong>example:</strong>
             * <p>Custom keywords</p>
             */
            public Builder keyWords(String keyWords) {
                this.keyWords = keyWords;
                return this;
            }

            /**
             * <p>The name of the library.</p>
             * 
             * <strong>example:</strong>
             * <p>Test dictionary</p>
             */
            public Builder libName(String libName) {
                this.libName = libName;
                return this;
            }

            public CustomizedHit build() {
                return new CustomizedHit(this);
            } 

        } 

    }
    /**
     * 
     * {@link TextModerationPlusResponseBody} extends {@link TeaModel}
     *
     * <p>TextModerationPlusResponseBody</p>
     */
    public static class RiskPositions extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("EndPos")
        private Integer endPos;

        @com.aliyun.core.annotation.NameInMap("RiskWord")
        private String riskWord;

        @com.aliyun.core.annotation.NameInMap("StartPos")
        private Integer startPos;

        private RiskPositions(Builder builder) {
            this.endPos = builder.endPos;
            this.riskWord = builder.riskWord;
            this.startPos = builder.startPos;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static RiskPositions create() {
            return builder().build();
        }

        /**
         * @return endPos
         */
        public Integer getEndPos() {
            return this.endPos;
        }

        /**
         * @return riskWord
         */
        public String getRiskWord() {
            return this.riskWord;
        }

        /**
         * @return startPos
         */
        public Integer getStartPos() {
            return this.startPos;
        }

        public static final class Builder {
            private Integer endPos; 
            private String riskWord; 
            private Integer startPos; 

            private Builder() {
            } 

            private Builder(RiskPositions model) {
                this.endPos = model.endPos;
                this.riskWord = model.riskWord;
                this.startPos = model.startPos;
            } 

            /**
             * <p>The end position of the sensitive word.</p>
             * 
             * <strong>example:</strong>
             * <p>6</p>
             */
            public Builder endPos(Integer endPos) {
                this.endPos = endPos;
                return this;
            }

            /**
             * <p>The violating keyword.</p>
             * 
             * <strong>example:</strong>
             * <p>Word A</p>
             */
            public Builder riskWord(String riskWord) {
                this.riskWord = riskWord;
                return this;
            }

            /**
             * <p>The start position of the sensitive word.</p>
             * 
             * <strong>example:</strong>
             * <p>4</p>
             */
            public Builder startPos(Integer startPos) {
                this.startPos = startPos;
                return this;
            }

            public RiskPositions build() {
                return new RiskPositions(this);
            } 

        } 

    }
    /**
     * 
     * {@link TextModerationPlusResponseBody} extends {@link TeaModel}
     *
     * <p>TextModerationPlusResponseBody</p>
     */
    public static class Result extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Confidence")
        private Float confidence;

        @com.aliyun.core.annotation.NameInMap("CustomizedHit")
        private java.util.List<CustomizedHit> customizedHit;

        @com.aliyun.core.annotation.NameInMap("Description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("Label")
        private String label;

        @com.aliyun.core.annotation.NameInMap("RiskPositions")
        private java.util.List<RiskPositions> riskPositions;

        @com.aliyun.core.annotation.NameInMap("RiskWords")
        private String riskWords;

        private Result(Builder builder) {
            this.confidence = builder.confidence;
            this.customizedHit = builder.customizedHit;
            this.description = builder.description;
            this.label = builder.label;
            this.riskPositions = builder.riskPositions;
            this.riskWords = builder.riskWords;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Result create() {
            return builder().build();
        }

        /**
         * @return confidence
         */
        public Float getConfidence() {
            return this.confidence;
        }

        /**
         * @return customizedHit
         */
        public java.util.List<CustomizedHit> getCustomizedHit() {
            return this.customizedHit;
        }

        /**
         * @return description
         */
        public String getDescription() {
            return this.description;
        }

        /**
         * @return label
         */
        public String getLabel() {
            return this.label;
        }

        /**
         * @return riskPositions
         */
        public java.util.List<RiskPositions> getRiskPositions() {
            return this.riskPositions;
        }

        /**
         * @return riskWords
         */
        public String getRiskWords() {
            return this.riskWords;
        }

        public static final class Builder {
            private Float confidence; 
            private java.util.List<CustomizedHit> customizedHit; 
            private String description; 
            private String label; 
            private java.util.List<RiskPositions> riskPositions; 
            private String riskWords; 

            private Builder() {
            } 

            private Builder(Result model) {
                this.confidence = model.confidence;
                this.customizedHit = model.customizedHit;
                this.description = model.description;
                this.label = model.label;
                this.riskPositions = model.riskPositions;
                this.riskWords = model.riskWords;
            } 

            /**
             * <p>The confidence score. Valid values: 0 to 100. The score is accurate to two decimal places.</p>
             * 
             * <strong>example:</strong>
             * <p>81.22</p>
             */
            public Builder confidence(Float confidence) {
                this.confidence = confidence;
                return this;
            }

            /**
             * <p>The custom keyword matches.</p>
             */
            public Builder customizedHit(java.util.List<CustomizedHit> customizedHit) {
                this.customizedHit = customizedHit;
                return this;
            }

            /**
             * <p>The label description.</p>
             * 
             * <strong>example:</strong>
             * <p>No risk detected</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>The label.</p>
             * 
             * <strong>example:</strong>
             * <p>porn</p>
             */
            public Builder label(String label) {
                this.label = label;
                return this;
            }

            /**
             * <p>The position information of risk words.</p>
             */
            public Builder riskPositions(java.util.List<RiskPositions> riskPositions) {
                this.riskPositions = riskPositions;
                return this;
            }

            /**
             * <p>The matched risk keywords.</p>
             * 
             * <strong>example:</strong>
             * <p>Word A, Word B</p>
             */
            public Builder riskWords(String riskWords) {
                this.riskWords = riskWords;
                return this;
            }

            public Result build() {
                return new Result(this);
            } 

        } 

    }
    /**
     * 
     * {@link TextModerationPlusResponseBody} extends {@link TeaModel}
     *
     * <p>TextModerationPlusResponseBody</p>
     */
    public static class SensitiveResult extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("Label")
        private String label;

        @com.aliyun.core.annotation.NameInMap("SensitiveData")
        private java.util.List<String> sensitiveData;

        @com.aliyun.core.annotation.NameInMap("SensitiveLevel")
        private String sensitiveLevel;

        private SensitiveResult(Builder builder) {
            this.description = builder.description;
            this.label = builder.label;
            this.sensitiveData = builder.sensitiveData;
            this.sensitiveLevel = builder.sensitiveLevel;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static SensitiveResult create() {
            return builder().build();
        }

        /**
         * @return description
         */
        public String getDescription() {
            return this.description;
        }

        /**
         * @return label
         */
        public String getLabel() {
            return this.label;
        }

        /**
         * @return sensitiveData
         */
        public java.util.List<String> getSensitiveData() {
            return this.sensitiveData;
        }

        /**
         * @return sensitiveLevel
         */
        public String getSensitiveLevel() {
            return this.sensitiveLevel;
        }

        public static final class Builder {
            private String description; 
            private String label; 
            private java.util.List<String> sensitiveData; 
            private String sensitiveLevel; 

            private Builder() {
            } 

            private Builder(SensitiveResult model) {
                this.description = model.description;
                this.label = model.label;
                this.sensitiveData = model.sensitiveData;
                this.sensitiveLevel = model.sensitiveLevel;
            } 

            /**
             * <p>The description.</p>
             * 
             * <strong>example:</strong>
             * <p>Province</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>The label.</p>
             * 
             * <strong>example:</strong>
             * <p>1234</p>
             */
            public Builder label(String label) {
                this.label = label;
                return this;
            }

            /**
             * <p>The list of sensitive data.</p>
             */
            public Builder sensitiveData(java.util.List<String> sensitiveData) {
                this.sensitiveData = sensitiveData;
                return this;
            }

            /**
             * <p>The sensitivity level.</p>
             * 
             * <strong>example:</strong>
             * <p>S1</p>
             */
            public Builder sensitiveLevel(String sensitiveLevel) {
                this.sensitiveLevel = sensitiveLevel;
                return this;
            }

            public SensitiveResult build() {
                return new SensitiveResult(this);
            } 

        } 

    }
    /**
     * 
     * {@link TextModerationPlusResponseBody} extends {@link TeaModel}
     *
     * <p>TextModerationPlusResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AccountId")
        private String accountId;

        @com.aliyun.core.annotation.NameInMap("Advice")
        private java.util.List<Advice> advice;

        @com.aliyun.core.annotation.NameInMap("AttackLevel")
        private String attackLevel;

        @com.aliyun.core.annotation.NameInMap("AttackResult")
        private java.util.List<AttackResult> attackResult;

        @com.aliyun.core.annotation.NameInMap("DataId")
        private String dataId;

        @com.aliyun.core.annotation.NameInMap("DetectedLanguage")
        private String detectedLanguage;

        @com.aliyun.core.annotation.NameInMap("Ext")
        private Ext ext;

        @com.aliyun.core.annotation.NameInMap("ManualTaskId")
        private String manualTaskId;

        @com.aliyun.core.annotation.NameInMap("Result")
        private java.util.List<Result> result;

        @com.aliyun.core.annotation.NameInMap("RiskLevel")
        private String riskLevel;

        @com.aliyun.core.annotation.NameInMap("Score")
        private Float score;

        @com.aliyun.core.annotation.NameInMap("SensitiveLevel")
        private String sensitiveLevel;

        @com.aliyun.core.annotation.NameInMap("SensitiveResult")
        private java.util.List<SensitiveResult> sensitiveResult;

        @com.aliyun.core.annotation.NameInMap("TranslatedContent")
        private String translatedContent;

        private Data(Builder builder) {
            this.accountId = builder.accountId;
            this.advice = builder.advice;
            this.attackLevel = builder.attackLevel;
            this.attackResult = builder.attackResult;
            this.dataId = builder.dataId;
            this.detectedLanguage = builder.detectedLanguage;
            this.ext = builder.ext;
            this.manualTaskId = builder.manualTaskId;
            this.result = builder.result;
            this.riskLevel = builder.riskLevel;
            this.score = builder.score;
            this.sensitiveLevel = builder.sensitiveLevel;
            this.sensitiveResult = builder.sensitiveResult;
            this.translatedContent = builder.translatedContent;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return accountId
         */
        public String getAccountId() {
            return this.accountId;
        }

        /**
         * @return advice
         */
        public java.util.List<Advice> getAdvice() {
            return this.advice;
        }

        /**
         * @return attackLevel
         */
        public String getAttackLevel() {
            return this.attackLevel;
        }

        /**
         * @return attackResult
         */
        public java.util.List<AttackResult> getAttackResult() {
            return this.attackResult;
        }

        /**
         * @return dataId
         */
        public String getDataId() {
            return this.dataId;
        }

        /**
         * @return detectedLanguage
         */
        public String getDetectedLanguage() {
            return this.detectedLanguage;
        }

        /**
         * @return ext
         */
        public Ext getExt() {
            return this.ext;
        }

        /**
         * @return manualTaskId
         */
        public String getManualTaskId() {
            return this.manualTaskId;
        }

        /**
         * @return result
         */
        public java.util.List<Result> getResult() {
            return this.result;
        }

        /**
         * @return riskLevel
         */
        public String getRiskLevel() {
            return this.riskLevel;
        }

        /**
         * @return score
         */
        public Float getScore() {
            return this.score;
        }

        /**
         * @return sensitiveLevel
         */
        public String getSensitiveLevel() {
            return this.sensitiveLevel;
        }

        /**
         * @return sensitiveResult
         */
        public java.util.List<SensitiveResult> getSensitiveResult() {
            return this.sensitiveResult;
        }

        /**
         * @return translatedContent
         */
        public String getTranslatedContent() {
            return this.translatedContent;
        }

        public static final class Builder {
            private String accountId; 
            private java.util.List<Advice> advice; 
            private String attackLevel; 
            private java.util.List<AttackResult> attackResult; 
            private String dataId; 
            private String detectedLanguage; 
            private Ext ext; 
            private String manualTaskId; 
            private java.util.List<Result> result; 
            private String riskLevel; 
            private Float score; 
            private String sensitiveLevel; 
            private java.util.List<SensitiveResult> sensitiveResult; 
            private String translatedContent; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.accountId = model.accountId;
                this.advice = model.advice;
                this.attackLevel = model.attackLevel;
                this.attackResult = model.attackResult;
                this.dataId = model.dataId;
                this.detectedLanguage = model.detectedLanguage;
                this.ext = model.ext;
                this.manualTaskId = model.manualTaskId;
                this.result = model.result;
                this.riskLevel = model.riskLevel;
                this.score = model.score;
                this.sensitiveLevel = model.sensitiveLevel;
                this.sensitiveResult = model.sensitiveResult;
                this.translatedContent = model.translatedContent;
            } 

            /**
             * <p>The AccountId parameter specified in the request.</p>
             * 
             * <strong>example:</strong>
             * <p>123456789</p>
             */
            public Builder accountId(String accountId) {
                this.accountId = accountId;
                return this;
            }

            /**
             * <p>The suggestion.</p>
             */
            public Builder advice(java.util.List<Advice> advice) {
                this.advice = advice;
                return this;
            }

            /**
             * <p>The attack level.</p>
             * 
             * <strong>example:</strong>
             * <p>none</p>
             */
            public Builder attackLevel(String attackLevel) {
                this.attackLevel = attackLevel;
                return this;
            }

            /**
             * <p>The prompt attack detection result.</p>
             */
            public Builder attackResult(java.util.List<AttackResult> attackResult) {
                this.attackResult = attackResult;
                return this;
            }

            /**
             * <p>The data ID of the moderated object.</p>
             * <blockquote>
             * <p>If dataId is specified in the request parameters, the corresponding data ID is returned here.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>text1234</p>
             */
            public Builder dataId(String dataId) {
                this.dataId = dataId;
                return this;
            }

            /**
             * <p>The detected language.</p>
             * 
             * <strong>example:</strong>
             * <p>en</p>
             */
            public Builder detectedLanguage(String detectedLanguage) {
                this.detectedLanguage = detectedLanguage;
                return this;
            }

            /**
             * <p>The auxiliary reference information for the text.</p>
             */
            public Builder ext(Ext ext) {
                this.ext = ext;
                return this;
            }

            /**
             * <p>The ID of the manual moderation task.</p>
             * 
             * <strong>example:</strong>
             * <p>xxxxx-xxxxx</p>
             */
            public Builder manualTaskId(String manualTaskId) {
                this.manualTaskId = manualTaskId;
                return this;
            }

            /**
             * <p>The result.</p>
             */
            public Builder result(java.util.List<Result> result) {
                this.result = result;
                return this;
            }

            /**
             * <p>The risk level.</p>
             * 
             * <strong>example:</strong>
             * <p>high</p>
             */
            public Builder riskLevel(String riskLevel) {
                this.riskLevel = riskLevel;
                return this;
            }

            /**
             * <p>The score.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder score(Float score) {
                this.score = score;
                return this;
            }

            /**
             * <p>The sensitivity level.</p>
             * 
             * <strong>example:</strong>
             * <p>S0</p>
             */
            public Builder sensitiveLevel(String sensitiveLevel) {
                this.sensitiveLevel = sensitiveLevel;
                return this;
            }

            /**
             * <p>The sensitive data detection result.</p>
             */
            public Builder sensitiveResult(java.util.List<SensitiveResult> sensitiveResult) {
                this.sensitiveResult = sensitiveResult;
                return this;
            }

            /**
             * <p>The translated content.</p>
             * 
             * <strong>example:</strong>
             * <p>hello</p>
             */
            public Builder translatedContent(String translatedContent) {
                this.translatedContent = translatedContent;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
