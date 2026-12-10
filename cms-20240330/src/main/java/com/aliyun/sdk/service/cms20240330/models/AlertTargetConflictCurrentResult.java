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
 * {@link AlertTargetConflictCurrentResult} extends {@link TeaModel}
 *
 * <p>AlertTargetConflictCurrentResult</p>
 */
public class AlertTargetConflictCurrentResult extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("conflictCount")
    private Long conflictCount;

    @com.aliyun.core.annotation.NameInMap("countsByType")
    private AlertTargetConflictCountsByType countsByType;

    @com.aliyun.core.annotation.NameInMap("dataBasis")
    private String dataBasis;

    @com.aliyun.core.annotation.NameInMap("publishedAt")
    private String publishedAt;

    @com.aliyun.core.annotation.NameInMap("qualityIssueCount")
    private Long qualityIssueCount;

    @com.aliyun.core.annotation.NameInMap("readCompletedAt")
    private String readCompletedAt;

    @com.aliyun.core.annotation.NameInMap("readStartedAt")
    private String readStartedAt;

    @com.aliyun.core.annotation.NameInMap("resultVersion")
    private String resultVersion;

    @com.aliyun.core.annotation.NameInMap("ruleVersion")
    private String ruleVersion;

    @com.aliyun.core.annotation.NameInMap("scope")
    private AlertTargetConflictScope scope;

    private AlertTargetConflictCurrentResult(Builder builder) {
        this.conflictCount = builder.conflictCount;
        this.countsByType = builder.countsByType;
        this.dataBasis = builder.dataBasis;
        this.publishedAt = builder.publishedAt;
        this.qualityIssueCount = builder.qualityIssueCount;
        this.readCompletedAt = builder.readCompletedAt;
        this.readStartedAt = builder.readStartedAt;
        this.resultVersion = builder.resultVersion;
        this.ruleVersion = builder.ruleVersion;
        this.scope = builder.scope;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static AlertTargetConflictCurrentResult create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return conflictCount
     */
    public Long getConflictCount() {
        return this.conflictCount;
    }

    /**
     * @return countsByType
     */
    public AlertTargetConflictCountsByType getCountsByType() {
        return this.countsByType;
    }

    /**
     * @return dataBasis
     */
    public String getDataBasis() {
        return this.dataBasis;
    }

    /**
     * @return publishedAt
     */
    public String getPublishedAt() {
        return this.publishedAt;
    }

    /**
     * @return qualityIssueCount
     */
    public Long getQualityIssueCount() {
        return this.qualityIssueCount;
    }

    /**
     * @return readCompletedAt
     */
    public String getReadCompletedAt() {
        return this.readCompletedAt;
    }

    /**
     * @return readStartedAt
     */
    public String getReadStartedAt() {
        return this.readStartedAt;
    }

    /**
     * @return resultVersion
     */
    public String getResultVersion() {
        return this.resultVersion;
    }

    /**
     * @return ruleVersion
     */
    public String getRuleVersion() {
        return this.ruleVersion;
    }

    /**
     * @return scope
     */
    public AlertTargetConflictScope getScope() {
        return this.scope;
    }

    public static final class Builder {
        private Long conflictCount; 
        private AlertTargetConflictCountsByType countsByType; 
        private String dataBasis; 
        private String publishedAt; 
        private Long qualityIssueCount; 
        private String readCompletedAt; 
        private String readStartedAt; 
        private String resultVersion; 
        private String ruleVersion; 
        private AlertTargetConflictScope scope; 

        private Builder() {
        } 

        private Builder(AlertTargetConflictCurrentResult model) {
            this.conflictCount = model.conflictCount;
            this.countsByType = model.countsByType;
            this.dataBasis = model.dataBasis;
            this.publishedAt = model.publishedAt;
            this.qualityIssueCount = model.qualityIssueCount;
            this.readCompletedAt = model.readCompletedAt;
            this.readStartedAt = model.readStartedAt;
            this.resultVersion = model.resultVersion;
            this.ruleVersion = model.ruleVersion;
            this.scope = model.scope;
        } 

        /**
         * <p>The number of deduplicated conflicts by target identity in the current successful result. A value of zero does not indicate the absence of quality prompts.</p>
         * 
         * <strong>example:</strong>
         * <p>12</p>
         */
        public Builder conflictCount(Long conflictCount) {
            this.conflictCount = conflictCount;
            return this;
        }

        /**
         * <p>The number of deduplicated conflicts calculated separately for the four object types, without aggregating comparison pairs and conflict tags.</p>
         */
        public Builder countsByType(AlertTargetConflictCountsByType countsByType) {
            this.countsByType = countsByType;
            return this;
        }

        /**
         * <p>The data basis. CURRENT_UNIFIED_DB_AT_DETECTION indicates the unified database read during detection execution, rather than a historical dry run or the current configuration for each query.</p>
         * 
         * <strong>example:</strong>
         * <p>CURRENT_UNIFIED_DB_AT_DETECTION</p>
         */
        public Builder dataBasis(String dataBasis) {
            this.dataBasis = dataBasis;
            return this;
        }

        /**
         * <p>The time when this result was atomically published in ISO 8601 format, including the time zone.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-11-17T17:02:10+08:00</p>
         */
        public Builder publishedAt(String publishedAt) {
            this.publishedAt = publishedAt;
            return this;
        }

        /**
         * <p>The total number of configuration quality prompts independent of content conflicts. You can retrieve these prompts by paginating through the CONFIG_QUALITY list.</p>
         * 
         * <strong>example:</strong>
         * <p>3</p>
         */
        public Builder qualityIssueCount(Long qualityIssueCount) {
            this.qualityIssueCount = qualityIssueCount;
            return this;
        }

        /**
         * <p>The end time of the read interval for the current round in ISO 8601 format, including the time zone. A single instantaneous snapshot for the entire account is not guaranteed.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-11-17T17:02:07+08:00</p>
         */
        public Builder readCompletedAt(String readCompletedAt) {
            this.readCompletedAt = readCompletedAt;
            return this;
        }

        /**
         * <p>The start time of the read interval for the current round in ISO 8601 format, including the time zone.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-11-17T17:00:02+08:00</p>
         */
        public Builder readStartedAt(String readStartedAt) {
            this.readStartedAt = readStartedAt;
            return this;
        }

        /**
         * <p>The opaque version of the latest successfully published result. It can only match the current result and cannot be used for historical browsing.</p>
         * 
         * <strong>example:</strong>
         * <p>example-d2</p>
         */
        public Builder resultVersion(String resultVersion) {
            this.resultVersion = resultVersion;
            return this;
        }

        /**
         * <p>The fixed comparison rule version that generated this successful result.</p>
         * 
         * <strong>example:</strong>
         * <p>compare-rule-2026-11-01</p>
         */
        public Builder ruleVersion(String ruleVersion) {
            this.ruleVersion = ruleVersion;
            return this;
        }

        /**
         * <p>The detection scope. The fixed scope for the current phase is CMS/ARMS compared against OBS. sourceSystems and objectTypes are string arrays, and the two scope markers are Boolean values, excluding scheduling.</p>
         */
        public Builder scope(AlertTargetConflictScope scope) {
            this.scope = scope;
            return this;
        }

        public AlertTargetConflictCurrentResult build() {
            return new AlertTargetConflictCurrentResult(this);
        } 

    } 

}
