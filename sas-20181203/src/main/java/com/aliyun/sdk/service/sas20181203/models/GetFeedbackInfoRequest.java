// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sas20181203.models;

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
 * {@link GetFeedbackInfoRequest} extends {@link RequestModel}
 *
 * <p>GetFeedbackInfoRequest</p>
 */
public class GetFeedbackInfoRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("FeedbackId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String feedbackId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Lang")
    private String lang;

    private GetFeedbackInfoRequest(Builder builder) {
        super(builder);
        this.feedbackId = builder.feedbackId;
        this.lang = builder.lang;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetFeedbackInfoRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return feedbackId
     */
    public String getFeedbackId() {
        return this.feedbackId;
    }

    /**
     * @return lang
     */
    public String getLang() {
        return this.lang;
    }

    public static final class Builder extends Request.Builder<GetFeedbackInfoRequest, Builder> {
        private String feedbackId; 
        private String lang; 

        private Builder() {
            super();
        } 

        private Builder(GetFeedbackInfoRequest request) {
            super(request);
            this.feedbackId = request.feedbackId;
            this.lang = request.lang;
        } 

        /**
         * <p>The ID of the feedback ticket.</p>
         * <blockquote>
         * <p>You can call the <a href="~~ListFeedback~~">ListFeedback</a> operation to obtain this parameter.</p>
         * </blockquote>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>818a1fa5-42d8-48d8-8a24-8d67ed9e****</p>
         */
        public Builder feedbackId(String feedbackId) {
            this.putQueryParameter("FeedbackId", feedbackId);
            this.feedbackId = feedbackId;
            return this;
        }

        /**
         * <p>The language of the request and response messages. Default value: <strong>zh</strong>. Valid values:</p>
         * <ul>
         * <li><strong>zh</strong>: Chinese.</li>
         * <li><strong>en</strong>: English.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>zh</p>
         */
        public Builder lang(String lang) {
            this.putQueryParameter("Lang", lang);
            this.lang = lang;
            return this;
        }

        @Override
        public GetFeedbackInfoRequest build() {
            return new GetFeedbackInfoRequest(this);
        } 

    } 

}
