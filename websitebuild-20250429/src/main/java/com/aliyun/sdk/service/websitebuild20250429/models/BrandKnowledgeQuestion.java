// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.websitebuild20250429.models;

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
 * {@link BrandKnowledgeQuestion} extends {@link TeaModel}
 *
 * <p>BrandKnowledgeQuestion</p>
 */
public class BrandKnowledgeQuestion extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Prompt")
    private String prompt;

    @com.aliyun.core.annotation.NameInMap("Purpose")
    private String purpose;

    @com.aliyun.core.annotation.NameInMap("QuestionType")
    private String questionType;

    @com.aliyun.core.annotation.NameInMap("Topic")
    private String topic;

    private BrandKnowledgeQuestion(Builder builder) {
        this.prompt = builder.prompt;
        this.purpose = builder.purpose;
        this.questionType = builder.questionType;
        this.topic = builder.topic;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static BrandKnowledgeQuestion create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return prompt
     */
    public String getPrompt() {
        return this.prompt;
    }

    /**
     * @return purpose
     */
    public String getPurpose() {
        return this.purpose;
    }

    /**
     * @return questionType
     */
    public String getQuestionType() {
        return this.questionType;
    }

    /**
     * @return topic
     */
    public String getTopic() {
        return this.topic;
    }

    public static final class Builder {
        private String prompt; 
        private String purpose; 
        private String questionType; 
        private String topic; 

        private Builder() {
        } 

        private Builder(BrandKnowledgeQuestion model) {
            this.prompt = model.prompt;
            this.purpose = model.purpose;
            this.questionType = model.questionType;
            this.topic = model.topic;
        } 

        /**
         * Prompt.
         */
        public Builder prompt(String prompt) {
            this.prompt = prompt;
            return this;
        }

        /**
         * Purpose.
         */
        public Builder purpose(String purpose) {
            this.purpose = purpose;
            return this;
        }

        /**
         * QuestionType.
         */
        public Builder questionType(String questionType) {
            this.questionType = questionType;
            return this;
        }

        /**
         * Topic.
         */
        public Builder topic(String topic) {
            this.topic = topic;
            return this;
        }

        public BrandKnowledgeQuestion build() {
            return new BrandKnowledgeQuestion(this);
        } 

    } 

}
