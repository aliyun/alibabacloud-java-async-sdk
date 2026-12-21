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
 * {@link EmbedMultiChannelTextWatermarkResponseBody} extends {@link TeaModel}
 *
 * <p>EmbedMultiChannelTextWatermarkResponseBody</p>
 */
public class EmbedMultiChannelTextWatermarkResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("Content")
    private String content;

    @com.aliyun.core.annotation.NameInMap("ContentCommittedBytes")
    private Long contentCommittedBytes;

    @com.aliyun.core.annotation.NameInMap("ContentWatermarked")
    private Boolean contentWatermarked;

    @com.aliyun.core.annotation.NameInMap("HttpStatusCode")
    private String httpStatusCode;

    @com.aliyun.core.annotation.NameInMap("Message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("ReasoningCommittedBytes")
    private Long reasoningCommittedBytes;

    @com.aliyun.core.annotation.NameInMap("ReasoningContent")
    private String reasoningContent;

    @com.aliyun.core.annotation.NameInMap("ReasoningWatermarked")
    private Boolean reasoningWatermarked;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Success")
    private Boolean success;

    private EmbedMultiChannelTextWatermarkResponseBody(Builder builder) {
        this.code = builder.code;
        this.content = builder.content;
        this.contentCommittedBytes = builder.contentCommittedBytes;
        this.contentWatermarked = builder.contentWatermarked;
        this.httpStatusCode = builder.httpStatusCode;
        this.message = builder.message;
        this.reasoningCommittedBytes = builder.reasoningCommittedBytes;
        this.reasoningContent = builder.reasoningContent;
        this.reasoningWatermarked = builder.reasoningWatermarked;
        this.requestId = builder.requestId;
        this.success = builder.success;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static EmbedMultiChannelTextWatermarkResponseBody create() {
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
     * @return contentWatermarked
     */
    public Boolean getContentWatermarked() {
        return this.contentWatermarked;
    }

    /**
     * @return httpStatusCode
     */
    public String getHttpStatusCode() {
        return this.httpStatusCode;
    }

    /**
     * @return message
     */
    public String getMessage() {
        return this.message;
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
     * @return reasoningWatermarked
     */
    public Boolean getReasoningWatermarked() {
        return this.reasoningWatermarked;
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
        private String content; 
        private Long contentCommittedBytes; 
        private Boolean contentWatermarked; 
        private String httpStatusCode; 
        private String message; 
        private Long reasoningCommittedBytes; 
        private String reasoningContent; 
        private Boolean reasoningWatermarked; 
        private String requestId; 
        private Boolean success; 

        private Builder() {
        } 

        private Builder(EmbedMultiChannelTextWatermarkResponseBody model) {
            this.code = model.code;
            this.content = model.content;
            this.contentCommittedBytes = model.contentCommittedBytes;
            this.contentWatermarked = model.contentWatermarked;
            this.httpStatusCode = model.httpStatusCode;
            this.message = model.message;
            this.reasoningCommittedBytes = model.reasoningCommittedBytes;
            this.reasoningContent = model.reasoningContent;
            this.reasoningWatermarked = model.reasoningWatermarked;
            this.requestId = model.requestId;
            this.success = model.success;
        } 

        /**
         * <p>The business error code. &quot;OK&quot; is returned if the request is successful.</p>
         * 
         * <strong>example:</strong>
         * <p>OK</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The watermarked content channel. The value is Base64-encoded UTF-8 text and must be decoded before publishing.</p>
         * 
         * <strong>example:</strong>
         * <p>5paH5q2j...</p>
         */
        public Builder content(String content) {
            this.content = content;
            return this;
        }

        /**
         * <p>The number of committed bytes in the content channel.</p>
         * 
         * <strong>example:</strong>
         * <p>1024</p>
         */
        public Builder contentCommittedBytes(Long contentCommittedBytes) {
            this.contentCommittedBytes = contentCommittedBytes;
            return this;
        }

        /**
         * <p>Indicates whether the content channel was actually watermarked.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder contentWatermarked(Boolean contentWatermarked) {
            this.contentWatermarked = contentWatermarked;
            return this;
        }

        /**
         * <p>The HTTP status code. A value of 200 is returned if the request is successful.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder httpStatusCode(String httpStatusCode) {
            this.httpStatusCode = httpStatusCode;
            return this;
        }

        /**
         * <p>The request-level description or error cause. For extraction operations, this provides the determination description when the request is successful.</p>
         * 
         * <strong>example:</strong>
         * <p>success</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>The number of committed bytes in the reasoning channel.</p>
         * 
         * <strong>example:</strong>
         * <p>4096</p>
         */
        public Builder reasoningCommittedBytes(Long reasoningCommittedBytes) {
            this.reasoningCommittedBytes = reasoningCommittedBytes;
            return this;
        }

        /**
         * <p>The watermarked reasoning channel. The value is Base64-encoded UTF-8 text.</p>
         * 
         * <strong>example:</strong>
         * <p>5oCn6YeP...</p>
         */
        public Builder reasoningContent(String reasoningContent) {
            this.reasoningContent = reasoningContent;
            return this;
        }

        /**
         * <p>Indicates whether the reasoning channel was actually watermarked.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder reasoningWatermarked(Boolean reasoningWatermarked) {
            this.reasoningWatermarked = reasoningWatermarked;
            return this;
        }

        /**
         * <p>The <strong>request ID</strong>.</p>
         * 
         * <strong>example:</strong>
         * <p>A1B2C3D4-E5F6-7890-ABCD-EF1234567890</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p><strong>Indicates whether the request is successful</strong>.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        public EmbedMultiChannelTextWatermarkResponseBody build() {
            return new EmbedMultiChannelTextWatermarkResponseBody(this);
        } 

    } 

}
