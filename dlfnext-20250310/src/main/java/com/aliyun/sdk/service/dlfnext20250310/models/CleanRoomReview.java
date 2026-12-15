// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.dlfnext20250310.models;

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
 * {@link CleanRoomReview} extends {@link TeaModel}
 *
 * <p>CleanRoomReview</p>
 */
public class CleanRoomReview extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("comment")
    private String comment;

    @com.aliyun.core.annotation.NameInMap("createdAt")
    private Long createdAt;

    @com.aliyun.core.annotation.NameInMap("decision")
    private String decision;

    @com.aliyun.core.annotation.NameInMap("reviewerAlias")
    private String reviewerAlias;

    @com.aliyun.core.annotation.NameInMap("revision")
    private Integer revision;

    private CleanRoomReview(Builder builder) {
        this.comment = builder.comment;
        this.createdAt = builder.createdAt;
        this.decision = builder.decision;
        this.reviewerAlias = builder.reviewerAlias;
        this.revision = builder.revision;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CleanRoomReview create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return comment
     */
    public String getComment() {
        return this.comment;
    }

    /**
     * @return createdAt
     */
    public Long getCreatedAt() {
        return this.createdAt;
    }

    /**
     * @return decision
     */
    public String getDecision() {
        return this.decision;
    }

    /**
     * @return reviewerAlias
     */
    public String getReviewerAlias() {
        return this.reviewerAlias;
    }

    /**
     * @return revision
     */
    public Integer getRevision() {
        return this.revision;
    }

    public static final class Builder {
        private String comment; 
        private Long createdAt; 
        private String decision; 
        private String reviewerAlias; 
        private Integer revision; 

        private Builder() {
        } 

        private Builder(CleanRoomReview model) {
            this.comment = model.comment;
            this.createdAt = model.createdAt;
            this.decision = model.decision;
            this.reviewerAlias = model.reviewerAlias;
            this.revision = model.revision;
        } 

        /**
         * <p>The approval comments or rejection reasons provided by the reviewer, up to 1,024 characters in length.</p>
         * 
         * <strong>example:</strong>
         * <p>SQL aggregation granularity and row limit validation passed</p>
         */
        public Builder comment(String comment) {
            this.comment = comment;
            return this;
        }

        /**
         * <p>The time when the approval record was submitted. The value is a UNIX timestamp in milliseconds.</p>
         * 
         * <strong>example:</strong>
         * <p>1735693200000</p>
         */
        public Builder createdAt(Long createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        /**
         * <p>The approval decision made by the participant. Valid values: APPROVE (approved) and REJECT (rejected).</p>
         * 
         * <strong>example:</strong>
         * <p>APPROVE</p>
         */
        public Builder decision(String decision) {
            this.decision = decision;
            return this;
        }

        /**
         * <p>The alias of the participant who submitted the approval record.</p>
         * 
         * <strong>example:</strong>
         * <p>partner_b</p>
         */
        public Builder reviewerAlias(String reviewerAlias) {
            this.reviewerAlias = reviewerAlias;
            return this;
        }

        /**
         * <p>The revision number of the analysis corresponding to this approval record.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder revision(Integer revision) {
            this.revision = revision;
            return this;
        }

        public CleanRoomReview build() {
            return new CleanRoomReview(this);
        } 

    } 

}
