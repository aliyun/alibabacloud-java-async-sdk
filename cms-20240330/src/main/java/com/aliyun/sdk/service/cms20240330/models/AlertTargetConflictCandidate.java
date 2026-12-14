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
         * <p>The opaque reference that binds the current result version and ObjectKey. It is not a long-term business ID or authorization credential.</p>
         * 
         * <strong>example:</strong>
         * <p>BBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBBA</p>
         */
        public Builder candidateRef(String candidateRef) {
            this.candidateRef = candidateRef;
            return this;
        }

        /**
         * <p>The replica modification time in ISO 8601 format, including the time zone. It is interpreted based on the actual database time zone and precision, is not the DTS catch-up time, and can be empty.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-11-17T09:00:02Z</p>
         */
        public Builder gmtModified(String gmtModified) {
            this.gmtModified = gmtModified;
            return this;
        }

        /**
         * <p>The original identifier variant of this candidate saved and returned as-is by the new detection. It is not masked and is not used to replace the opaque ObjectKey.</p>
         * 
         * <strong>example:</strong>
         * <p>cms-contact-1001</p>
         */
        public Builder identifier(String identifier) {
            this.identifier = identifier;
            return this;
        }

        /**
         * <p>The candidate name saved and returned as-is by the new detection. It is not masked, is displayed as plain text, and does not execute any embedded HTML.</p>
         * 
         * <strong>example:</strong>
         * <p>On-call contact</p>
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * <p>The observation time in ISO 8601 format, including the time zone. It indicates the time when this candidate was last fully observed during the current detection.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-11-17T09:00:02Z</p>
         */
        public Builder observedAt(String observedAt) {
            this.observedAt = observedAt;
            return this;
        }

        /**
         * <p>The origin type, such as DIRECT_WEBHOOK or CONTACT_CALLBACK. It distinguishes independent objects from contact-derived artifacts.</p>
         * 
         * <strong>example:</strong>
         * <p>DIRECT_CONTACT</p>
         */
        public Builder originKind(String originKind) {
            this.originKind = originKind;
            return this;
        }

        /**
         * <p>The origin summary. Equivalent candidates can retain multiple origins. The business identifiers and names of the origins from the new detection are saved and returned as-is without data masking, and physical row IDs are not returned.</p>
         */
        public Builder origins(java.util.List<AlertTargetConflictOrigin> origins) {
            this.origins = origins;
            return this;
        }

        /**
         * <p>The source of the candidate, such as CMS, ARMS, or OBS. This is result metadata, not a customer input parameter for selecting the detection scope.</p>
         * 
         * <strong>example:</strong>
         * <p>CMS</p>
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
