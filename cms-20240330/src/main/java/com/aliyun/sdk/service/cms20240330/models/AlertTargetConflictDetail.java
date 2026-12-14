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
         * <p>The candidates saved during detection. Business identifiers and names from new detections are returned as-is without masking, preserving multi-values and origins from the same source.</p>
         */
        public Builder candidates(java.util.List<AlertTargetConflictCandidate> candidates) {
            this.candidates = candidates;
            return this;
        }

        /**
         * <p>The non-mutually exclusive labels for differences between sources, between source and target, and among candidates from the same source.</p>
         */
        public Builder conflictKinds(java.util.List<String> conflictKinds) {
            this.conflictKinds = conflictKinds;
            return this;
        }

        /**
         * <p>The source labels for CMS, ARMS, and OBS involved in the conflict.</p>
         */
        public Builder conflictSources(java.util.List<String> conflictSources) {
            this.conflictSources = conflictSources;
            return this;
        }

        /**
         * <p>The difference field names or paths saved during detection. The original text of dynamic keys in new detections is preserved without masking.</p>
         */
        public Builder differenceFields(java.util.List<String> differenceFields) {
            this.differenceFields = differenceFields;
            return this;
        }

        /**
         * <p>The field rows for this details page. Field values and paths in new detections are not masked, preserving original values and types. The page size and cursor are located at the top level of the response as MaxResults and NextToken. TotalCount is the total number of field rows for the selected comparison pair and view.</p>
         */
        public Builder fieldRows(java.util.List<AlertTargetConflictFieldRow> fieldRows) {
            this.fieldRows = fieldRows;
            return this;
        }

        /**
         * <p>The stable and opaque target identity key in the current successful result.</p>
         * 
         * <strong>example:</strong>
         * <p>opaque-example-contact-key</p>
         */
        public Builder objectKey(String objectKey) {
            this.objectKey = objectKey;
            return this;
        }

        /**
         * <p>The object type. Valid values: CONTACT, CONTACT_GROUP, ALERT_ROBOT, and WEBHOOK.</p>
         * 
         * <strong>example:</strong>
         * <p>CONTACT</p>
         */
        public Builder objectType(String objectType) {
            this.objectType = objectType;
            return this;
        }

        /**
         * <p>The last complete observation time for this identity in ISO 8601 format with time zone. This is not the current configuration time.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-11-17T17:00:02+08:00</p>
         */
        public Builder observedAt(String observedAt) {
            this.observedAt = observedAt;
            return this;
        }

        /**
         * <p>The saved comparison pairs selected by Pair or left and right CandidateRef. References from other objects or versions cannot be selected.</p>
         */
        public Builder pairs(java.util.List<AlertTargetConflictPair> pairs) {
            this.pairs = pairs;
            return this;
        }

        /**
         * <p>The prediction saved during the detection phase. It is not recalculated during details queries.</p>
         */
        public Builder prediction(AlertTargetConflictPrediction prediction) {
            this.prediction = prediction;
            return this;
        }

        /**
         * <p>The field view. Valid values: DIFFERENCES for difference fields only, and COMPARED_FIELDS for all compared whitelist fields. Business values in these fields are not masked in new detections. The RAW view is not added or supported.</p>
         * 
         * <strong>example:</strong>
         * <p>DIFFERENCES</p>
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
