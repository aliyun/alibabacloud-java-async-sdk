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
         * <p>按检测时的真实内容比较；旧结果即使两侧遮罩值相同，本字段仍可能为 true。</p>
         */
        public Builder different(Boolean different) {
            this.different = different;
            return this;
        }

        /**
         * <p>用于定位保存字段行的不透明引用；与 pathSegments 中的字段路径原文分开，不是业务值。</p>
         */
        public Builder fieldRef(String fieldRef) {
            this.fieldRef = fieldRef;
            return this;
        }

        /**
         * <p>检测时保存的字段标签；新检测不脱敏，供纯文本渲染。</p>
         */
        public Builder label(String label) {
            this.label = label;
            return this;
        }

        /**
         * <p>保存的左侧候选字段存在性、显示值和历史兼容遮罩标志；新检测保留原值及类型，masked 固定为 false。</p>
         */
        public Builder left(AlertTargetConflictFieldValue left) {
            this.left = left;
            return this;
        }

        /**
         * <p>检测时保存的字段路径段，包含静态字段名与动态键原文；新检测不脱敏，不替换为安全别名。</p>
         */
        public Builder pathSegments(java.util.List<String> pathSegments) {
            this.pathSegments = pathSegments;
            return this;
        }

        /**
         * <p>保存的右侧候选字段存在性、显示值和历史兼容遮罩标志；新检测保留原值及类型，masked 固定为 false。</p>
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
