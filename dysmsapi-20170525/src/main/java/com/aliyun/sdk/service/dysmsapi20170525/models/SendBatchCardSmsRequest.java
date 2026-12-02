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
 * {@link SendBatchCardSmsRequest} extends {@link RequestModel}
 *
 * <p>SendBatchCardSmsRequest</p>
 */
public class SendBatchCardSmsRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CardTemplateCode")
    @com.aliyun.core.annotation.Validation(required = true)
    private String cardTemplateCode;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CardTemplateParamJson")
    private String cardTemplateParamJson;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DigitalTemplateCode")
    private String digitalTemplateCode;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DigitalTemplateParamJson")
    private String digitalTemplateParamJson;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("FallbackType")
    @com.aliyun.core.annotation.Validation(required = true)
    private String fallbackType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OutId")
    private String outId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PhoneNumberJson")
    @com.aliyun.core.annotation.Validation(required = true)
    private String phoneNumberJson;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SignNameJson")
    @com.aliyun.core.annotation.Validation(required = true)
    private String signNameJson;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SmsTemplateCode")
    private String smsTemplateCode;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SmsTemplateParamJson")
    private String smsTemplateParamJson;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SmsUpExtendCodeJson")
    private String smsUpExtendCodeJson;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TemplateCode")
    private String templateCode;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TemplateParamJson")
    private String templateParamJson;

    private SendBatchCardSmsRequest(Builder builder) {
        super(builder);
        this.cardTemplateCode = builder.cardTemplateCode;
        this.cardTemplateParamJson = builder.cardTemplateParamJson;
        this.digitalTemplateCode = builder.digitalTemplateCode;
        this.digitalTemplateParamJson = builder.digitalTemplateParamJson;
        this.fallbackType = builder.fallbackType;
        this.outId = builder.outId;
        this.phoneNumberJson = builder.phoneNumberJson;
        this.signNameJson = builder.signNameJson;
        this.smsTemplateCode = builder.smsTemplateCode;
        this.smsTemplateParamJson = builder.smsTemplateParamJson;
        this.smsUpExtendCodeJson = builder.smsUpExtendCodeJson;
        this.templateCode = builder.templateCode;
        this.templateParamJson = builder.templateParamJson;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SendBatchCardSmsRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return cardTemplateCode
     */
    public String getCardTemplateCode() {
        return this.cardTemplateCode;
    }

    /**
     * @return cardTemplateParamJson
     */
    public String getCardTemplateParamJson() {
        return this.cardTemplateParamJson;
    }

    /**
     * @return digitalTemplateCode
     */
    public String getDigitalTemplateCode() {
        return this.digitalTemplateCode;
    }

    /**
     * @return digitalTemplateParamJson
     */
    public String getDigitalTemplateParamJson() {
        return this.digitalTemplateParamJson;
    }

    /**
     * @return fallbackType
     */
    public String getFallbackType() {
        return this.fallbackType;
    }

    /**
     * @return outId
     */
    public String getOutId() {
        return this.outId;
    }

    /**
     * @return phoneNumberJson
     */
    public String getPhoneNumberJson() {
        return this.phoneNumberJson;
    }

    /**
     * @return signNameJson
     */
    public String getSignNameJson() {
        return this.signNameJson;
    }

    /**
     * @return smsTemplateCode
     */
    public String getSmsTemplateCode() {
        return this.smsTemplateCode;
    }

    /**
     * @return smsTemplateParamJson
     */
    public String getSmsTemplateParamJson() {
        return this.smsTemplateParamJson;
    }

    /**
     * @return smsUpExtendCodeJson
     */
    public String getSmsUpExtendCodeJson() {
        return this.smsUpExtendCodeJson;
    }

    /**
     * @return templateCode
     */
    public String getTemplateCode() {
        return this.templateCode;
    }

    /**
     * @return templateParamJson
     */
    public String getTemplateParamJson() {
        return this.templateParamJson;
    }

    public static final class Builder extends Request.Builder<SendBatchCardSmsRequest, Builder> {
        private String cardTemplateCode; 
        private String cardTemplateParamJson; 
        private String digitalTemplateCode; 
        private String digitalTemplateParamJson; 
        private String fallbackType; 
        private String outId; 
        private String phoneNumberJson; 
        private String signNameJson; 
        private String smsTemplateCode; 
        private String smsTemplateParamJson; 
        private String smsUpExtendCodeJson; 
        private String templateCode; 
        private String templateParamJson; 

        private Builder() {
            super();
        } 

        private Builder(SendBatchCardSmsRequest request) {
            super(request);
            this.cardTemplateCode = request.cardTemplateCode;
            this.cardTemplateParamJson = request.cardTemplateParamJson;
            this.digitalTemplateCode = request.digitalTemplateCode;
            this.digitalTemplateParamJson = request.digitalTemplateParamJson;
            this.fallbackType = request.fallbackType;
            this.outId = request.outId;
            this.phoneNumberJson = request.phoneNumberJson;
            this.signNameJson = request.signNameJson;
            this.smsTemplateCode = request.smsTemplateCode;
            this.smsTemplateParamJson = request.smsTemplateParamJson;
            this.smsUpExtendCodeJson = request.smsUpExtendCodeJson;
            this.templateCode = request.templateCode;
            this.templateParamJson = request.templateParamJson;
        } 

        /**
         * <p>The code of the card message template. On the <strong>Card Message</strong> <a href="https://dysms.console.aliyun.com/domestic/card">Template Management</a> page in the console, select a card message template code that has <strong>passed the review</strong>.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>CARD_SMS_3**5</p>
         */
        public Builder cardTemplateCode(String cardTemplateCode) {
            this.putQueryParameter("CardTemplateCode", cardTemplateCode);
            this.cardTemplateCode = cardTemplateCode;
            return this;
        }

        /**
         * <p>The actual values of the variables in the card message template. This parameter is required when the <strong>CardTemplateCode</strong> card message template contains variables.</p>
         * <blockquote>
         * <p>If the JSON contains line breaks, process them according to the standard JSON protocol.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;customurl&quot;:&quot;<a href="http://www.alibaba.com%22,%22dyncParams%22:%22%7B%22a%22:%22hello%22,%22b%22:%22world%22%7D%22%7D%5D">http://www.alibaba.com&quot;,&quot;dyncParams&quot;:&quot;{&quot;a&quot;:&quot;hello&quot;,&quot;b&quot;:&quot;world&quot;}&quot;}]</a></p>
         */
        public Builder cardTemplateParamJson(String cardTemplateParamJson) {
            this.putQueryParameter("CardTemplateParamJson", cardTemplateParamJson);
            this.cardTemplateParamJson = cardTemplateParamJson;
            return this;
        }

        /**
         * <p>The code of the fallback digital message template. This parameter is required when <strong>FallbackType</strong> is set to <strong>DIGITALSMS</strong> for fallback to digital messages.</p>
         * <p>You can view the digital message template list on the <strong>Domestic Digital Message</strong> <a href="https://dysms.console.aliyun.com/domestic/digit">Template Management</a> page in the console.</p>
         * <blockquote>
         * <p>The template must be added and approved.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>DIGITAL_SMS_23408****</p>
         */
        public Builder digitalTemplateCode(String digitalTemplateCode) {
            this.putQueryParameter("DigitalTemplateCode", digitalTemplateCode);
            this.digitalTemplateCode = digitalTemplateCode;
            return this;
        }

        /**
         * <p>The actual values of the variables in the digital message template. This parameter is required when the <strong>DigitalTemplateCode</strong> fallback digital message template contains variables.</p>
         * <blockquote>
         * <p>If the JSON contains line breaks, process them according to the standard JSON protocol.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;a&quot;:1,&quot;b&quot;:2},{&quot;a&quot;:9,&quot;b&quot;:8}]</p>
         */
        public Builder digitalTemplateParamJson(String digitalTemplateParamJson) {
            this.putQueryParameter("DigitalTemplateParamJson", digitalTemplateParamJson);
            this.digitalTemplateParamJson = digitalTemplateParamJson;
            return this;
        }

        /**
         * <p>The fallback type. Valid values:</p>
         * <ul>
         * <li><strong>SMS</strong>: Falls back to text messages for phone numbers that do not support card messages.</li>
         * <li><strong>DIGITALSMS</strong>: Falls back to digital messages for phone numbers that do not support card messages.</li>
         * <li><strong>NONE</strong>: No fallback is required.</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>SMS</p>
         */
        public Builder fallbackType(String fallbackType) {
            this.putQueryParameter("FallbackType", fallbackType);
            this.fallbackType = fallbackType;
            return this;
        }

        /**
         * <p>The ID reserved for the caller.</p>
         * 
         * <strong>example:</strong>
         * <p>16545681783595370</p>
         */
        public Builder outId(String outId) {
            this.putQueryParameter("OutId", outId);
            this.outId = outId;
            return this;
        }

        /**
         * <p>The phone numbers to receive the messages.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;1390000****&quot;,&quot;1370000****&quot;]</p>
         */
        public Builder phoneNumberJson(String phoneNumberJson) {
            this.putQueryParameter("PhoneNumberJson", phoneNumberJson);
            this.phoneNumberJson = phoneNumberJson;
            return this;
        }

        /**
         * <p>The signature names for the messages.
         * You can call the <a href="https://help.aliyun.com/document_detail/419282.html">QuerySmsSignList</a> operation to query signatures applied for under the current account, or view the signature list in the <a href="https://dysms.console.aliyun.com/domestic/text/sign">SMS Service console</a>.</p>
         * <blockquote>
         * <p>The signatures must be added and approved. The number of signatures must be the same as the number of phone numbers, and they must correspond one-to-one.</p>
         * </blockquote>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;Alibaba Cloud&quot;,&quot;Alibaba&quot;]</p>
         */
        public Builder signNameJson(String signNameJson) {
            this.putQueryParameter("SignNameJson", signNameJson);
            this.signNameJson = signNameJson;
            return this;
        }

        /**
         * <p>The code of the fallback text message template. This parameter is required when <strong>FallbackType</strong> is set to <strong>SMS</strong> for fallback to text messages.</p>
         * <p>You can call the <a href="https://help.aliyun.com/document_detail/419288.html">QuerySmsTemplateList</a> operation to query templates applied for under the current account, or view the template list in the <a href="https://dysms.console.aliyun.com/domestic/text/template">SMS Service console</a>.</p>
         * <blockquote>
         * <p>The template must be added and approved.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>SMS_23425****</p>
         */
        public Builder smsTemplateCode(String smsTemplateCode) {
            this.putQueryParameter("SmsTemplateCode", smsTemplateCode);
            this.smsTemplateCode = smsTemplateCode;
            return this;
        }

        /**
         * <p>The actual values of the variables in the text message template. This parameter is required when the <strong>SmsTemplateCode</strong> fallback text message template contains variables.</p>
         * <blockquote>
         * <p>If the JSON contains line breaks, process them according to the standard JSON protocol.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;a&quot;:1,&quot;b&quot;:2},{&quot;a&quot;:9,&quot;b&quot;:8}]</p>
         */
        public Builder smsTemplateParamJson(String smsTemplateParamJson) {
            this.putQueryParameter("SmsTemplateParamJson", smsTemplateParamJson);
            this.smsTemplateParamJson = smsTemplateParamJson;
            return this;
        }

        /**
         * <p>The upstream message extension code.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;6&quot;,&quot;6&quot;]</p>
         */
        public Builder smsUpExtendCodeJson(String smsUpExtendCodeJson) {
            this.putQueryParameter("SmsUpExtendCodeJson", smsUpExtendCodeJson);
            this.smsUpExtendCodeJson = smsUpExtendCodeJson;
            return this;
        }

        /**
         * <p>The code of the custom content template.</p>
         * <p>The custom content is sent to the terminal in the format of the selected text message template plus the card parsing link. Log on to the <a href="https://dysms.console.aliyun.com/overview">SMS Service console</a>, select <strong>Domestic Messages</strong> or <strong>International/Hong Kong, Macao, and Taiwan Messages</strong>, and view the <strong>Template CODE</strong> on the <strong>Template Management</strong> page.</p>
         * <blockquote>
         * <ul>
         * <li>The template must be added and approved. When sending international/Hong Kong, Macao, and Taiwan messages, use the corresponding international message template.</li>
         * <li>For example, if the selected text message template content is: You have a message to view, and the card parsing link is: <code>1*.cn/2**d</code>, the final delivered content is: <code>You have a message to view 1*.cn/2**d</code>. Test and control the character count before sending.</li>
         * </ul>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>SMS_20375****</p>
         */
        public Builder templateCode(String templateCode) {
            this.putQueryParameter("TemplateCode", templateCode);
            this.templateCode = templateCode;
            return this;
        }

        /**
         * <p>The actual values of the variables in the custom content template. This parameter is required when the <strong>TemplateCode</strong> contains a message template with variables.</p>
         * <blockquote>
         * <ul>
         * <li>If the JSON contains line breaks, process them according to the standard JSON protocol.</li>
         * <li>The number of template variable values must be the same as the number of phone numbers and signatures, and they must correspond one-to-one. This indicates that the message with the corresponding signature is sent to the specified phone number, and the variables in the message template are replaced with the corresponding values.</li>
         * </ul>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;name&quot;:&quot;TemplateParamJson&quot;},{&quot;name&quot;:&quot;TemplateParamJson&quot;}]</p>
         */
        public Builder templateParamJson(String templateParamJson) {
            this.putQueryParameter("TemplateParamJson", templateParamJson);
            this.templateParamJson = templateParamJson;
            return this;
        }

        @Override
        public SendBatchCardSmsRequest build() {
            return new SendBatchCardSmsRequest(this);
        } 

    } 

}
