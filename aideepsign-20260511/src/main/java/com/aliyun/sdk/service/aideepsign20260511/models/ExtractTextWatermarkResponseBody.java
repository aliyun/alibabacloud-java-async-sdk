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
 * {@link ExtractTextWatermarkResponseBody} extends {@link TeaModel}
 *
 * <p>ExtractTextWatermarkResponseBody</p>
 */
public class ExtractTextWatermarkResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("DecisionCode")
    private Integer decisionCode;

    @com.aliyun.core.annotation.NameInMap("Detected")
    private Boolean detected;

    @com.aliyun.core.annotation.NameInMap("ExtractionVersion")
    private String extractionVersion;

    @com.aliyun.core.annotation.NameInMap("HttpStatusCode")
    private String httpStatusCode;

    @com.aliyun.core.annotation.NameInMap("Message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("PossibleWatermarkProbability")
    private Double possibleWatermarkProbability;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Scope")
    private String scope;

    @com.aliyun.core.annotation.NameInMap("Success")
    private Boolean success;

    @com.aliyun.core.annotation.NameInMap("Warnings")
    private java.util.List<String> warnings;

    private ExtractTextWatermarkResponseBody(Builder builder) {
        this.code = builder.code;
        this.decisionCode = builder.decisionCode;
        this.detected = builder.detected;
        this.extractionVersion = builder.extractionVersion;
        this.httpStatusCode = builder.httpStatusCode;
        this.message = builder.message;
        this.possibleWatermarkProbability = builder.possibleWatermarkProbability;
        this.requestId = builder.requestId;
        this.scope = builder.scope;
        this.success = builder.success;
        this.warnings = builder.warnings;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ExtractTextWatermarkResponseBody create() {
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
     * @return decisionCode
     */
    public Integer getDecisionCode() {
        return this.decisionCode;
    }

    /**
     * @return detected
     */
    public Boolean getDetected() {
        return this.detected;
    }

    /**
     * @return extractionVersion
     */
    public String getExtractionVersion() {
        return this.extractionVersion;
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
     * @return possibleWatermarkProbability
     */
    public Double getPossibleWatermarkProbability() {
        return this.possibleWatermarkProbability;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return scope
     */
    public String getScope() {
        return this.scope;
    }

    /**
     * @return success
     */
    public Boolean getSuccess() {
        return this.success;
    }

    /**
     * @return warnings
     */
    public java.util.List<String> getWarnings() {
        return this.warnings;
    }

    public static final class Builder {
        private String code; 
        private Integer decisionCode; 
        private Boolean detected; 
        private String extractionVersion; 
        private String httpStatusCode; 
        private String message; 
        private Double possibleWatermarkProbability; 
        private String requestId; 
        private String scope; 
        private Boolean success; 
        private java.util.List<String> warnings; 

        private Builder() {
        } 

        private Builder(ExtractTextWatermarkResponseBody model) {
            this.code = model.code;
            this.decisionCode = model.decisionCode;
            this.detected = model.detected;
            this.extractionVersion = model.extractionVersion;
            this.httpStatusCode = model.httpStatusCode;
            this.message = model.message;
            this.possibleWatermarkProbability = model.possibleWatermarkProbability;
            this.requestId = model.requestId;
            this.scope = model.scope;
            this.success = model.success;
            this.warnings = model.warnings;
        } 

        /**
         * <p>Indicates whether the request is successful. &quot;OK&quot; is returned if the request is successful.</p>
         * 
         * <strong>example:</strong>
         * <p>OK</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The decision code. A value of 100 indicates that a watermark with the specified key is detected. A value of 10 indicates insufficient evidence to draw a conclusion.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        public Builder decisionCode(Integer decisionCode) {
            this.decisionCode = decisionCode;
            return this;
        }

        /**
         * <p>Indicates whether a watermark is detected.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder detected(Boolean detected) {
            this.detected = detected;
            return this;
        }

        /**
         * <p>The extraction algorithm version.</p>
         * 
         * <strong>example:</strong>
         * <p>0.12.0</p>
         */
        public Builder extractionVersion(String extractionVersion) {
            this.extractionVersion = extractionVersion;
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
         * <p>The request-level description or error cause. For extraction operations, this is the decision description when the request is successful.</p>
         * 
         * <strong>example:</strong>
         * <p>success</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>The probability of a possible watermark. This parameter is returned only when the decision code is 10.</p>
         * 
         * <strong>example:</strong>
         * <p>0.42</p>
         */
        public Builder possibleWatermarkProbability(Double possibleWatermarkProbability) {
            this.possibleWatermarkProbability = possibleWatermarkProbability;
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
         * <p>The decision scope.</p>
         * 
         * <strong>example:</strong>
         * <p>whole</p>
         */
        public Builder scope(String scope) {
            this.scope = scope;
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
         * <p>The algorithm warnings.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;Some content is inconsistent with the watermark and may have been modified.&quot;]</p>
         */
        public Builder warnings(java.util.List<String> warnings) {
            this.warnings = warnings;
            return this;
        }

        public ExtractTextWatermarkResponseBody build() {
            return new ExtractTextWatermarkResponseBody(this);
        } 

    } 

}
