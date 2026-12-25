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
 * {@link AlertTargetConflictCandidate} extends {@link TeaModel}
 *
 * <p>AlertTargetConflictCandidate</p>
 */
public class AlertTargetConflictCandidate extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("candidateRef")
    private String candidateRef;

    @com.aliyun.core.annotation.NameInMap("gmtModified")
    private String gmtModified;

    @com.aliyun.core.annotation.NameInMap("identifier")
    private String identifier;

    @com.aliyun.core.annotation.NameInMap("name")
    private String name;

    @com.aliyun.core.annotation.NameInMap("observedAt")
    private String observedAt;

    @com.aliyun.core.annotation.NameInMap("originKind")
    private String originKind;

    @com.aliyun.core.annotation.NameInMap("origins")
    private java.util.List<AlertTargetConflictOrigin> origins;

    @com.aliyun.core.annotation.NameInMap("source")
    private String source;

    private AlertTargetConflictCandidate(Builder builder) {
        this.candidateRef = builder.candidateRef;
        this.gmtModified = builder.gmtModified;
        this.identifier = builder.identifier;
        this.name = builder.name;
        this.observedAt = builder.observedAt;
        this.originKind = builder.originKind;
        this.origins = builder.origins;
        this.source = builder.source;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static AlertTargetConflictCandidate create() {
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
     * @return gmtModified
     */
    public String getGmtModified() {
        return this.gmtModified;
    }

    /**
     * @return identifier
     */
    public String getIdentifier() {
        return this.identifier;
    }

    /**
     * @return name
     */
    public String getName() {
        return this.name;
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
     * @return origins
     */
    public java.util.List<AlertTargetConflictOrigin> getOrigins() {
        return this.origins;
    }

    /**
     * @return source
     */
    public String getSource() {
        return this.source;
    }

    public static final class Builder {
        private String candidateRef; 
        private String gmtModified; 
        private String identifier; 
        private String name; 
        private String observedAt; 
        private String originKind; 
        private java.util.List<AlertTargetConflictOrigin> origins; 
        private String source; 

        private Builder() {
        } 

        private Builder(AlertTargetConflictCandidate model) {
            this.candidateRef = model.candidateRef;
            this.gmtModified = model.gmtModified;
            this.identifier = model.identifier;
            this.name = model.name;
            this.observedAt = model.observedAt;
            this.originKind = model.originKind;
            this.origins = model.origins;
            this.source = model.source;
        } 

        /**
         * <p>绑定当前结果版本和 ObjectKey 的不透明引用，不是长期业务 ID 或授权凭据。</p>
         */
        public Builder candidateRef(String candidateRef) {
            this.candidateRef = candidateRef;
            return this;
        }

        /**
         * <p>ISO 8601 格式，包含时区；按实际数据库时区和精度解释，不是 DTS 追平时间，可为空。</p>
         */
        public Builder gmtModified(String gmtModified) {
            this.gmtModified = gmtModified;
            return this;
        }

        /**
         * <p>新检测原样保存并返回本候选的原标识变体，不脱敏，不用于替代不透明 ObjectKey。</p>
         */
        public Builder identifier(String identifier) {
            this.identifier = identifier;
            return this;
        }

        /**
         * <p>新检测原样保存并返回候选名称，不脱敏；按纯文本展示，不执行其中的 HTML。</p>
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * <p>ISO 8601 格式，包含时区；本次检测最后完整观察该候选的时间。</p>
         */
        public Builder observedAt(String observedAt) {
            this.observedAt = observedAt;
            return this;
        }

        /**
         * <p>例如 DIRECT_WEBHOOK、CONTACT_CALLBACK；区分独立对象与联系人派生产物。</p>
         */
        public Builder originKind(String originKind) {
            this.originKind = originKind;
            return this;
        }

        /**
         * <p>等价候选可以保留多个原点；新检测的原点业务标识与名称原样保存并返回，不脱敏，不返回物理行 ID。</p>
         */
        public Builder origins(java.util.List<AlertTargetConflictOrigin> origins) {
            this.origins = origins;
            return this;
        }

        /**
         * <p>CMS、ARMS 或 OBS；是结果元数据，不是可选择检测范围的客户入参。</p>
         */
        public Builder source(String source) {
            this.source = source;
            return this;
        }

        public AlertTargetConflictCandidate build() {
            return new AlertTargetConflictCandidate(this);
        } 

    } 

}
