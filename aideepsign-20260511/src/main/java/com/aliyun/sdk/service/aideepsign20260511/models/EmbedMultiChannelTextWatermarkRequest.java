// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.aideepsign20260511.models;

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
 * {@link EmbedMultiChannelTextWatermarkRequest} extends {@link RequestModel}
 *
 * <p>EmbedMultiChannelTextWatermarkRequest</p>
 */
public class EmbedMultiChannelTextWatermarkRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Content")
    private String content;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Prompt")
    private String prompt;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ReasoningContent")
    private String reasoningContent;

    private EmbedMultiChannelTextWatermarkRequest(Builder builder) {
        super(builder);
        this.content = builder.content;
        this.prompt = builder.prompt;
        this.reasoningContent = builder.reasoningContent;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static EmbedMultiChannelTextWatermarkRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return content
     */
    public String getContent() {
        return this.content;
    }

    /**
     * @return prompt
     */
    public String getPrompt() {
        return this.prompt;
    }

    /**
     * @return reasoningContent
     */
    public String getReasoningContent() {
        return this.reasoningContent;
    }

    public static final class Builder extends Request.Builder<EmbedMultiChannelTextWatermarkRequest, Builder> {
        private String content; 
        private String prompt; 
        private String reasoningContent; 

        private Builder() {
            super();
        } 

        private Builder(EmbedMultiChannelTextWatermarkRequest request) {
            super(request);
            this.content = request.content;
            this.prompt = request.prompt;
            this.reasoningContent = request.reasoningContent;
        } 

        /**
         * <p>The <strong>Base64-encoded content channel</strong>. At least one of the three channels must be non-empty.</p>
         * 
         * <strong>example:</strong>
         * <p>5paH5q2j...</p>
         */
        public Builder content(String content) {
            this.putQueryParameter("Content", content);
            this.content = content;
            return this;
        }

        /**
         * <p>The <strong>Base64-encoded prompt channel</strong>.</p>
         * 
         * <strong>example:</strong>
         * <p>6K+35L2c...</p>
         */
        public Builder prompt(String prompt) {
            this.putQueryParameter("Prompt", prompt);
            this.prompt = prompt;
            return this;
        }

        /**
         * <p>The <strong>Base64-encoded reasoning channel</strong>.</p>
         * 
         * <strong>example:</strong>
         * <p>5oCn6YeP...</p>
         */
        public Builder reasoningContent(String reasoningContent) {
            this.putQueryParameter("ReasoningContent", reasoningContent);
            this.reasoningContent = reasoningContent;
            return this;
        }

        @Override
        public EmbedMultiChannelTextWatermarkRequest build() {
            return new EmbedMultiChannelTextWatermarkRequest(this);
        } 

    } 

}
