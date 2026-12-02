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
 * {@link GetCardSmsLinkRequest} extends {@link RequestModel}
 *
 * <p>GetCardSmsLinkRequest</p>
 */
public class GetCardSmsLinkRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CardCodeType")
    private Integer cardCodeType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CardLinkType")
    private Integer cardLinkType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CardTemplateCode")
    @com.aliyun.core.annotation.Validation(required = true)
    private String cardTemplateCode;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CardTemplateParamJson")
    private String cardTemplateParamJson;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CustomShortCodeJson")
    private String customShortCodeJson;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Domain")
    private String domain;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OutId")
    private String outId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PhoneNumberJson")
    private String phoneNumberJson;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SignNameJson")
    @com.aliyun.core.annotation.Validation(required = true)
    private String signNameJson;

    private GetCardSmsLinkRequest(Builder builder) {
        super(builder);
        this.cardCodeType = builder.cardCodeType;
        this.cardLinkType = builder.cardLinkType;
        this.cardTemplateCode = builder.cardTemplateCode;
        this.cardTemplateParamJson = builder.cardTemplateParamJson;
        this.customShortCodeJson = builder.customShortCodeJson;
        this.domain = builder.domain;
        this.outId = builder.outId;
        this.phoneNumberJson = builder.phoneNumberJson;
        this.signNameJson = builder.signNameJson;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetCardSmsLinkRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return cardCodeType
     */
    public Integer getCardCodeType() {
        return this.cardCodeType;
    }

    /**
     * @return cardLinkType
     */
    public Integer getCardLinkType() {
        return this.cardLinkType;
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
     * @return customShortCodeJson
     */
    public String getCustomShortCodeJson() {
        return this.customShortCodeJson;
    }

    /**
     * @return domain
     */
    public String getDomain() {
        return this.domain;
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

    public static final class Builder extends Request.Builder<GetCardSmsLinkRequest, Builder> {
        private Integer cardCodeType; 
        private Integer cardLinkType; 
        private String cardTemplateCode; 
        private String cardTemplateParamJson; 
        private String customShortCodeJson; 
        private String domain; 
        private String outId; 
        private String phoneNumberJson; 
        private String signNameJson; 

        private Builder() {
            super();
        } 

        private Builder(GetCardSmsLinkRequest request) {
            super(request);
            this.cardCodeType = request.cardCodeType;
            this.cardLinkType = request.cardLinkType;
            this.cardTemplateCode = request.cardTemplateCode;
            this.cardTemplateParamJson = request.cardTemplateParamJson;
            this.customShortCodeJson = request.customShortCodeJson;
            this.domain = request.domain;
            this.outId = request.outId;
            this.phoneNumberJson = request.phoneNumberJson;
            this.signNameJson = request.signNameJson;
        } 

        /**
         * <p>The encoding type of the short link for the card message. Valid values:</p>
         * <ul>
         * <li>1: mass messaging</li>
         * <li>2: personalized messaging</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        public Builder cardCodeType(Integer cardCodeType) {
            this.putQueryParameter("CardCodeType", cardCodeType);
            this.cardCodeType = cardCodeType;
            return this;
        }

        /**
         * <p>The type of the short link for the card message. Valid values:</p>
         * <ul>
         * <li>1: standard generated short code</li>
         * <li>2: custom generated short code</li>
         * </ul>
         * <blockquote>
         * <p>If <strong>CardLinkType</strong> is not specified, the default value is the standard generated short code. To generate a custom short code, contact Alibaba Cloud operations personnel for registration.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder cardLinkType(Integer cardLinkType) {
            this.putQueryParameter("CardLinkType", cardLinkType);
            this.cardLinkType = cardLinkType;
            return this;
        }

        /**
         * <p>The code of the card message template. Select an approved card message template code on the <a href="https://dysms.console.aliyun.com/domestic/card">Card Messages &gt; Template Management</a> page in the console.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>CARD_SMS_****</p>
         */
        public Builder cardTemplateCode(String cardTemplateCode) {
            this.putQueryParameter("CardTemplateCode", cardTemplateCode);
            this.cardTemplateCode = cardTemplateCode;
            return this;
        }

        /**
         * <p>The dynamic parameters of the card message.</p>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;customUrl&quot;:&quot;<a href="https://alibaba.com%22,%22dyncParams">https://alibaba.com&quot;,&quot;dyncParams</a>&quot;: &quot;{&quot;dynamicParamKey&quot;:&quot;dynamicParamValue&quot;}&quot;},{&quot;customUrl&quot;:&quot;<a href="https://alibaba.com%22,%22dyncParams">https://alibaba.com&quot;,&quot;dyncParams</a>&quot;: &quot;{&quot;dynamicParamKey&quot;:&quot;dynamicParamValue&quot;}&quot;}]</p>
         */
        public Builder cardTemplateParamJson(String cardTemplateParamJson) {
            this.putQueryParameter("CardTemplateParamJson", cardTemplateParamJson);
            this.cardTemplateParamJson = cardTemplateParamJson;
            return this;
        }

        /**
         * <p>The custom short code. The length must be 4 to 8 characters and can contain only digits and letters.</p>
         * <blockquote>
         * <p>This parameter is required when the generation type is custom generated short code.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>abCde</p>
         */
        public Builder customShortCodeJson(String customShortCodeJson) {
            this.putQueryParameter("CustomShortCodeJson", customShortCodeJson);
            this.customShortCodeJson = customShortCodeJson;
            return this;
        }

        /**
         * <p>The short link domain name assigned to the sending account, which must be registered in advance.</p>
         * <blockquote>
         * <ul>
         * <li>When <strong>CardLinkType</strong> is set to <strong>2</strong>, the <strong>Domain</strong> parameter is required.</li>
         * <li>If the <strong>Domain</strong> parameter is not specified, the system default domain name is used. The length cannot exceed 100 characters.</li>
         * </ul>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>xxx.com</p>
         */
        public Builder domain(String domain) {
            this.putQueryParameter("Domain", domain);
            this.domain = domain;
            return this;
        }

        /**
         * <p>The extended field for the external ID.</p>
         * 
         * <strong>example:</strong>
         * <p>BC20220608102511660860762****</p>
         */
        public Builder outId(String outId) {
            this.putQueryParameter("OutId", outId);
            this.outId = outId;
            return this;
        }

        /**
         * <p>The mobile phone number, user ID, or internal system identifier.</p>
         * <blockquote>
         * <ul>
         * <li>A maximum of 10,000 mobile phone numbers are supported.</li>
         * <li>You can also use a custom identifier, which cannot exceed 60 characters in length.</li>
         * <li>For OPPO templates, you can apply for a maximum of 10 at a time.</li>
         * </ul>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>[&quot;1390000****
         * &quot;,&quot;1370000****
         * &quot;]</p>
         */
        public Builder phoneNumberJson(String phoneNumberJson) {
            this.putQueryParameter("PhoneNumberJson", phoneNumberJson);
            this.phoneNumberJson = phoneNumberJson;
            return this;
        }

        /**
         * <p>The name of the text message signature.
         * You can view the signature name in the <strong>Signature Name</strong> column on the <a href="https://dysms.console.aliyun.com/domestic/text/sign">Domestic Messages &gt; Signature Management</a> tab in the console. You can also call the <a href="https://www.alibabacloud.com/help/en/sms/developer-reference/api-dysmsapi-2017-05-25-querysmssignlist">QuerySmsSignList</a> operation to query the text message signature name.</p>
         * <blockquote>
         * <p>The signature must be added and approved. The number of signatures must be the same as the number of mobile phone numbers, and the signatures must correspond to the mobile phone numbers one by one.</p>
         * </blockquote>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;Alibaba Cloud&quot;, &quot;Alibaba Cloud 2&quot;]</p>
         */
        public Builder signNameJson(String signNameJson) {
            this.putQueryParameter("SignNameJson", signNameJson);
            this.signNameJson = signNameJson;
            return this;
        }

        @Override
        public GetCardSmsLinkRequest build() {
            return new GetCardSmsLinkRequest(this);
        } 

    } 

}
