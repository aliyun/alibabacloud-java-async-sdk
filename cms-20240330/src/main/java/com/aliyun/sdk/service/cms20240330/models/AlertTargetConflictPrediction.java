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
         * <p>CREATE_OBS、UPDATE_OBS、KEEP_OBS 或 REQUIRES_REVIEW；仅在预判可用时返回。</p>
         */
        public Builder action(String action) {
            this.action = action;
            return this;
        }

        /**
         * <p>例如 TARGET_ABSENT、CONTENT_EQUAL、SOURCE_NEWER、TYPE_IMMUTABLE、SAME_SOURCE_TIME_AMBIGUOUS；是安全规则码。</p>
         */
        public Builder reason(String reason) {
            this.reason = reason;
            return this;
        }

        /**
         * <p>选定候选的安全引用，未能选定时为空。</p>
         */
        public Builder selectedCandidateRef(String selectedCandidateRef) {
            this.selectedCandidateRef = selectedCandidateRef;
            return this;
        }

        /**
         * <p>仅算法确实可选定完整来源时返回，优先级 CMS 高于 ARMS；未决时不以低优先来源兜底。</p>
         */
        public Builder selectedSource(String selectedSource) {
            this.selectedSource = selectedSource;
            return this;
        }

        /**
         * <p>AVAILABLE：可预判；UNAVAILABLE：同源内容或时间等未决，不任选候选；NOT_ENABLED：能力未启用。</p>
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
