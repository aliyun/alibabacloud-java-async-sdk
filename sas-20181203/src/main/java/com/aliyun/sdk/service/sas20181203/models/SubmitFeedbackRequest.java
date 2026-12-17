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
 * {@link SubmitFeedbackRequest} extends {@link RequestModel}
 *
 * <p>SubmitFeedbackRequest</p>
 */
public class SubmitFeedbackRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("UserAttachments")
    private java.util.List<String> userAttachments;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("UserContent")
    @com.aliyun.core.annotation.Validation(required = true)
    private String userContent;

    private SubmitFeedbackRequest(Builder builder) {
        super(builder);
        this.userAttachments = builder.userAttachments;
        this.userContent = builder.userContent;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SubmitFeedbackRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return userAttachments
     */
    public java.util.List<String> getUserAttachments() {
        return this.userAttachments;
    }

    /**
     * @return userContent
     */
    public String getUserContent() {
        return this.userContent;
    }

    public static final class Builder extends Request.Builder<SubmitFeedbackRequest, Builder> {
        private java.util.List<String> userAttachments; 
        private String userContent; 

        private Builder() {
            super();
        } 

        private Builder(SubmitFeedbackRequest request) {
            super(request);
            this.userAttachments = request.userAttachments;
            this.userContent = request.userContent;
        } 

        /**
         * <p>The list of keys for the uploaded attachments.</p>
         */
        public Builder userAttachments(java.util.List<String> userAttachments) {
            this.putQueryParameter("UserAttachments", userAttachments);
            this.userAttachments = userAttachments;
            return this;
        }

        /**
         * <p>The feedback content.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>The &quot;field&quot; field needs to be made accessible.</p>
         */
        public Builder userContent(String userContent) {
            this.putQueryParameter("UserContent", userContent);
            this.userContent = userContent;
            return this;
        }

        @Override
        public SubmitFeedbackRequest build() {
            return new SubmitFeedbackRequest(this);
        } 

    } 

}
