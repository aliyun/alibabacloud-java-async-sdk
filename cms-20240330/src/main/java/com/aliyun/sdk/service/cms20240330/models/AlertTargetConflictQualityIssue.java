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
 * {@link AlertTargetConflictQualityIssue} extends {@link TeaModel}
 *
 * <p>AlertTargetConflictQualityIssue</p>
 */
public class AlertTargetConflictQualityIssue extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("candidateRef")
    private String candidateRef;

    @com.aliyun.core.annotation.NameInMap("fieldRef")
    private String fieldRef;

    @com.aliyun.core.annotation.NameInMap("identifier")
    private String identifier;

    @com.aliyun.core.annotation.NameInMap("issueCode")
    private String issueCode;

    @com.aliyun.core.annotation.NameInMap("issueKey")
    private String issueKey;

    @com.aliyun.core.annotation.NameInMap("message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("name")
    private String name;

    @com.aliyun.core.annotation.NameInMap("objectKey")
    private String objectKey;

    @com.aliyun.core.annotation.NameInMap("objectType")
    private String objectType;

    @com.aliyun.core.annotation.NameInMap("observedAt")
    private String observedAt;

    @com.aliyun.core.annotation.NameInMap("originKind")
    private String originKind;

    @com.aliyun.core.annotation.NameInMap("source")
    private String source;

    private AlertTargetConflictQualityIssue(Builder builder) {
        this.candidateRef = builder.candidateRef;
        this.fieldRef = builder.fieldRef;
        this.identifier = builder.identifier;
        this.issueCode = builder.issueCode;
        this.issueKey = builder.issueKey;
        this.message = builder.message;
        this.name = builder.name;
        this.objectKey = builder.objectKey;
        this.objectType = builder.objectType;
        this.observedAt = builder.observedAt;
        this.originKind = builder.originKind;
        this.source = builder.source;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static AlertTargetConflictQualityIssue create() {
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
     * @return fieldRef
     */
    public String getFieldRef() {
        return this.fieldRef;
    }

    /**
     * @return identifier
     */
    public String getIdentifier() {
        return this.identifier;
    }

    /**
     * @return issueCode
     */
    public String getIssueCode() {
        return this.issueCode;
    }

    /**
     * @return issueKey
     */
    public String getIssueKey() {
        return this.issueKey;
    }

    /**
     * @return message
     */
    public String getMessage() {
        return this.message;
    }

    /**
     * @return name
     */
    public String getName() {
        return this.name;
    }

    /**
     * @return objectKey
     */
    public String getObjectKey() {
        return this.objectKey;
    }

    /**
     * @return objectType
     */
    public String getObjectType() {
        return this.objectType;
    }

    /**
     * @return observedAt
     */
    public String getObservedAt() {
        return this.observedAt;
    }

    /**
     * @return originKind
     */
    public String getOriginKind() {
        return this.originKind;
    }

    /**
     * @return source
     */
    public String getSource() {
        return this.source;
    }

    public static final class Builder {
        private String candidateRef; 
        private String fieldRef; 
        private String identifier; 
        private String issueCode; 
        private String issueKey; 
        private String message; 
        private String name; 
        private String objectKey; 
        private String objectType; 
        private String observedAt; 
        private String originKind; 
        private String source; 

        private Builder() {
        } 

        private Builder(AlertTargetConflictQualityIssue model) {
            this.candidateRef = model.candidateRef;
            this.fieldRef = model.fieldRef;
            this.identifier = model.identifier;
            this.issueCode = model.issueCode;
            this.issueKey = model.issueKey;
            this.message = model.message;
            this.name = model.name;
            this.objectKey = model.objectKey;
            this.objectType = model.objectType;
            this.observedAt = model.observedAt;
            this.originKind = model.originKind;
            this.source = model.source;
        } 

        /**
         * <p>发生配置质量问题的安全候选引用。</p>
         */
        public Builder candidateRef(String candidateRef) {
            this.candidateRef = candidateRef;
            return this;
        }

        /**
         * <p>关联字段的安全不透明引用，可为空。</p>
         */
        public Builder fieldRef(String fieldRef) {
            this.fieldRef = fieldRef;
            return this;
        }

        /**
         * <p>新检测原样保存并返回业务标识，不脱敏。</p>
         */
        public Builder identifier(String identifier) {
            this.identifier = identifier;
            return this;
        }

        /**
         * <p>安全配置质量规则码，不包含原始配置或解析异常。</p>
         */
        public Builder issueCode(String issueCode) {
            this.issueCode = issueCode;
            return this;
        }

        /**
         * <p>绑定当前版本的不透明质量提示键。</p>
         */
        public Builder issueKey(String issueKey) {
            this.issueKey = issueKey;
            return this;
        }

        /**
         * <p>安全通用说明，不包含 URL、动态敏感键、凭证或原始配置。</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>新检测原样保存并返回对象名称，不脱敏；按纯文本展示。</p>
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * <p>关联目标身份的不透明键，不证明本对象同时有内容冲突。</p>
         */
        public Builder objectKey(String objectKey) {
            this.objectKey = objectKey;
            return this;
        }

        /**
         * <p>CONTACT、CONTACT_GROUP、ALERT_ROBOT 或 WEBHOOK。</p>
         */
        public Builder objectType(String objectType) {
            this.objectType = objectType;
            return this;
        }

        /**
         * <p>ISO 8601 格式，包含时区；生成本提示的完整观察时间。</p>
         */
        public Builder observedAt(String observedAt) {
            this.observedAt = observedAt;
            return this;
        }

        /**
         * <p>区分独立对象和联系人派生产物的安全原点类型。</p>
         */
        public Builder originKind(String originKind) {
            this.originKind = originKind;
            return this;
        }

        /**
         * <p>本轮读取的 CMS/ARMS 来源或其派生产物；不驱动 OBS-only 质量扫描。</p>
         */
        public Builder source(String source) {
            this.source = source;
            return this;
        }

        public AlertTargetConflictQualityIssue build() {
            return new AlertTargetConflictQualityIssue(this);
        } 

    } 

}
