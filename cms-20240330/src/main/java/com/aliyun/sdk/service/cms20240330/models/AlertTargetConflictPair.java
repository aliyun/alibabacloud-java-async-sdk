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
 * {@link AlertTargetConflictPair} extends {@link TeaModel}
 *
 * <p>AlertTargetConflictPair</p>
 */
public class AlertTargetConflictPair extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("conflictKind")
    private String conflictKind;

    @com.aliyun.core.annotation.NameInMap("differenceFields")
    private java.util.List<String> differenceFields;

    @com.aliyun.core.annotation.NameInMap("leftCandidateRef")
    private String leftCandidateRef;

    @com.aliyun.core.annotation.NameInMap("pair")
    private String pair;

    @com.aliyun.core.annotation.NameInMap("rightCandidateRef")
    private String rightCandidateRef;

    private AlertTargetConflictPair(Builder builder) {
        this.conflictKind = builder.conflictKind;
        this.differenceFields = builder.differenceFields;
        this.leftCandidateRef = builder.leftCandidateRef;
        this.pair = builder.pair;
        this.rightCandidateRef = builder.rightCandidateRef;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static AlertTargetConflictPair create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return conflictKind
     */
    public String getConflictKind() {
        return this.conflictKind;
    }

    /**
     * @return differenceFields
     */
    public java.util.List<String> getDifferenceFields() {
        return this.differenceFields;
    }

    /**
     * @return leftCandidateRef
     */
    public String getLeftCandidateRef() {
        return this.leftCandidateRef;
    }

    /**
     * @return pair
     */
    public String getPair() {
        return this.pair;
    }

    /**
     * @return rightCandidateRef
     */
    public String getRightCandidateRef() {
        return this.rightCandidateRef;
    }

    public static final class Builder {
        private String conflictKind; 
        private java.util.List<String> differenceFields; 
        private String leftCandidateRef; 
        private String pair; 
        private String rightCandidateRef; 

        private Builder() {
        } 

        private Builder(AlertTargetConflictPair model) {
            this.conflictKind = model.conflictKind;
            this.differenceFields = model.differenceFields;
            this.leftCandidateRef = model.leftCandidateRef;
            this.pair = model.pair;
            this.rightCandidateRef = model.rightCandidateRef;
        } 

        /**
         * <p>The conflict category. SOURCE_SOURCE_DIFFERENCE indicates differences between sources. SOURCE_TARGET_DIFFERENCE indicates differences between the source and OBS. SAME_SOURCE_DIFFERENCE indicates differences between candidates from the same source.</p>
         * 
         * <strong>example:</strong>
         * <p>SOURCE_SOURCE_DIFFERENCE</p>
         */
        public Builder conflictKind(String conflictKind) {
            this.conflictKind = conflictKind;
            return this;
        }

        /**
         * <p>The names or paths of the difference fields saved during detection. New detections retain the original text of dynamic keys without masking.</p>
         */
        public Builder differenceFields(java.util.List<String> differenceFields) {
            this.differenceFields = differenceFields;
            return this;
        }

        /**
         * <p>The CandidateRef in the Candidates array.</p>
         * 
         * <strong>example:</strong>
         * <p>opaque-cms-1</p>
         */
        public Builder leftCandidateRef(String leftCandidateRef) {
            this.leftCandidateRef = leftCandidateRef;
            return this;
        }

        /**
         * <p>The opaque identifier of the saved comparison pair, which can be used as the Pair parameter in detail requests. It is valid only within the current result version and ObjectKey.</p>
         * 
         * <strong>example:</strong>
         * <p>pair-0001</p>
         */
        public Builder pair(String pair) {
            this.pair = pair;
            return this;
        }

        /**
         * <p>The CandidateRef in the Candidates array.</p>
         * 
         * <strong>example:</strong>
         * <p>opaque-obs-1</p>
         */
        public Builder rightCandidateRef(String rightCandidateRef) {
            this.rightCandidateRef = rightCandidateRef;
            return this;
        }

        public AlertTargetConflictPair build() {
            return new AlertTargetConflictPair(this);
        } 

    } 

}
