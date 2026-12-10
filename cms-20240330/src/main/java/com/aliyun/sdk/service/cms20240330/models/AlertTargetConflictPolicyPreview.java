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
 * {@link AlertTargetConflictPolicyPreview} extends {@link TeaModel}
 *
 * <p>AlertTargetConflictPolicyPreview</p>
 */
public class AlertTargetConflictPolicyPreview extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("action")
    private String action;

    @com.aliyun.core.annotation.NameInMap("desiredCandidateRefs")
    private java.util.List<String> desiredCandidateRefs;

    @com.aliyun.core.annotation.NameInMap("desiredSource")
    private String desiredSource;

    @com.aliyun.core.annotation.NameInMap("fallbackPolicy")
    private String fallbackPolicy;

    @com.aliyun.core.annotation.NameInMap("fallbackUsed")
    private Boolean fallbackUsed;

    @com.aliyun.core.annotation.NameInMap("objectKey")
    private String objectKey;

    @com.aliyun.core.annotation.NameInMap("objectType")
    private String objectType;

    @com.aliyun.core.annotation.NameInMap("observedAt")
    private String observedAt;

    @com.aliyun.core.annotation.NameInMap("preferredSource")
    private String preferredSource;

    @com.aliyun.core.annotation.NameInMap("qualityWarning")
    private String qualityWarning;

    @com.aliyun.core.annotation.NameInMap("reason")
    private String reason;

    @com.aliyun.core.annotation.NameInMap("retainedCandidateRefs")
    private java.util.List<String> retainedCandidateRefs;

    @com.aliyun.core.annotation.NameInMap("retainedSource")
    private String retainedSource;

    @com.aliyun.core.annotation.NameInMap("state")
    private String state;

    private AlertTargetConflictPolicyPreview(Builder builder) {
        this.action = builder.action;
        this.desiredCandidateRefs = builder.desiredCandidateRefs;
        this.desiredSource = builder.desiredSource;
        this.fallbackPolicy = builder.fallbackPolicy;
        this.fallbackUsed = builder.fallbackUsed;
        this.objectKey = builder.objectKey;
        this.objectType = builder.objectType;
        this.observedAt = builder.observedAt;
        this.preferredSource = builder.preferredSource;
        this.qualityWarning = builder.qualityWarning;
        this.reason = builder.reason;
        this.retainedCandidateRefs = builder.retainedCandidateRefs;
        this.retainedSource = builder.retainedSource;
        this.state = builder.state;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static AlertTargetConflictPolicyPreview create() {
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
     * @return desiredCandidateRefs
     */
    public java.util.List<String> getDesiredCandidateRefs() {
        return this.desiredCandidateRefs;
    }

    /**
     * @return desiredSource
     */
    public String getDesiredSource() {
        return this.desiredSource;
    }

    /**
     * @return fallbackPolicy
     */
    public String getFallbackPolicy() {
        return this.fallbackPolicy;
    }

    /**
     * @return fallbackUsed
     */
    public Boolean getFallbackUsed() {
        return this.fallbackUsed;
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
     * @return preferredSource
     */
    public String getPreferredSource() {
        return this.preferredSource;
    }

    /**
     * @return qualityWarning
     */
    public String getQualityWarning() {
        return this.qualityWarning;
    }

    /**
     * @return reason
     */
    public String getReason() {
        return this.reason;
    }

    /**
     * @return retainedCandidateRefs
     */
    public java.util.List<String> getRetainedCandidateRefs() {
        return this.retainedCandidateRefs;
    }

    /**
     * @return retainedSource
     */
    public String getRetainedSource() {
        return this.retainedSource;
    }

    /**
     * @return state
     */
    public String getState() {
        return this.state;
    }

    public static final class Builder {
        private String action; 
        private java.util.List<String> desiredCandidateRefs; 
        private String desiredSource; 
        private String fallbackPolicy; 
        private Boolean fallbackUsed; 
        private String objectKey; 
        private String objectType; 
        private String observedAt; 
        private String preferredSource; 
        private String qualityWarning; 
        private String reason; 
        private java.util.List<String> retainedCandidateRefs; 
        private String retainedSource; 
        private String state; 

        private Builder() {
        } 

        private Builder(AlertTargetConflictPolicyPreview model) {
            this.action = model.action;
            this.desiredCandidateRefs = model.desiredCandidateRefs;
            this.desiredSource = model.desiredSource;
            this.fallbackPolicy = model.fallbackPolicy;
            this.fallbackUsed = model.fallbackUsed;
            this.objectKey = model.objectKey;
            this.objectType = model.objectType;
            this.observedAt = model.observedAt;
            this.preferredSource = model.preferredSource;
            this.qualityWarning = model.qualityWarning;
            this.reason = model.reason;
            this.retainedCandidateRefs = model.retainedCandidateRefs;
            this.retainedSource = model.retainedSource;
            this.state = model.state;
        } 

        /**
         * <p>The expected action. Valid values: CREATE_OBS, UPDATE_OBS, KEEP_OBS, and REQUIRES_REVIEW. The value is null when the action cannot be determined. An approved branch with an unmodifiable type is KEEP_OBS, accompanied by a TYPE_IMMUTABLE_KEEP_OBS warning.</p>
         * 
         * <strong>example:</strong>
         * <p>UPDATE_OBS</p>
         */
        public Builder action(String action) {
            this.action = action;
            return this;
        }

        /**
         * <p>The desired policy candidate references. This is an array of actual strings that completely retains the equivalent candidate references of the desired configuration, bound to the same object in the current version. The value can be null when it cannot be determined. It is not stringified or replaced with actual retained references.</p>
         */
        public Builder desiredCandidateRefs(java.util.List<String> desiredCandidateRefs) {
            this.desiredCandidateRefs = desiredCandidateRefs;
            return this;
        }

        /**
         * <p>The desired configuration source that can be determined, such as CMS, ARMS, or OBS. This is used to distinguish from the actual result where content equivalence prevents writing or type constraints retain OBS. The value is null when it is not determined.</p>
         * 
         * <strong>example:</strong>
         * <p>OBS</p>
         */
        public Builder desiredSource(String desiredSource) {
            this.desiredSource = desiredSource;
            return this;
        }

        /**
         * <p>The fallback policy. The value is KEEP_LATEST when the fallback is used. The value is null when no fallback is used. Default values are not added to mask pending states.</p>
         * 
         * <strong>example:</strong>
         * <p>KEEP_LATEST</p>
         */
        public Builder fallbackPolicy(String fallbackPolicy) {
            this.fallbackPolicy = fallbackPolicy;
            return this;
        }

        /**
         * <p>Specifies whether the fallback for a missing preferred source is used. This is a Boolean value. The value is true only when the complete input confirms that the preferred source is missing. If the preferred source exists but is contradictory, fails to parse, or is unwritable, it is not treated as a missing fallback.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder fallbackUsed(Boolean fallbackUsed) {
            this.fallbackUsed = fallbackUsed;
            return this;
        }

        /**
         * <p>The opaque target identity key in the current result, which is associated with the object from the original List or Get operation. It is not a bare identifier, physical row ID, or authorization credential.</p>
         * 
         * <strong>example:</strong>
         * <p>opaque-example-contact-key</p>
         */
        public Builder objectKey(String objectKey) {
            this.objectKey = objectKey;
            return this;
        }

        /**
         * <p>The object type, such as CONTACT, CONTACT_GROUP, ALERT_ROBOT, or WEBHOOK. Schedules are not included. The same identifier with different types or custom types are treated as independent identities.</p>
         * 
         * <strong>example:</strong>
         * <p>CONTACT</p>
         */
        public Builder objectType(String objectType) {
            this.objectType = objectType;
            return this;
        }

        /**
         * <p>The observation time in ISO 8601 format, including the time zone. This is the last complete evaluation time for this identity. Switching policies does not update this time.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-11-17T17:00:02+08:00</p>
         */
        public Builder observedAt(String observedAt) {
            this.observedAt = observedAt;
            return this;
        }

        /**
         * <p>The preferred policy source, which corresponds to CMS, ARMS, or OBS. The value is null when KEEP_LATEST has no single preference or cannot be determined. The CMS source enumeration is not changed to CMS1.0.</p>
         * 
         * <strong>example:</strong>
         * <p>CMS</p>
         */
        public Builder preferredSource(String preferredSource) {
            this.preferredSource = preferredSource;
            return this;
        }

        /**
         * <p>The configuration quality warning. This is the security warning code, such as CONFIG_QUALITY or TYPE_IMMUTABLE_KEEP_OBS. The value is null when there is no warning. A determinable retention policy does not imply that quality issues are resolved.</p>
         * 
         * <strong>example:</strong>
         * <p>The OBS candidate lacks a name, which may affect O&amp;M identification after retention</p>
         */
        public Builder qualityWarning(String qualityWarning) {
            this.qualityWarning = qualityWarning;
            return this;
        }

        /**
         * <p>The preview reason. This is the security decision code saved by the backend, such as PREFERRED_SOURCE_PRESENT, PREFERRED_SOURCE_ABSENT, CONTENT_EQUAL, DIRECT_ROBOT_PREFERRED, SAME_SOURCE_DIFFERENCE, SAME_SOURCE_TIME_AMBIGUOUS, or RESULT_REDETECTION_REQUIRED. The replication policy algorithm is not executed on the page.</p>
         * 
         * <strong>example:</strong>
         * <p>The Webhook URLs of the CMS and OBS candidates are inconsistent. CMS is retained according to the policy</p>
         */
        public Builder reason(String reason) {
            this.reason = reason;
            return this;
        }

        /**
         * <p>The expected retained candidate references. This is an array of actual strings that retains all equivalent origins. The references must belong to the same object candidate set in the current result. The value can be null when it cannot be determined. An empty array does not indicate successful deletion and is not converted to a JSON string.</p>
         */
        public Builder retainedCandidateRefs(java.util.List<String> retainedCandidateRefs) {
            this.retainedCandidateRefs = retainedCandidateRefs;
            return this;
        }

        /**
         * <p>The expected actual retained configuration source, such as CMS, ARMS, or OBS. KEEP_OBS points to the OBS that is actually kept without being written. This indicates the configuration source rather than the physical authoritative table. The value is null when it cannot be determined.</p>
         * 
         * <strong>example:</strong>
         * <p>CMS</p>
         */
        public Builder retainedSource(String retainedSource) {
            this.retainedSource = retainedSource;
            return this;
        }

        /**
         * <p>The preview state. Valid values: AVAILABLE: The decision can be accurately expressed. UNAVAILABLE: The basis is missing or the candidate is pending, and the first one is not arbitrarily selected. NOT_ENABLED: The capability is not enabled. AVAILABLE does not imply that the entire account is migrated or that VERIFY has passed.</p>
         * 
         * <strong>example:</strong>
         * <p>AVAILABLE</p>
         */
        public Builder state(String state) {
            this.state = state;
            return this;
        }

        public AlertTargetConflictPolicyPreview build() {
            return new AlertTargetConflictPolicyPreview(this);
        } 

    } 

}
