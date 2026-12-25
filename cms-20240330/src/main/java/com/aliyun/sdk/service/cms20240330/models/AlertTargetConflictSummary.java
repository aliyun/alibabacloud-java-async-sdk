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
 * {@link AlertTargetConflictSummary} extends {@link TeaModel}
 *
 * <p>AlertTargetConflictSummary</p>
 */
public class AlertTargetConflictSummary extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("candidates")
    private java.util.List<AlertTargetConflictCandidate> candidates;

    @com.aliyun.core.annotation.NameInMap("conflictKinds")
    private java.util.List<String> conflictKinds;

    @com.aliyun.core.annotation.NameInMap("conflictSources")
    private java.util.List<String> conflictSources;

    @com.aliyun.core.annotation.NameInMap("differenceFields")
    private java.util.List<String> differenceFields;

    @com.aliyun.core.annotation.NameInMap("objectKey")
    private String objectKey;

    @com.aliyun.core.annotation.NameInMap("objectType")
    private String objectType;

    @com.aliyun.core.annotation.NameInMap("observedAt")
    private String observedAt;

    @com.aliyun.core.annotation.NameInMap("prediction")
    private AlertTargetConflictPrediction prediction;

    private AlertTargetConflictSummary(Builder builder) {
        this.candidates = builder.candidates;
        this.conflictKinds = builder.conflictKinds;
        this.conflictSources = builder.conflictSources;
        this.differenceFields = builder.differenceFields;
        this.objectKey = builder.objectKey;
        this.objectType = builder.objectType;
        this.observedAt = builder.observedAt;
        this.prediction = builder.prediction;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static AlertTargetConflictSummary create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return candidates
     */
    public java.util.List<AlertTargetConflictCandidate> getCandidates() {
        return this.candidates;
    }

    /**
     * @return conflictKinds
     */
    public java.util.List<String> getConflictKinds() {
        return this.conflictKinds;
    }

    /**
     * @return conflictSources
     */
    public java.util.List<String> getConflictSources() {
        return this.conflictSources;
    }

    /**
     * @return differenceFields
     */
    public java.util.List<String> getDifferenceFields() {
        return this.differenceFields;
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
     * @return prediction
     */
    public AlertTargetConflictPrediction getPrediction() {
        return this.prediction;
    }

    public static final class Builder {
        private java.util.List<AlertTargetConflictCandidate> candidates; 
        private java.util.List<String> conflictKinds; 
        private java.util.List<String> conflictSources; 
        private java.util.List<String> differenceFields; 
        private String objectKey; 
        private String objectType; 
        private String observedAt; 
        private AlertTargetConflictPrediction prediction; 

        private Builder() {
        } 

        private Builder(AlertTargetConflictSummary model) {
            this.candidates = model.candidates;
            this.conflictKinds = model.conflictKinds;
            this.conflictSources = model.conflictSources;
            this.differenceFields = model.differenceFields;
            this.objectKey = model.objectKey;
            this.objectType = model.objectType;
            this.observedAt = model.observedAt;
            this.prediction = model.prediction;
        } 

        /**
         * <p>检测时保存的完整候选数组；新检测的业务标识与名称原样返回，不脱敏；同一来源允许多项，不用来源到单值的映射覆盖。</p>
         */
        public Builder candidates(java.util.List<AlertTargetConflictCandidate> candidates) {
            this.candidates = candidates;
            return this;
        }

        /**
         * <p>非互斥标签：来源间、来源与目标、同源候选差异。</p>
         */
        public Builder conflictKinds(java.util.List<String> conflictKinds) {
            this.conflictKinds = conflictKinds;
            return this;
        }

        /**
         * <p>参与冲突的 CMS、ARMS、OBS 来源标签。</p>
         */
        public Builder conflictSources(java.util.List<String> conflictSources) {
            this.conflictSources = conflictSources;
            return this;
        }

        /**
         * <p>检测时保存的差异字段名或路径；新检测保留动态键原文，不脱敏。</p>
         */
        public Builder differenceFields(java.util.List<String> differenceFields) {
            this.differenceFields = differenceFields;
            return this;
        }

        /**
         * <p>稳定不透明目标身份键；不是裸标识、内容 hash 或授权凭据。</p>
         */
        public Builder objectKey(String objectKey) {
            this.objectKey = objectKey;
            return this;
        }

        /**
         * <p>CONTACT、CONTACT_GROUP、ALERT_ROBOT 或 WEBHOOK；不包含排班。</p>
         */
        public Builder objectType(String objectType) {
            this.objectType = objectType;
            return this;
        }

        /**
         * <p>ISO 8601 格式，包含时区；本身份最后完整评估的观察时间。</p>
         */
        public Builder observedAt(String observedAt) {
            this.observedAt = observedAt;
            return this;
        }

        /**
         * <p>与检测一并保存的预判；未启用时 State 为 NOT_ENABLED。</p>
         */
        public Builder prediction(AlertTargetConflictPrediction prediction) {
            this.prediction = prediction;
            return this;
        }

        public AlertTargetConflictSummary build() {
            return new AlertTargetConflictSummary(this);
        } 

    } 

}
