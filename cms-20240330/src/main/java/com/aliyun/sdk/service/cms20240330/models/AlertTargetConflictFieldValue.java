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
         * <p>该值所属候选的 CandidateRef。</p>
         */
        public Builder candidateRef(String candidateRef) {
            this.candidateRef = candidateRef;
            return this;
        }

        /**
         * <p>兼容原值字段，按检测时类型返回；POP 出参映射可能省略 null 键。新检测优先使用 displayValueJson 恢复精确原值，不能从省略键推定 null 或空集合。旧结果可能仍为已脱敏值，需重新检测。</p>
         */
        public Builder displayValue(Object displayValue) {
            this.displayValue = displayValue;
            return this;
        }

        /**
         * <p>可选的原值承载字段，仅 present=true、masked=false 且原路径可精确回查的新检测值提供。内容是一个完整 JSON 值的序列化字符串：null 为字符串 null，空串为两个引号，数组和对象保持结构，数字保持精度。解码后是候选原值，不是显示文案；不得用普通浮点解析损坏高精度数值。旧结果、不可回查的子路径和派生比较视图不提供，必要时使用已保存完整根字段；字段缺失不能补空值。此字段不改变 different、字段存在性或策略结论。</p>
         */
        public Builder displayValueJson(String displayValueJson) {
            this.displayValueJson = displayValueJson;
            return this;
        }

        /**
         * <p>历史兼容字段；新代码生成的检测结果不脱敏，固定为 false。旧结果可能为 true，需新代码部署后重新检测才能生成未脱敏结果；true 不表示字段缺失。</p>
         */
        public Builder masked(Boolean masked) {
            this.masked = masked;
            return this;
        }

        /**
         * <p>false 表示字段不存在；true 表示字段存在，包括值为 null；遮罩状态由 masked 表示。</p>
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
