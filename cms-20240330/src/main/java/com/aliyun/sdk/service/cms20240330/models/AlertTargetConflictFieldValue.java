// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.cms20240330.models;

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
 * {@link AlertTargetConflictFieldValue} extends {@link TeaModel}
 *
 * <p>AlertTargetConflictFieldValue</p>
 */
public class AlertTargetConflictFieldValue extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("candidateRef")
    private String candidateRef;

    @com.aliyun.core.annotation.NameInMap("displayValue")
    private Object displayValue;

    @com.aliyun.core.annotation.NameInMap("displayValueJson")
    private String displayValueJson;

    @com.aliyun.core.annotation.NameInMap("masked")
    private Boolean masked;

    @com.aliyun.core.annotation.NameInMap("present")
    private Boolean present;

    private AlertTargetConflictFieldValue(Builder builder) {
        this.candidateRef = builder.candidateRef;
        this.displayValue = builder.displayValue;
        this.displayValueJson = builder.displayValueJson;
        this.masked = builder.masked;
        this.present = builder.present;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static AlertTargetConflictFieldValue create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return candidateRef
     */
    public String getCandidateRef() {
        return this.candidateRef;
    }

    /**
     * @return displayValue
     */
    public Object getDisplayValue() {
        return this.displayValue;
    }

    /**
     * @return displayValueJson
     */
    public String getDisplayValueJson() {
        return this.displayValueJson;
    }

    /**
     * @return masked
     */
    public Boolean getMasked() {
        return this.masked;
    }

    /**
     * @return present
     */
    public Boolean getPresent() {
        return this.present;
    }

    public static final class Builder {
        private String candidateRef; 
        private Object displayValue; 
        private String displayValueJson; 
        private Boolean masked; 
        private Boolean present; 

        private Builder() {
        } 

        private Builder(AlertTargetConflictFieldValue model) {
            this.candidateRef = model.candidateRef;
            this.displayValue = model.displayValue;
            this.displayValueJson = model.displayValueJson;
            this.masked = model.masked;
            this.present = model.present;
        } 

        /**
         * <p>The CandidateRef of the candidate to which this value belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>opaque-cms-1</p>
         */
        public Builder candidateRef(String candidateRef) {
            this.candidateRef = candidateRef;
            return this;
        }

        /**
         * <p>The compatible original value field, returned based on the type at the time of detection. The POP response parameter mapping may omit null keys. For new detections, use displayValueJson to restore the exact original value. Do not infer null or empty collections from omitted keys. Old results may still contain masked values and require re-detection.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://example.com/webhook">https://example.com/webhook</a></p>
         */
        public Builder displayValue(Object displayValue) {
            this.displayValue = displayValue;
            return this;
        }

        /**
         * <p>The optional field that carries the original value. This field is provided only for new detection values where present is true, masked is false, and the original path can be accurately traced. The content is a serialized string of a complete JSON value. For example, null is the literal string null, an empty string is two quotation marks, arrays and objects retain their structure, and numbers retain their precision. After decoding, it represents the candidate original value, not the display text. Do not use standard floating-point parsing to avoid corrupting high-precision numbers. This field is not provided for old results, untraceable sub-paths, and derived comparison views. If necessary, use the saved complete root field. Missing fields cannot be filled with null values. This field does not change different, field existence, or policy conclusions.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;url&quot;:&quot;<a href="https://example.com/webhook%22%7D">https://example.com/webhook&quot;}</a></p>
         */
        public Builder displayValueJson(String displayValueJson) {
            this.displayValueJson = displayValueJson;
            return this;
        }

        /**
         * <p>The historically compatible field. Detection results generated by new code are not masked, and this value is fixed to false. Old results may be true. Re-detection after new code deployment is required to generate unmasked results. A value of true does not indicate that the field is missing.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder masked(Boolean masked) {
            this.masked = masked;
            return this;
        }

        /**
         * <p>Indicates whether the field exists. A value of false indicates that the field does not exist. A value of true indicates that the field exists, including when the value is null. The masking status is indicated by masked.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder present(Boolean present) {
            this.present = present;
            return this;
        }

        public AlertTargetConflictFieldValue build() {
            return new AlertTargetConflictFieldValue(this);
        } 

    } 

}
