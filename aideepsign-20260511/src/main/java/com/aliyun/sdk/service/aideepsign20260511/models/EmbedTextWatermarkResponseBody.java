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
 * {@link EmbedTextWatermarkResponseBody} extends {@link TeaModel}
 *
 * <p>EmbedTextWatermarkResponseBody</p>
 */
public class EmbedTextWatermarkResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("CommittedBytes")
    private Long committedBytes;

    @com.aliyun.core.annotation.NameInMap("Content")
    private String content;

    @com.aliyun.core.annotation.NameInMap("HttpStatusCode")
    private String httpStatusCode;

    @com.aliyun.core.annotation.NameInMap("Message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Success")
    private Boolean success;

    @com.aliyun.core.annotation.NameInMap("Watermarked")
    private Boolean watermarked;

    private EmbedTextWatermarkResponseBody(Builder builder) {
        this.code = builder.code;
        this.committedBytes = builder.committedBytes;
        this.content = builder.content;
        this.httpStatusCode = builder.httpStatusCode;
        this.message = builder.message;
        this.requestId = builder.requestId;
        this.success = builder.success;
        this.watermarked = builder.watermarked;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static EmbedTextWatermarkResponseBody create() {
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
     * @return committedBytes
     */
    public Long getCommittedBytes() {
        return this.committedBytes;
    }

    /**
     * @return content
     */
    public String getContent() {
        return this.content;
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

    /**
     * @return watermarked
     */
    public Boolean getWatermarked() {
        return this.watermarked;
    }

    public static final class Builder {
        private String code; 
        private Long committedBytes; 
        private String content; 
        private String httpStatusCode; 
        private String message; 
        private String requestId; 
        private Boolean success; 
        private Boolean watermarked; 

        private Builder() {
        } 

        private Builder(EmbedTextWatermarkResponseBody model) {
            this.code = model.code;
            this.committedBytes = model.committedBytes;
            this.content = model.content;
            this.httpStatusCode = model.httpStatusCode;
            this.message = model.message;
            this.requestId = model.requestId;
            this.success = model.success;
            this.watermarked = model.watermarked;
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
         * <p>The number of input bytes confirmed as committed by the algorithm.</p>
         * 
         * <strong>example:</strong>
         * <p>2048</p>
         */
        public Builder committedBytes(Long committedBytes) {
            this.committedBytes = committedBytes;
            return this;
        }

        /**
         * <p>The text with the embedded watermark, encoded in Base64 UTF-8. This can be directly passed as the Text parameter to ExtractTextWatermark. You must decode it before publishing.</p>
         * 
         * <strong>example:</strong>
         * <p>5paH5q2j...</p>
         */
        public Builder content(String content) {
            this.content = content;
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
         * <p>The request-level description or error cause. For extraction operations, this provides the determination description upon success.</p>
         * 
         * <strong>example:</strong>
         * <p>success</p>
         */
        public Builder message(String message) {
            this.message = message;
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

        /**
         * <p>Indicates whether the watermark was actually embedded. A value of false indicates that the text was returned as-is because it was too short to provide sufficient embedding positions. This is not a failure.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder watermarked(Boolean watermarked) {
            this.watermarked = watermarked;
            return this;
        }

        public EmbedTextWatermarkResponseBody build() {
            return new EmbedTextWatermarkResponseBody(this);
        } 

    } 

}
