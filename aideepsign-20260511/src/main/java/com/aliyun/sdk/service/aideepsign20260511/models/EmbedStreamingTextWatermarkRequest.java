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
 * {@link EmbedStreamingTextWatermarkRequest} extends {@link RequestModel}
 *
 * <p>EmbedStreamingTextWatermarkRequest</p>
 */
public class EmbedStreamingTextWatermarkRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Content")
    private String content;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ContentCommittedBytes")
    private Long contentCommittedBytes;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("IsFinal")
    private Boolean isFinal;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Prompt")
    private String prompt;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ReasoningClosed")
    private Boolean reasoningClosed;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ReasoningCommittedBytes")
    private Long reasoningCommittedBytes;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ReasoningContent")
    private String reasoningContent;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Subkey")
    @com.aliyun.core.annotation.Validation(maxLength = 128)
    private String subkey;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("WatermarkedContent")
    private String watermarkedContent;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("WatermarkedReasoningContent")
    private String watermarkedReasoningContent;

    private EmbedStreamingTextWatermarkRequest(Builder builder) {
        super(builder);
        this.content = builder.content;
        this.contentCommittedBytes = builder.contentCommittedBytes;
        this.isFinal = builder.isFinal;
        this.prompt = builder.prompt;
        this.reasoningClosed = builder.reasoningClosed;
        this.reasoningCommittedBytes = builder.reasoningCommittedBytes;
        this.reasoningContent = builder.reasoningContent;
        this.subkey = builder.subkey;
        this.watermarkedContent = builder.watermarkedContent;
        this.watermarkedReasoningContent = builder.watermarkedReasoningContent;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static EmbedStreamingTextWatermarkRequest create() {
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
     * @return contentCommittedBytes
     */
    public Long getContentCommittedBytes() {
        return this.contentCommittedBytes;
    }

    /**
     * @return isFinal
     */
    public Boolean getIsFinal() {
        return this.isFinal;
    }

    /**
     * @return prompt
     */
    public String getPrompt() {
        return this.prompt;
    }

    /**
     * @return reasoningClosed
     */
    public Boolean getReasoningClosed() {
        return this.reasoningClosed;
    }

    /**
     * @return reasoningCommittedBytes
     */
    public Long getReasoningCommittedBytes() {
        return this.reasoningCommittedBytes;
    }

    /**
     * @return reasoningContent
     */
    public String getReasoningContent() {
        return this.reasoningContent;
    }

    /**
     * @return subkey
     */
    public String getSubkey() {
        return this.subkey;
    }

    /**
     * @return watermarkedContent
     */
    public String getWatermarkedContent() {
        return this.watermarkedContent;
    }

    /**
     * @return watermarkedReasoningContent
     */
    public String getWatermarkedReasoningContent() {
        return this.watermarkedReasoningContent;
    }

    public static final class Builder extends Request.Builder<EmbedStreamingTextWatermarkRequest, Builder> {
        private String content; 
        private Long contentCommittedBytes; 
        private Boolean isFinal; 
        private String prompt; 
        private Boolean reasoningClosed; 
        private Long reasoningCommittedBytes; 
        private String reasoningContent; 
        private String subkey; 
        private String watermarkedContent; 
        private String watermarkedReasoningContent; 

        private Builder() {
            super();
        } 

        private Builder(EmbedStreamingTextWatermarkRequest request) {
            super(request);
            this.content = request.content;
            this.contentCommittedBytes = request.contentCommittedBytes;
            this.isFinal = request.isFinal;
            this.prompt = request.prompt;
            this.reasoningClosed = request.reasoningClosed;
            this.reasoningCommittedBytes = request.reasoningCommittedBytes;
            this.reasoningContent = request.reasoningContent;
            this.subkey = request.subkey;
            this.watermarkedContent = request.watermarkedContent;
            this.watermarkedReasoningContent = request.watermarkedReasoningContent;
        } 

        /**
         * <p>The cumulative original body text up to the current point, encoded in Base64. At least one of this parameter and ReasoningContent must be non-empty. The total size of all decoded text must be less than or equal to 256 KiB.</p>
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
         * <p>The body text cursor from the previous frame response. Set this parameter to 0 for the first frame.</p>
         * 
         * <strong>example:</strong>
         * <p>1024</p>
         */
        public Builder contentCommittedBytes(Long contentCommittedBytes) {
            this.putQueryParameter("ContentCommittedBytes", contentCommittedBytes);
            this.contentCommittedBytes = contentCommittedBytes;
            return this;
        }

        /**
         * <p>Specifies whether this is the final frame. Set this parameter to true for the final frame so that the algorithm finalizes and flushes all buffered content.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder isFinal(Boolean isFinal) {
            this.putQueryParameter("IsFinal", isFinal);
            this.isFinal = isFinal;
            return this;
        }

        /**
         * <p>The prompt, encoded in Base64. The size must be less than or equal to 64 KiB. The value must be identical to the first frame in every subsequent frame.</p>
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
         * <p>The reasoning finalization flag from the previous frame response. Pass this value back exactly as received in each frame. Set this parameter to false for the first frame.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder reasoningClosed(Boolean reasoningClosed) {
            this.putQueryParameter("ReasoningClosed", reasoningClosed);
            this.reasoningClosed = reasoningClosed;
            return this;
        }

        /**
         * <p>The reasoning cursor from the previous frame response. Set this parameter to 0 for the first frame.</p>
         * 
         * <strong>example:</strong>
         * <p>4096</p>
         */
        public Builder reasoningCommittedBytes(Long reasoningCommittedBytes) {
            this.putQueryParameter("ReasoningCommittedBytes", reasoningCommittedBytes);
            this.reasoningCommittedBytes = reasoningCommittedBytes;
            return this;
        }

        /**
         * <p>The cumulative original reasoning text up to the current point, encoded in Base64.</p>
         * 
         * <strong>example:</strong>
         * <p>5oCn6YeP...</p>
         */
        public Builder reasoningContent(String reasoningContent) {
            this.putQueryParameter("ReasoningContent", reasoningContent);
            this.reasoningContent = reasoningContent;
            return this;
        }

        /**
         * <p>The optional custom subkey. The key must be 4 to 128 characters in length and can contain letters, digits, and hyphens (-). Underscores are not allowed. If you do not specify this parameter, the server automatically assigns a key based on the tenant. You must use the same key for embedding and extraction to successfully detect the watermark.</p>
         * 
         * <strong>example:</strong>
         * <p>my-team-key-01</p>
         */
        public Builder subkey(String subkey) {
            this.putQueryParameter("Subkey", subkey);
            this.subkey = subkey;
            return this;
        }

        /**
         * <p>The cumulative watermarked body text from the previous frame response. Pass this value back exactly as received. Leave it empty for the first frame. The size must be less than or equal to 260 KiB.</p>
         * 
         * <strong>example:</strong>
         * <p>...</p>
         */
        public Builder watermarkedContent(String watermarkedContent) {
            this.putQueryParameter("WatermarkedContent", watermarkedContent);
            this.watermarkedContent = watermarkedContent;
            return this;
        }

        /**
         * <p>The cumulative watermarked reasoning text from the previous frame response. Pass this value back exactly as received. Leave it empty for the first frame.</p>
         * 
         * <strong>example:</strong>
         * <p>...</p>
         */
        public Builder watermarkedReasoningContent(String watermarkedReasoningContent) {
            this.putQueryParameter("WatermarkedReasoningContent", watermarkedReasoningContent);
            this.watermarkedReasoningContent = watermarkedReasoningContent;
            return this;
        }

        @Override
        public EmbedStreamingTextWatermarkRequest build() {
            return new EmbedStreamingTextWatermarkRequest(this);
        } 

    } 

}
