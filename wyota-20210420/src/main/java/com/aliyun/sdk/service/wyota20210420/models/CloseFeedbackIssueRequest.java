// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.wyota20210420.models;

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
 * {@link CloseFeedbackIssueRequest} extends {@link RequestModel}
 *
 * <p>CloseFeedbackIssueRequest</p>
 */
public class CloseFeedbackIssueRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("CloseReason")
    private String closeReason;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("IssueId")
    private Long issueId;

    private CloseFeedbackIssueRequest(Builder builder) {
        super(builder);
        this.closeReason = builder.closeReason;
        this.issueId = builder.issueId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CloseFeedbackIssueRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return closeReason
     */
    public String getCloseReason() {
        return this.closeReason;
    }

    /**
     * @return issueId
     */
    public Long getIssueId() {
        return this.issueId;
    }

    public static final class Builder extends Request.Builder<CloseFeedbackIssueRequest, Builder> {
        private String closeReason; 
        private Long issueId; 

        private Builder() {
            super();
        } 

        private Builder(CloseFeedbackIssueRequest request) {
            super(request);
            this.closeReason = request.closeReason;
            this.issueId = request.issueId;
        } 

        /**
         * <p>The reason for closing the feedback issue.</p>
         * 
         * <strong>example:</strong>
         * <p>The issue has been resolved</p>
         */
        public Builder closeReason(String closeReason) {
            this.putBodyParameter("CloseReason", closeReason);
            this.closeReason = closeReason;
            return this;
        }

        /**
         * <p>The ID of the feedback issue to be closed.</p>
         * 
         * <strong>example:</strong>
         * <p>12345</p>
         */
        public Builder issueId(Long issueId) {
            this.putBodyParameter("IssueId", issueId);
            this.issueId = issueId;
            return this;
        }

        @Override
        public CloseFeedbackIssueRequest build() {
            return new CloseFeedbackIssueRequest(this);
        } 

    } 

}
