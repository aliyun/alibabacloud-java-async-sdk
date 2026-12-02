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
 * {@link SendCardSmsRequest} extends {@link RequestModel}
 *
 * <p>SendCardSmsRequest</p>
 */
public class SendCardSmsRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CardObjects")
    @com.aliyun.core.annotation.Validation(required = true)
    private java.util.List<CardObjects> cardObjects;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CardTemplateCode")
    @com.aliyun.core.annotation.Validation(required = true)
    private String cardTemplateCode;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DigitalTemplateCode")
    private String digitalTemplateCode;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DigitalTemplateParam")
    private String digitalTemplateParam;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("FallbackType")
    @com.aliyun.core.annotation.Validation(required = true)
    private String fallbackType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OutId")
    private String outId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SignName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String signName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SmsTemplateCode")
    private String smsTemplateCode;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SmsTemplateParam")
    private String smsTemplateParam;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SmsUpExtendCode")
    private String smsUpExtendCode;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TemplateCode")
    private String templateCode;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TemplateParam")
    private String templateParam;

    private SendCardSmsRequest(Builder builder) {
        super(builder);
        this.cardObjects = builder.cardObjects;
        this.cardTemplateCode = builder.cardTemplateCode;
        this.digitalTemplateCode = builder.digitalTemplateCode;
        this.digitalTemplateParam = builder.digitalTemplateParam;
        this.fallbackType = builder.fallbackType;
        this.outId = builder.outId;
        this.signName = builder.signName;
        this.smsTemplateCode = builder.smsTemplateCode;
        this.smsTemplateParam = builder.smsTemplateParam;
        this.smsUpExtendCode = builder.smsUpExtendCode;
        this.templateCode = builder.templateCode;
        this.templateParam = builder.templateParam;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SendCardSmsRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return cardObjects
     */
    public java.util.List<CardObjects> getCardObjects() {
        return this.cardObjects;
    }

    /**
     * @return cardTemplateCode
     */
    public String getCardTemplateCode() {
        return this.cardTemplateCode;
    }

    /**
     * @return digitalTemplateCode
     */
    public String getDigitalTemplateCode() {
        return this.digitalTemplateCode;
    }

    /**
     * @return digitalTemplateParam
     */
    public String getDigitalTemplateParam() {
        return this.digitalTemplateParam;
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
     * @return signName
     */
    public String getSignName() {
        return this.signName;
    }

    /**
     * @return smsTemplateCode
     */
    public String getSmsTemplateCode() {
        return this.smsTemplateCode;
    }

    /**
     * @return smsTemplateParam
     */
    public String getSmsTemplateParam() {
        return this.smsTemplateParam;
    }

    /**
     * @return smsUpExtendCode
     */
    public String getSmsUpExtendCode() {
        return this.smsUpExtendCode;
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

    public static final class Builder extends Request.Builder<SendCardSmsRequest, Builder> {
        private java.util.List<CardObjects> cardObjects; 
        private String cardTemplateCode; 
        private String digitalTemplateCode; 
        private String digitalTemplateParam; 
        private String fallbackType; 
        private String outId; 
        private String signName; 
        private String smsTemplateCode; 
        private String smsTemplateParam; 
        private String smsUpExtendCode; 
        private String templateCode; 
        private String templateParam; 

        private Builder() {
            super();
        } 

        private Builder(SendCardSmsRequest request) {
            super(request);
            this.cardObjects = request.cardObjects;
            this.cardTemplateCode = request.cardTemplateCode;
            this.digitalTemplateCode = request.digitalTemplateCode;
            this.digitalTemplateParam = request.digitalTemplateParam;
            this.fallbackType = request.fallbackType;
            this.outId = request.outId;
            this.signName = request.signName;
            this.smsTemplateCode = request.smsTemplateCode;
            this.smsTemplateParam = request.smsTemplateParam;
            this.smsUpExtendCode = request.smsUpExtendCode;
            this.templateCode = request.templateCode;
            this.templateParam = request.templateParam;
        } 

        /**
         * <p>The card short message objects.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>SendCardSms</p>
         */
        public Builder cardObjects(java.util.List<CardObjects> cardObjects) {
            this.putQueryParameter("CardObjects", cardObjects);
            this.cardObjects = cardObjects;
            return this;
        }

        /**
         * <p>The card short message template code. Select an approved card short message template code on the <a href="https://dysms.console.aliyun.com/domestic/card">Template management</a> page under <strong>Card SMS</strong> in the console.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>CARD_SMS_70</p>
         */
        public Builder cardTemplateCode(String cardTemplateCode) {
            this.putQueryParameter("CardTemplateCode", cardTemplateCode);
            this.cardTemplateCode = cardTemplateCode;
            return this;
        }

        /**
         * <p>The template code for the fallback digital short message. This parameter is required when <strong>FallbackType</strong> is set to <strong>DIGITALSMS</strong> for falling back to a digital short message.</p>
         * <p>You can view the digital short message template list on the <a href="https://dysms.console.aliyun.com/domestic/digit">Template management</a> page under <strong>Digital SMS</strong> in the console.</p>
         * <blockquote>
         * <p>The template must have been added and passed the review.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>DIGITAL_SMS_31359****</p>
         */
        public Builder digitalTemplateCode(String digitalTemplateCode) {
            this.putQueryParameter("DigitalTemplateCode", digitalTemplateCode);
            this.digitalTemplateCode = digitalTemplateCode;
            return this;
        }

        /**
         * <p>The actual values of the template variables in the fallback digital short message template. This parameter is required when the digital short message template specified by <strong>DigitalTemplateCode</strong> contains variables.</p>
         * <blockquote>
         * <p>If the JSON string needs to contain line breaks, follow the standard JSON protocol.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>{&quot;msg&quot;,&quot;xxxd&quot;}</p>
         */
        public Builder digitalTemplateParam(String digitalTemplateParam) {
            this.putQueryParameter("DigitalTemplateParam", digitalTemplateParam);
            this.digitalTemplateParam = digitalTemplateParam;
            return this;
        }

        /**
         * <p>The fallback type. Valid values:</p>
         * <ul>
         * <li><strong>SMS</strong>: falls back to a text short message for phone numbers that do not support card short messages.</li>
         * <li><strong>DIGITALSMS</strong>: falls back to a digital short message for phone numbers that do not support card short messages.</li>
         * <li><strong>NONE</strong>: no fallback.</li>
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
         * <p>38d76c9b-4a9a-4c89-afae-61fd8e0e****</p>
         */
        public Builder outId(String outId) {
            this.putQueryParameter("OutId", outId);
            this.outId = outId;
            return this;
        }

        /**
         * <p>The SMS signature name. You can call the <a href="https://help.aliyun.com/document_detail/419282.html">QuerySmsSignList</a> operation to query the signatures that are created for the current account or view the signature list in the <a href="https://dysms.console.aliyun.com/domestic/text/sign">SMS console</a>.</p>
         * <blockquote>
         * <p>The signature must have passed the review.</p>
         * </blockquote>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>China Telecom.</p>
         */
        public Builder signName(String signName) {
            this.putQueryParameter("SignName", signName);
            this.signName = signName;
            return this;
        }

        /**
         * <p>The template code for the fallback text short message. This parameter is required when <strong>FallbackType</strong> is set to <strong>SMS</strong> for falling back to a text short message.</p>
         * <p>You can call the <a href="https://help.aliyun.com/document_detail/419288.html">QuerySmsTemplateList</a> operation to query the templates that are created for the current account or view the template list in the <a href="https://dysms.console.aliyun.com/domestic/text/template">SMS console</a>.</p>
         * <blockquote>
         * <p>The template must have been added and passed the review.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>SMS_48068****</p>
         */
        public Builder smsTemplateCode(String smsTemplateCode) {
            this.putQueryParameter("SmsTemplateCode", smsTemplateCode);
            this.smsTemplateCode = smsTemplateCode;
            return this;
        }

        /**
         * <p>The actual values of the template variables in the fallback text short message template. This parameter is required when the text short message template specified by <strong>SmsTemplateCode</strong> contains variables.</p>
         * <blockquote>
         * <p>If the JSON string needs to contain line breaks, follow the standard JSON protocol.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>{&quot;jifen&quot;:&quot;points&quot;}</p>
         */
        public Builder smsTemplateParam(String smsTemplateParam) {
            this.putQueryParameter("SmsTemplateParam", smsTemplateParam);
            this.smsTemplateParam = smsTemplateParam;
            return this;
        }

        /**
         * <p>The uplink short message extension code. Uplink short messages are messages sent to a telecommunications service provider to subscribe to a service, complete a query, or handle a business. Uplink short messages are charged based on the standard SMS rates of the carrier.</p>
         * <blockquote>
         * <p>Ignore this field if you do not have the preceding requirements.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder smsUpExtendCode(String smsUpExtendCode) {
            this.putQueryParameter("SmsUpExtendCode", smsUpExtendCode);
            this.smsUpExtendCode = smsUpExtendCode;
            return this;
        }

        /**
         * <p>The template code for custom message content.</p>
         * <p>Custom content is delivered to the terminal in the format of the selected text short message template plus the card parsing link. Log on to the <a href="https://dysms.console.aliyun.com/overview">SMS console</a>, select <strong>Domestic Messages</strong> or <strong>International/Hong Kong, Macao, and Taiwan Messages</strong>, and view the <strong>Template CODE</strong> on the <strong>Template Management</strong> tab.</p>
         * <blockquote>
         * <ul>
         * <li>The template code must have been added and passed the review. When sending international/Hong Kong, Macao, and Taiwan messages, use the corresponding international/Hong Kong, Macao, and Taiwan SMS template.</li>
         * <li>Example: If the selected text short message template content is &quot;You have a message to check&quot; and the card parsing link is <code>1*.cn/2**d</code>, the final delivered content is <code>You have a message to check 1*.cn/2**d</code>. Test and control the character count before sending.</li>
         * </ul>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>SMS_2322****</p>
         */
        public Builder templateCode(String templateCode) {
            this.putQueryParameter("TemplateCode", templateCode);
            this.templateCode = templateCode;
            return this;
        }

        /**
         * <p>The actual values of the template variables in the custom message content template. This parameter is required when the SMS template specified by <strong>TemplateCode</strong> contains variables.</p>
         * <blockquote>
         * <p>If the JSON string needs to contain line breaks, follow the standard JSON protocol.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>{
         *       &quot;code&quot;: &quot;1111&quot;
         * }</p>
         */
        public Builder templateParam(String templateParam) {
            this.putQueryParameter("TemplateParam", templateParam);
            this.templateParam = templateParam;
            return this;
        }

        @Override
        public SendCardSmsRequest build() {
            return new SendCardSmsRequest(this);
        } 

    } 

    /**
     * 
     * {@link SendCardSmsRequest} extends {@link TeaModel}
     *
     * <p>SendCardSmsRequest</p>
     */
    public static class CardObjects extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("customUrl")
        private String customUrl;

        @com.aliyun.core.annotation.NameInMap("dyncParams")
        private String dyncParams;

        @com.aliyun.core.annotation.NameInMap("mobile")
        private String mobile;

        private CardObjects(Builder builder) {
            this.customUrl = builder.customUrl;
            this.dyncParams = builder.dyncParams;
            this.mobile = builder.mobile;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static CardObjects create() {
            return builder().build();
        }

        /**
         * @return customUrl
         */
        public String getCustomUrl() {
            return this.customUrl;
        }

        /**
         * @return dyncParams
         */
        public String getDyncParams() {
            return this.dyncParams;
        }

        /**
         * @return mobile
         */
        public String getMobile() {
            return this.mobile;
        }

        public static final class Builder {
            private String customUrl; 
            private String dyncParams; 
            private String mobile; 

            private Builder() {
            } 

            private Builder(CardObjects model) {
                this.customUrl = model.customUrl;
                this.dyncParams = model.dyncParams;
                this.mobile = model.mobile;
            } 

            /**
             * <p>The redirect URL when rendering fails.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="https://alibaba.com">https://alibaba.com</a></p>
             */
            public Builder customUrl(String customUrl) {
                this.customUrl = customUrl;
                return this;
            }

            /**
             * <p>The dynamic parameters. Dynamic parameter variables do not require ${}.</p>
             * 
             * <strong>example:</strong>
             * <p>{&quot;param3&quot;:&quot;John3&quot;,&quot;param1&quot;:&quot;John&quot;,&quot;param2&quot;:&quot;John2&quot;}</p>
             */
            public Builder dyncParams(String dyncParams) {
                this.dyncParams = dyncParams;
                return this;
            }

            /**
             * <p>The phone number that receives the card short message.</p>
             * 
             * <strong>example:</strong>
             * <p>1390000****</p>
             */
            public Builder mobile(String mobile) {
                this.mobile = mobile;
                return this;
            }

            public CardObjects build() {
                return new CardObjects(this);
            } 

        } 

    }
}
