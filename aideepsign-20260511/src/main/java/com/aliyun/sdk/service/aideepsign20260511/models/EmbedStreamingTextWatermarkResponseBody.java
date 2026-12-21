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
 * {@link EmbedStreamingTextWatermarkResponseBody} extends {@link TeaModel}
 *
 * <p>EmbedStreamingTextWatermarkResponseBody</p>
 */
public class EmbedStreamingTextWatermarkResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("Content")
    private String content;

    @com.aliyun.core.annotation.NameInMap("ContentCommittedBytes")
    private Long contentCommittedBytes;

    @com.aliyun.core.annotation.NameInMap("HttpStatusCode")
    private String httpStatusCode;

    @com.aliyun.core.annotation.NameInMap("Message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("ReasoningClosed")
    private Boolean reasoningClosed;

    @com.aliyun.core.annotation.NameInMap("ReasoningCommittedBytes")
    private Long reasoningCommittedBytes;

    @com.aliyun.core.annotation.NameInMap("ReasoningContent")
    private String reasoningContent;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Success")
    private Boolean success;

    private EmbedStreamingTextWatermarkResponseBody(Builder builder) {
        this.code = builder.code;
        this.content = builder.content;
        this.contentCommittedBytes = builder.contentCommittedBytes;
        this.httpStatusCode = builder.httpStatusCode;
        this.message = builder.message;
        this.reasoningClosed = builder.reasoningClosed;
        this.reasoningCommittedBytes = builder.reasoningCommittedBytes;
        this.reasoningContent = builder.reasoningContent;
        this.requestId = builder.requestId;
        this.success = builder.success;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static EmbedStreamingTextWatermarkResponseBody create() {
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
        private String httpStatusCode; 
        private String message; 
        private Boolean reasoningClosed; 
        private Long reasoningCommittedBytes; 
        private String reasoningContent; 
        private String requestId; 
        private Boolean success; 

        private Builder() {
        } 

        private Builder(EmbedStreamingTextWatermarkResponseBody model) {
            this.code = model.code;
            this.content = model.content;
            this.contentCommittedBytes = model.contentCommittedBytes;
            this.httpStatusCode = model.httpStatusCode;
            this.message = model.message;
            this.reasoningClosed = model.reasoningClosed;
            this.reasoningCommittedBytes = model.reasoningCommittedBytes;
            this.reasoningContent = model.reasoningContent;
            this.requestId = model.requestId;
            this.success = model.success;
        } 

        /**
         * <p>The business error code. A value of &quot;OK&quot; is returned if the request is successful.</p>
         * 
         * <strong>example:</strong>
         * <p>OK</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The cumulative watermarked body text, encoded in Base64. Use this text to completely replace the published text.</p>
         * 
         * <strong>example:</strong>
         * <p>...</p>
         */
        public Builder content(String content) {
            this.content = content;
            return this;
        }

        /**
         * <p>The new body text cursor. Pass this value back exactly as received in the next frame.</p>
         * 
         * <strong>example:</strong>
         * <p>1024</p>
         */
        public Builder contentCommittedBytes(Long contentCommittedBytes) {
            this.contentCommittedBytes = contentCommittedBytes;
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
         * <p>The request-level description or error cause.</p>
         * 
         * <strong>example:</strong>
         * <p>success</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>Indicates whether the reasoning channel is finalized. Pass this value back exactly as received in the next frame.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder reasoningClosed(Boolean reasoningClosed) {
            this.reasoningClosed = reasoningClosed;
            return this;
        }

        /**
         * <p>The new reasoning cursor. Pass this value back exactly as received in the next frame.</p>
         * 
         * <strong>example:</strong>
         * <p>4096</p>
         */
        public Builder reasoningCommittedBytes(Long reasoningCommittedBytes) {
            this.reasoningCommittedBytes = reasoningCommittedBytes;
            return this;
        }

        /**
         * <p>The cumulative watermarked reasoning text, encoded in Base64.</p>
         * 
         * <strong>example:</strong>
         * <p>...</p>
         */
        public Builder reasoningContent(String reasoningContent) {
            this.reasoningContent = reasoningContent;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>A1B2C3D4-E5F6-7890-ABCD-EF1234567890</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>Indicates whether the request is successful.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        public EmbedStreamingTextWatermarkResponseBody build() {
            return new EmbedStreamingTextWatermarkResponseBody(this);
        } 

    } 

}
