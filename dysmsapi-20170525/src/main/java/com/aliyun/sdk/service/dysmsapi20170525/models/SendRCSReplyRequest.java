// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.dysmsapi20170525.models;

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
 * {@link SendRCSReplyRequest} extends {@link RequestModel}
 *
 * <p>SendRCSReplyRequest</p>
 */
public class SendRCSReplyRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("InReplyToRcsID")
    @com.aliyun.core.annotation.Validation(required = true)
    private String inReplyToRcsID;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OutId")
    private String outId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PhoneNumbers")
    @com.aliyun.core.annotation.Validation(required = true)
    private String phoneNumbers;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SignName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String signName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TemplateCode")
    @com.aliyun.core.annotation.Validation(required = true)
    private String templateCode;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TemplateParam")
    private String templateParam;

    private SendRCSReplyRequest(Builder builder) {
        super(builder);
        this.inReplyToRcsID = builder.inReplyToRcsID;
        this.outId = builder.outId;
        this.phoneNumbers = builder.phoneNumbers;
        this.signName = builder.signName;
        this.templateCode = builder.templateCode;
        this.templateParam = builder.templateParam;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SendRCSReplyRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return inReplyToRcsID
     */
    public String getInReplyToRcsID() {
        return this.inReplyToRcsID;
    }

    /**
     * @return outId
     */
    public String getOutId() {
        return this.outId;
    }

    /**
     * @return phoneNumbers
     */
    public String getPhoneNumbers() {
        return this.phoneNumbers;
    }

    /**
     * @return signName
     */
    public String getSignName() {
        return this.signName;
    }

    /**
     * @return templateCode
     */
    public String getTemplateCode() {
        return this.templateCode;
    }

    /**
     * @return templateParam
     */
    public String getTemplateParam() {
        return this.templateParam;
    }

    public static final class Builder extends Request.Builder<SendRCSReplyRequest, Builder> {
        private String inReplyToRcsID; 
        private String outId; 
        private String phoneNumbers; 
        private String signName; 
        private String templateCode; 
        private String templateParam; 

        private Builder() {
            super();
        } 

        private Builder(SendRCSReplyRequest request) {
            super(request);
            this.inReplyToRcsID = request.inReplyToRcsID;
            this.outId = request.outId;
            this.phoneNumbers = request.phoneNumbers;
            this.signName = request.signName;
            this.templateCode = request.templateCode;
            this.templateParam = request.templateParam;
        } 

        /**
         * <p>The target RcsID to reply to. You can only specify the rcs_id of the user&quot;s upstream message. Do not specify the ID of a downstream message.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>100000096034031_1552101_03304904325170151776946304855</p>
         */
        public Builder inReplyToRcsID(String inReplyToRcsID) {
            this.putQueryParameter("InReplyToRcsID", inReplyToRcsID);
            this.inReplyToRcsID = inReplyToRcsID;
            return this;
        }

        /**
         * <p>The external transaction ID extension field. This field is included in the receipt message.</p>
         * 
         * <strong>example:</strong>
         * <p>12391244932857</p>
         */
        public Builder outId(String outId) {
            this.putQueryParameter("OutId", outId);
            this.outId = outId;
            return this;
        }

        /**
         * <p>The 11-digit mobile phone number.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>13500001234</p>
         */
        public Builder phoneNumbers(String phoneNumbers) {
            this.putQueryParameter("PhoneNumbers", phoneNumbers);
            this.phoneNumbers = phoneNumbers;
            return this;
        }

        /**
         * <p>The name of the SMS signature.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>Alibaba Cloud 5G Message</p>
         */
        public Builder signName(String signName) {
            this.putQueryParameter("SignName", signName);
            this.signName = signName;
            return this;
        }

        /**
         * <p>The template code.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>RCS_SMS_10001052</p>
         */
        public Builder templateCode(String templateCode) {
            this.putQueryParameter("TemplateCode", templateCode);
            this.templateCode = templateCode;
            return this;
        }

        /**
         * <p>The template parameters in JSON format. Example: {&quot;username&quot;:&quot;Alice&quot;,&quot;account&quot;:&quot;1001112&quot;}.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;username&quot;:&quot;Alice&quot;,&quot;account&quot;:&quot;1001112&quot;}</p>
         */
        public Builder templateParam(String templateParam) {
            this.putQueryParameter("TemplateParam", templateParam);
            this.templateParam = templateParam;
            return this;
        }

        @Override
        public SendRCSReplyRequest build() {
            return new SendRCSReplyRequest(this);
        } 

    } 

}
