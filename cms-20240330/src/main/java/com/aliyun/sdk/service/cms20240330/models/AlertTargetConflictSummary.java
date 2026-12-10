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
         * <p>The complete candidate array saved during detection. Business identifiers and names from new detections are returned as-is without masking. Multiple items from the same source are allowed, and source-to-single-value mapping overrides are not used.</p>
         */
        public Builder candidates(java.util.List<AlertTargetConflictCandidate> candidates) {
            this.candidates = candidates;
            return this;
        }

        /**
         * <p>The non-mutually exclusive tags, including inter-source, source-to-target, and same-source candidate differences.</p>
         */
        public Builder conflictKinds(java.util.List<String> conflictKinds) {
            this.conflictKinds = conflictKinds;
            return this;
        }

        /**
         * <p>The CMS, ARMS, and OBS source tags involved in the conflict.</p>
         */
        public Builder conflictSources(java.util.List<String> conflictSources) {
            this.conflictSources = conflictSources;
            return this;
        }

        /**
         * <p>The difference field names or paths saved during detection. The original text of dynamic keys from new detections is retained without masking.</p>
         */
        public Builder differenceFields(java.util.List<String> differenceFields) {
            this.differenceFields = differenceFields;
            return this;
        }

        /**
         * <p>The stable and opaque target identity key, which is not a raw identifier, content hash, or authorization credential.</p>
         * 
         * <strong>example:</strong>
         * <p>opaque-example-contact-key</p>
         */
        public Builder objectKey(String objectKey) {
            this.objectKey = objectKey;
            return this;
        }

        /**
         * <p>The object type, such as CONTACT, CONTACT_GROUP, ALERT_ROBOT, or WEBHOOK. Schedules are not included.</p>
         * 
         * <strong>example:</strong>
         * <p>CONTACT</p>
         */
        public Builder objectType(String objectType) {
            this.objectType = objectType;
            return this;
        }

        /**
         * <p>The observation time in ISO 8601 format with time zone, indicating the last complete evaluation time for this identity.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-11-17T17:00:02+08:00</p>
         */
        public Builder observedAt(String observedAt) {
            this.observedAt = observedAt;
            return this;
        }

        /**
         * <p>The prediction saved along with the detection. When disabled, the state is NOT_ENABLED.</p>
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
