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
 * {@link AlertTargetConflictQualityIssue} extends {@link TeaModel}
 *
 * <p>AlertTargetConflictQualityIssue</p>
 */
public class AlertTargetConflictQualityIssue extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("candidateRef")
    private String candidateRef;

    @com.aliyun.core.annotation.NameInMap("fieldRef")
    private String fieldRef;

    @com.aliyun.core.annotation.NameInMap("identifier")
    private String identifier;

    @com.aliyun.core.annotation.NameInMap("issueCode")
    private String issueCode;

    @com.aliyun.core.annotation.NameInMap("issueKey")
    private String issueKey;

    @com.aliyun.core.annotation.NameInMap("message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("name")
    private String name;

    @com.aliyun.core.annotation.NameInMap("objectKey")
    private String objectKey;

    @com.aliyun.core.annotation.NameInMap("objectType")
    private String objectType;

    @com.aliyun.core.annotation.NameInMap("observedAt")
    private String observedAt;

    @com.aliyun.core.annotation.NameInMap("originKind")
    private String originKind;

    @com.aliyun.core.annotation.NameInMap("source")
    private String source;

    private AlertTargetConflictQualityIssue(Builder builder) {
        this.candidateRef = builder.candidateRef;
        this.fieldRef = builder.fieldRef;
        this.identifier = builder.identifier;
        this.issueCode = builder.issueCode;
        this.issueKey = builder.issueKey;
        this.message = builder.message;
        this.name = builder.name;
        this.objectKey = builder.objectKey;
        this.objectType = builder.objectType;
        this.observedAt = builder.observedAt;
        this.originKind = builder.originKind;
        this.source = builder.source;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static AlertTargetConflictQualityIssue create() {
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
     * @return fieldRef
     */
    public String getFieldRef() {
        return this.fieldRef;
    }

    /**
     * @return identifier
     */
    public String getIdentifier() {
        return this.identifier;
    }

    /**
     * @return issueCode
     */
    public String getIssueCode() {
        return this.issueCode;
    }

    /**
     * @return issueKey
     */
    public String getIssueKey() {
        return this.issueKey;
    }

    /**
     * @return message
     */
    public String getMessage() {
        return this.message;
    }

    /**
     * @return name
     */
    public String getName() {
        return this.name;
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
     * @return originKind
     */
    public String getOriginKind() {
        return this.originKind;
    }

    /**
     * @return source
     */
    public String getSource() {
        return this.source;
    }

    public static final class Builder {
        private String candidateRef; 
        private String fieldRef; 
        private String identifier; 
        private String issueCode; 
        private String issueKey; 
        private String message; 
        private String name; 
        private String objectKey; 
        private String objectType; 
        private String observedAt; 
        private String originKind; 
        private String source; 

        private Builder() {
        } 

        private Builder(AlertTargetConflictQualityIssue model) {
            this.candidateRef = model.candidateRef;
            this.fieldRef = model.fieldRef;
            this.identifier = model.identifier;
            this.issueCode = model.issueCode;
            this.issueKey = model.issueKey;
            this.message = model.message;
            this.name = model.name;
            this.objectKey = model.objectKey;
            this.objectType = model.objectType;
            this.observedAt = model.observedAt;
            this.originKind = model.originKind;
            this.source = model.source;
        } 

        /**
         * <p>The security candidate reference where the configuration quality issue occurs.</p>
         * 
         * <strong>example:</strong>
         * <p>opaque-obs-1</p>
         */
        public Builder candidateRef(String candidateRef) {
            this.candidateRef = candidateRef;
            return this;
        }

        /**
         * <p>The secure opaque reference to the associated field, which can be empty.</p>
         * 
         * <strong>example:</strong>
         * <p>name</p>
         */
        public Builder fieldRef(String fieldRef) {
            this.fieldRef = fieldRef;
            return this;
        }

        /**
         * <p>The business identifier saved and returned as-is by the new detection without masking.</p>
         * 
         * <strong>example:</strong>
         * <p>obs-contact-2002</p>
         */
        public Builder identifier(String identifier) {
            this.identifier = identifier;
            return this;
        }

        /**
         * <p>The security configuration quality rule code, which does not include the original configuration or parsing exceptions.</p>
         * 
         * <strong>example:</strong>
         * <p>MISSING_NAME</p>
         */
        public Builder issueCode(String issueCode) {
            this.issueCode = issueCode;
            return this;
        }

        /**
         * <p>The opaque quality prompt key bound to the current version.</p>
         * 
         * <strong>example:</strong>
         * <p>qi-0001</p>
         */
        public Builder issueKey(String issueKey) {
            this.issueKey = issueKey;
            return this;
        }

        /**
         * <p>The general security description, which does not include URLs, dynamic sensitive keys, credentials, or original configurations.</p>
         * 
         * <strong>example:</strong>
         * <p>The candidate is missing a name, which may affect O&amp;M identification if retained</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>The object name saved and returned as-is by the new detection without masking and displayed in plain text.</p>
         * 
         * <strong>example:</strong>
         * <p>oncall-backup</p>
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * <p>The opaque key associated with the target identity, which does not prove that this object simultaneously has content conflicts.</p>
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
         * <p>The complete observation time when this prompt is generated, in ISO 8601 format including the time zone.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-11-17T17:00:02+08:00</p>
         */
        public Builder observedAt(String observedAt) {
            this.observedAt = observedAt;
            return this;
        }

        /**
         * <p>The security origin type that distinguishes independent objects from contact derivatives.</p>
         * 
         * <strong>example:</strong>
         * <p>OBS_CONTACT</p>
         */
        public Builder originKind(String originKind) {
            this.originKind = originKind;
            return this;
        }

        /**
         * <p>The CMS or ARMS source read in the current round or its derivatives, which does not drive OBS-only quality scans.</p>
         * 
         * <strong>example:</strong>
         * <p>OBS</p>
         */
        public Builder source(String source) {
            this.source = source;
            return this;
        }

        public AlertTargetConflictQualityIssue build() {
            return new AlertTargetConflictQualityIssue(this);
        } 

    } 

}
