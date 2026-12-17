// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.agency20250227.models;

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
 * {@link IntelligenceFeedbackRequest} extends {@link RequestModel}
 *
 * <p>IntelligenceFeedbackRequest</p>
 */
public class IntelligenceFeedbackRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("FeedbackInfo")
    private String feedbackInfo;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("FeedbackJson")
    private String feedbackJson;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("GroupId")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long groupId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("OpportunityId")
    private String opportunityId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("OpportunityName")
    private String opportunityName;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("TargetStatus")
    @com.aliyun.core.annotation.Validation(required = true)
    private Integer targetStatus;

    private IntelligenceFeedbackRequest(Builder builder) {
        super(builder);
        this.feedbackInfo = builder.feedbackInfo;
        this.feedbackJson = builder.feedbackJson;
        this.groupId = builder.groupId;
        this.opportunityId = builder.opportunityId;
        this.opportunityName = builder.opportunityName;
        this.targetStatus = builder.targetStatus;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static IntelligenceFeedbackRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return feedbackInfo
     */
    public String getFeedbackInfo() {
        return this.feedbackInfo;
    }

    /**
     * @return feedbackJson
     */
    public String getFeedbackJson() {
        return this.feedbackJson;
    }

    /**
     * @return groupId
     */
    public Long getGroupId() {
        return this.groupId;
    }

    /**
     * @return opportunityId
     */
    public String getOpportunityId() {
        return this.opportunityId;
    }

    /**
     * @return opportunityName
     */
    public String getOpportunityName() {
        return this.opportunityName;
    }

    /**
     * @return targetStatus
     */
    public Integer getTargetStatus() {
        return this.targetStatus;
    }

    public static final class Builder extends Request.Builder<IntelligenceFeedbackRequest, Builder> {
        private String feedbackInfo; 
        private String feedbackJson; 
        private Long groupId; 
        private String opportunityId; 
        private String opportunityName; 
        private Integer targetStatus; 

        private Builder() {
            super();
        } 

        private Builder(IntelligenceFeedbackRequest request) {
            super(request);
            this.feedbackInfo = request.feedbackInfo;
            this.feedbackJson = request.feedbackJson;
            this.groupId = request.groupId;
            this.opportunityId = request.opportunityId;
            this.opportunityName = request.opportunityName;
            this.targetStatus = request.targetStatus;
        } 

        /**
         * <p>The feedback information. This parameter is required when TargetStatus is set to 3 or 4.</p>
         * 
         * <strong>example:</strong>
         * <p>Contacted the customer. The customer has placed an order</p>
         */
        public Builder feedbackInfo(String feedbackInfo) {
            this.putBodyParameter("FeedbackInfo", feedbackInfo);
            this.feedbackInfo = feedbackInfo;
            return this;
        }

        /**
         * <p>The structured feedback in JSON format.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;wechatcontact&quot;:&quot;No&quot;,&quot;employee_count&quot;:&quot;1&quot;,&quot;OVMaaS&quot;:&quot;1&quot;,&quot;rd_staff_count&quot;:&quot;1&quot;,&quot;OVCloud&quot;:&quot;1&quot;}</p>
         */
        public Builder feedbackJson(String feedbackJson) {
            this.putBodyParameter("FeedbackJson", feedbackJson);
            this.feedbackJson = feedbackJson;
            return this;
        }

        /**
         * <p>The ID of the intelligence group.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>12331</p>
         */
        public Builder groupId(Long groupId) {
            this.putBodyParameter("GroupId", groupId);
            this.groupId = groupId;
            return this;
        }

        /**
         * <p>The ID of the associated opportunity.</p>
         * 
         * <strong>example:</strong>
         * <p>202610121123</p>
         */
        public Builder opportunityId(String opportunityId) {
            this.putBodyParameter("OpportunityId", opportunityId);
            this.opportunityId = opportunityId;
            return this;
        }

        /**
         * <p>The name of the associated opportunity.</p>
         * 
         * <strong>example:</strong>
         * <p>Cloud migration opportunity</p>
         */
        public Builder opportunityName(String opportunityName) {
            this.putBodyParameter("OpportunityName", opportunityName);
            this.opportunityName = opportunityName;
            return this;
        }

        /**
         * <p>The target status. Valid values: 2: following up, 3: no intention, 4: intention.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        public Builder targetStatus(Integer targetStatus) {
            this.putBodyParameter("TargetStatus", targetStatus);
            this.targetStatus = targetStatus;
            return this;
        }

        @Override
        public IntelligenceFeedbackRequest build() {
            return new IntelligenceFeedbackRequest(this);
        } 

    } 

}
