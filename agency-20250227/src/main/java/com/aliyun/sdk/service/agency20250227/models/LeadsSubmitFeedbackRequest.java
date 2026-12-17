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
 * {@link LeadsSubmitFeedbackRequest} extends {@link RequestModel}
 *
 * <p>LeadsSubmitFeedbackRequest</p>
 */
public class LeadsSubmitFeedbackRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("FeedbackInfo")
    private String feedbackInfo;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("FeedbackJson")
    private String feedbackJson;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("LeadsId")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long leadsId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("LeadsStatus")
    @com.aliyun.core.annotation.Validation(required = true)
    private Integer leadsStatus;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("NoIntentionReason")
    private String noIntentionReason;

    private LeadsSubmitFeedbackRequest(Builder builder) {
        super(builder);
        this.feedbackInfo = builder.feedbackInfo;
        this.feedbackJson = builder.feedbackJson;
        this.leadsId = builder.leadsId;
        this.leadsStatus = builder.leadsStatus;
        this.noIntentionReason = builder.noIntentionReason;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static LeadsSubmitFeedbackRequest create() {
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
     * @return leadsId
     */
    public Long getLeadsId() {
        return this.leadsId;
    }

    /**
     * @return leadsStatus
     */
    public Integer getLeadsStatus() {
        return this.leadsStatus;
    }

    /**
     * @return noIntentionReason
     */
    public String getNoIntentionReason() {
        return this.noIntentionReason;
    }

    public static final class Builder extends Request.Builder<LeadsSubmitFeedbackRequest, Builder> {
        private String feedbackInfo; 
        private String feedbackJson; 
        private Long leadsId; 
        private Integer leadsStatus; 
        private String noIntentionReason; 

        private Builder() {
            super();
        } 

        private Builder(LeadsSubmitFeedbackRequest request) {
            super(request);
            this.feedbackInfo = request.feedbackInfo;
            this.feedbackJson = request.feedbackJson;
            this.leadsId = request.leadsId;
            this.leadsStatus = request.leadsStatus;
            this.noIntentionReason = request.noIntentionReason;
        } 

        /**
         * <p>The feedback information. This parameter is required when NoIntentionReason is set to other.</p>
         * 
         * <strong>example:</strong>
         * <p>Interested. The customer has placed an order</p>
         */
        public Builder feedbackInfo(String feedbackInfo) {
            this.putBodyParameter("FeedbackInfo", feedbackInfo);
            this.feedbackInfo = feedbackInfo;
            return this;
        }

        /**
         * <p>The structured feedback JSON.</p>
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
         * <p>The lead ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>12321</p>
         */
        public Builder leadsId(Long leadsId) {
            this.putBodyParameter("LeadsId", leadsId);
            this.leadsId = leadsId;
            return this;
        }

        /**
         * <p>The target lead status. Valid values: 2: Following up. 3: No interest. 4: Interested.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        public Builder leadsStatus(Integer leadsStatus) {
            this.putBodyParameter("LeadsStatus", leadsStatus);
            this.leadsStatus = leadsStatus;
            return this;
        }

        /**
         * <p>The reason for no interest. This parameter is required when LeadsStatus is set to 3. Valid values:</p>
         * <ul>
         * <li>refuse: The customer explicitly refuses contact.</li>
         * <li>competitor: The customer already uses a competitor.</li>
         * <li>closed: The customer&quot;s business is closed.</li>
         * <li>unreachable: The customer cannot be reached.</li>
         * <li>other: Other reasons.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>efuse</p>
         */
        public Builder noIntentionReason(String noIntentionReason) {
            this.putBodyParameter("NoIntentionReason", noIntentionReason);
            this.noIntentionReason = noIntentionReason;
            return this;
        }

        @Override
        public LeadsSubmitFeedbackRequest build() {
            return new LeadsSubmitFeedbackRequest(this);
        } 

    } 

}
