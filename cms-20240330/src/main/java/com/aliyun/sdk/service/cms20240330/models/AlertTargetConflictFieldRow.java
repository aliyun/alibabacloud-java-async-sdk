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
 * {@link AlertTargetConflictFieldRow} extends {@link TeaModel}
 *
 * <p>AlertTargetConflictFieldRow</p>
 */
public class AlertTargetConflictFieldRow extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("different")
    private Boolean different;

    @com.aliyun.core.annotation.NameInMap("fieldRef")
    private String fieldRef;

    @com.aliyun.core.annotation.NameInMap("label")
    private String label;

    @com.aliyun.core.annotation.NameInMap("left")
    private AlertTargetConflictFieldValue left;

    @com.aliyun.core.annotation.NameInMap("pathSegments")
    private java.util.List<String> pathSegments;

    @com.aliyun.core.annotation.NameInMap("right")
    private AlertTargetConflictFieldValue right;

    private AlertTargetConflictFieldRow(Builder builder) {
        this.different = builder.different;
        this.fieldRef = builder.fieldRef;
        this.label = builder.label;
        this.left = builder.left;
        this.pathSegments = builder.pathSegments;
        this.right = builder.right;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static AlertTargetConflictFieldRow create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return different
     */
    public Boolean getDifferent() {
        return this.different;
    }

    /**
     * @return fieldRef
     */
    public String getFieldRef() {
        return this.fieldRef;
    }

    /**
     * @return label
     */
    public String getLabel() {
        return this.label;
    }

    /**
     * @return left
     */
    public AlertTargetConflictFieldValue getLeft() {
        return this.left;
    }

    /**
     * @return pathSegments
     */
    public java.util.List<String> getPathSegments() {
        return this.pathSegments;
    }

    /**
     * @return right
     */
    public AlertTargetConflictFieldValue getRight() {
        return this.right;
    }

    public static final class Builder {
        private Boolean different; 
        private String fieldRef; 
        private String label; 
        private AlertTargetConflictFieldValue left; 
        private java.util.List<String> pathSegments; 
        private AlertTargetConflictFieldValue right; 

        private Builder() {
        } 

        private Builder(AlertTargetConflictFieldRow model) {
            this.different = model.different;
            this.fieldRef = model.fieldRef;
            this.label = model.label;
            this.left = model.left;
            this.pathSegments = model.pathSegments;
            this.right = model.right;
        } 

        /**
         * <p>Indicates whether the actual content differs based on the comparison at the time of detection. For legacy results, this field may still be true even if the masked values on both sides are identical.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder different(Boolean different) {
            this.different = different;
            return this;
        }

        /**
         * <p>The opaque reference used to locate the saved field row. It is separate from the original field path text in pathSegments and is not a business value.</p>
         * 
         * <strong>example:</strong>
         * <p>config.url</p>
         */
        public Builder fieldRef(String fieldRef) {
            this.fieldRef = fieldRef;
            return this;
        }

        /**
         * <p>The field label saved during detection. New detections are not masked and are used for plain text rendering.</p>
         * 
         * <strong>example:</strong>
         * <p>Webhook URL</p>
         */
        public Builder label(String label) {
            this.label = label;
            return this;
        }

        /**
         * <p>The saved existence, display value, and legacy-compatible masking flag of the left candidate field. New detections retain the original value and type, and the masked flag is fixed to false.</p>
         */
        public Builder left(AlertTargetConflictFieldValue left) {
            this.left = left;
            return this;
        }

        /**
         * <p>The field path segments saved during detection, which include static field names and original dynamic keys. New detections are not masked or replaced with secure aliases.</p>
         */
        public Builder pathSegments(java.util.List<String> pathSegments) {
            this.pathSegments = pathSegments;
            return this;
        }

        /**
         * <p>The saved existence, display value, and legacy-compatible masking flag of the right candidate field. New detections retain the original value and type, and the masked flag is fixed to false.</p>
         */
        public Builder right(AlertTargetConflictFieldValue right) {
            this.right = right;
            return this;
        }

        public AlertTargetConflictFieldRow build() {
            return new AlertTargetConflictFieldRow(this);
        } 

    } 

}
