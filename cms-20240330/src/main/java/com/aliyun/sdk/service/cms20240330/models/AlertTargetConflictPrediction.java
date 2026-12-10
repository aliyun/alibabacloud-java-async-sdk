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
 * {@link AlertTargetConflictPrediction} extends {@link TeaModel}
 *
 * <p>AlertTargetConflictPrediction</p>
 */
public class AlertTargetConflictPrediction extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("action")
    private String action;

    @com.aliyun.core.annotation.NameInMap("reason")
    private String reason;

    @com.aliyun.core.annotation.NameInMap("selectedCandidateRef")
    private String selectedCandidateRef;

    @com.aliyun.core.annotation.NameInMap("selectedSource")
    private String selectedSource;

    @com.aliyun.core.annotation.NameInMap("state")
    private String state;

    private AlertTargetConflictPrediction(Builder builder) {
        this.action = builder.action;
        this.reason = builder.reason;
        this.selectedCandidateRef = builder.selectedCandidateRef;
        this.selectedSource = builder.selectedSource;
        this.state = builder.state;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static AlertTargetConflictPrediction create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return action
     */
    public String getAction() {
        return this.action;
    }

    /**
     * @return reason
     */
    public String getReason() {
        return this.reason;
    }

    /**
     * @return selectedCandidateRef
     */
    public String getSelectedCandidateRef() {
        return this.selectedCandidateRef;
    }

    /**
     * @return selectedSource
     */
    public String getSelectedSource() {
        return this.selectedSource;
    }

    /**
     * @return state
     */
    public String getState() {
        return this.state;
    }

    public static final class Builder {
        private String action; 
        private String reason; 
        private String selectedCandidateRef; 
        private String selectedSource; 
        private String state; 

        private Builder() {
        } 

        private Builder(AlertTargetConflictPrediction model) {
            this.action = model.action;
            this.reason = model.reason;
            this.selectedCandidateRef = model.selectedCandidateRef;
            this.selectedSource = model.selectedSource;
            this.state = model.state;
        } 

        /**
         * <p>The predicted action. Valid values: CREATE_OBS, UPDATE_OBS, KEEP_OBS, and REQUIRES_REVIEW. This parameter is returned only when the prediction is available.</p>
         * 
         * <strong>example:</strong>
         * <p>UPDATE_OBS</p>
         */
        public Builder action(String action) {
            this.action = action;
            return this;
        }

        /**
         * <p>The predicted reason, such as TARGET_ABSENT, CONTENT_EQUAL, SOURCE_NEWER, TYPE_IMMUTABLE, or SAME_SOURCE_TIME_AMBIGUOUS. This is a security rule code.</p>
         * 
         * <strong>example:</strong>
         * <p>The preferred source CMS for the policy has available candidates</p>
         */
        public Builder reason(String reason) {
            this.reason = reason;
            return this;
        }

        /**
         * <p>The security reference of the selected candidate. This parameter is empty when no candidate is selected.</p>
         * 
         * <strong>example:</strong>
         * <p>opaque-cms-1</p>
         */
        public Builder selectedCandidateRef(String selectedCandidateRef) {
            this.selectedCandidateRef = selectedCandidateRef;
            return this;
        }

        /**
         * <p>The selected source. This parameter is returned only when the algorithm can definitively select a complete source. The priority of CMS is higher than that of ARMS. A lower-priority source is not used as a fallback when the selection is unresolved.</p>
         * 
         * <strong>example:</strong>
         * <p>CMS</p>
         */
        public Builder selectedSource(String selectedSource) {
            this.selectedSource = selectedSource;
            return this;
        }

        /**
         * <p>The prediction state. Valid values:</p>
         * <ul>
         * <li>AVAILABLE: Predictable.</li>
         * <li>UNAVAILABLE: Unresolved due to identical source content or sequence order, and no candidate is selected.</li>
         * <li>NOT_ENABLED: The capability is not enabled.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>AVAILABLE</p>
         */
        public Builder state(String state) {
            this.state = state;
            return this;
        }

        public AlertTargetConflictPrediction build() {
            return new AlertTargetConflictPrediction(this);
        } 

    } 

}
