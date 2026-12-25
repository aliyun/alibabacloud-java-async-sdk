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
 * {@link AlertTargetConflictDetail} extends {@link TeaModel}
 *
 * <p>AlertTargetConflictDetail</p>
 */
public class AlertTargetConflictDetail extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("candidates")
    private java.util.List<AlertTargetConflictCandidate> candidates;

    @com.aliyun.core.annotation.NameInMap("conflictKinds")
    private java.util.List<String> conflictKinds;

    @com.aliyun.core.annotation.NameInMap("conflictSources")
    private java.util.List<String> conflictSources;

    @com.aliyun.core.annotation.NameInMap("differenceFields")
    private java.util.List<String> differenceFields;

    @com.aliyun.core.annotation.NameInMap("fieldRows")
    private java.util.List<AlertTargetConflictFieldRow> fieldRows;

    @com.aliyun.core.annotation.NameInMap("objectKey")
    private String objectKey;

    @com.aliyun.core.annotation.NameInMap("objectType")
    private String objectType;

    @com.aliyun.core.annotation.NameInMap("observedAt")
    private String observedAt;

    @com.aliyun.core.annotation.NameInMap("pairs")
    private java.util.List<AlertTargetConflictPair> pairs;

    @com.aliyun.core.annotation.NameInMap("prediction")
    private AlertTargetConflictPrediction prediction;

    @com.aliyun.core.annotation.NameInMap("view")
    private String view;

    private AlertTargetConflictDetail(Builder builder) {
        this.candidates = builder.candidates;
        this.conflictKinds = builder.conflictKinds;
        this.conflictSources = builder.conflictSources;
        this.differenceFields = builder.differenceFields;
        this.fieldRows = builder.fieldRows;
        this.objectKey = builder.objectKey;
        this.objectType = builder.objectType;
        this.observedAt = builder.observedAt;
        this.pairs = builder.pairs;
        this.prediction = builder.prediction;
        this.view = builder.view;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static AlertTargetConflictDetail create() {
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
     * @return fieldRows
     */
    public java.util.List<AlertTargetConflictFieldRow> getFieldRows() {
        return this.fieldRows;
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
     * @return pairs
     */
    public java.util.List<AlertTargetConflictPair> getPairs() {
        return this.pairs;
    }

    /**
     * @return prediction
     */
    public AlertTargetConflictPrediction getPrediction() {
        return this.prediction;
    }

    /**
     * @return view
     */
    public String getView() {
        return this.view;
    }

    public static final class Builder {
        private java.util.List<AlertTargetConflictCandidate> candidates; 
        private java.util.List<String> conflictKinds; 
        private java.util.List<String> conflictSources; 
        private java.util.List<String> differenceFields; 
        private java.util.List<AlertTargetConflictFieldRow> fieldRows; 
        private String objectKey; 
        private String objectType; 
        private String observedAt; 
        private java.util.List<AlertTargetConflictPair> pairs; 
        private AlertTargetConflictPrediction prediction; 
        private String view; 

        private Builder() {
        } 

        private Builder(AlertTargetConflictDetail model) {
            this.candidates = model.candidates;
            this.conflictKinds = model.conflictKinds;
            this.conflictSources = model.conflictSources;
            this.differenceFields = model.differenceFields;
            this.fieldRows = model.fieldRows;
            this.objectKey = model.objectKey;
            this.objectType = model.objectType;
            this.observedAt = model.observedAt;
            this.pairs = model.pairs;
            this.prediction = model.prediction;
            this.view = model.view;
        } 

        /**
         * <p>所有检测时保存的候选；新检测的业务标识与名称原样返回，不脱敏，保留同源多值与原点。</p>
         */
        public Builder candidates(java.util.List<AlertTargetConflictCandidate> candidates) {
            this.candidates = candidates;
            return this;
        }

        /**
         * <p>来源间、来源与目标、同源候选差异的非互斥标签。</p>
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
         * <p>本次详情页的字段行；新检测的字段值与路径不脱敏，保留原值及类型；页大小及游标在响应顶层 MaxResults、NextToken，TotalCount 是所选比较对和视图的字段行总数。</p>
         */
        public Builder fieldRows(java.util.List<AlertTargetConflictFieldRow> fieldRows) {
            this.fieldRows = fieldRows;
            return this;
        }

        /**
         * <p>当前成功结果中的稳定不透明目标身份键。</p>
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
         * <p>ISO 8601 格式，包含时区；本身份最后完整观察时间，不是当前配置时间。</p>
         */
        public Builder observedAt(String observedAt) {
            this.observedAt = observedAt;
            return this;
        }

        /**
         * <p>通过 Pair 或左右 CandidateRef 选择已保存比较对，不能选择其他对象或版本中的引用。</p>
         */
        public Builder pairs(java.util.List<AlertTargetConflictPair> pairs) {
            this.pairs = pairs;
            return this;
        }

        /**
         * <p>检测阶段保存的预判，不在详情查询时重新计算。</p>
         */
        public Builder prediction(AlertTargetConflictPrediction prediction) {
            this.prediction = prediction;
            return this;
        }

        /**
         * <p>DIFFERENCES 仅差异字段；COMPARED_FIELDS 全部比较白名单字段；新检测不屏蔽这些字段中的业务值，不新增或支持 RAW 视图。</p>
         */
        public Builder view(String view) {
            this.view = view;
            return this;
        }

        public AlertTargetConflictDetail build() {
            return new AlertTargetConflictDetail(this);
        } 

    } 

}
