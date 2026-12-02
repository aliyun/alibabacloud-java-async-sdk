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
 * {@link CreateSmsTemplateRequest} extends {@link RequestModel}
 *
 * <p>CreateSmsTemplateRequest</p>
 */
public class CreateSmsTemplateRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ApplySceneContent")
    private String applySceneContent;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("IntlType")
    private Integer intlType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("MoreData")
    private java.util.List<String> moreData;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OwnerId")
    private Long ownerId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RelatedSignName")
    private String relatedSignName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Remark")
    @com.aliyun.core.annotation.Validation(maxLength = 500)
    private String remark;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceOwnerAccount")
    private String resourceOwnerAccount;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceOwnerId")
    private Long resourceOwnerId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SaleSkuCode")
    private String saleSkuCode;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TemplateContent")
    @com.aliyun.core.annotation.Validation(required = true, maxLength = 500)
    private String templateContent;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TemplateName")
    @com.aliyun.core.annotation.Validation(required = true, maxLength = 30)
    private String templateName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TemplateRule")
    private String templateRule;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TemplateType")
    @com.aliyun.core.annotation.Validation(required = true)
    private Integer templateType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TrafficDriving")
    private String trafficDriving;

    private CreateSmsTemplateRequest(Builder builder) {
        super(builder);
        this.applySceneContent = builder.applySceneContent;
        this.intlType = builder.intlType;
        this.moreData = builder.moreData;
        this.ownerId = builder.ownerId;
        this.relatedSignName = builder.relatedSignName;
        this.remark = builder.remark;
        this.resourceOwnerAccount = builder.resourceOwnerAccount;
        this.resourceOwnerId = builder.resourceOwnerId;
        this.saleSkuCode = builder.saleSkuCode;
        this.templateContent = builder.templateContent;
        this.templateName = builder.templateName;
        this.templateRule = builder.templateRule;
        this.templateType = builder.templateType;
        this.trafficDriving = builder.trafficDriving;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateSmsTemplateRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return applySceneContent
     */
    public String getApplySceneContent() {
        return this.applySceneContent;
    }

    /**
     * @return intlType
     */
    public Integer getIntlType() {
        return this.intlType;
    }

    /**
     * @return moreData
     */
    public java.util.List<String> getMoreData() {
        return this.moreData;
    }

    /**
     * @return ownerId
     */
    public Long getOwnerId() {
        return this.ownerId;
    }

    /**
     * @return relatedSignName
     */
    public String getRelatedSignName() {
        return this.relatedSignName;
    }

    /**
     * @return remark
     */
    public String getRemark() {
        return this.remark;
    }

    /**
     * @return resourceOwnerAccount
     */
    public String getResourceOwnerAccount() {
        return this.resourceOwnerAccount;
    }

    /**
     * @return resourceOwnerId
     */
    public Long getResourceOwnerId() {
        return this.resourceOwnerId;
    }

    /**
     * @return saleSkuCode
     */
    public String getSaleSkuCode() {
        return this.saleSkuCode;
    }

    /**
     * @return templateContent
     */
    public String getTemplateContent() {
        return this.templateContent;
    }

    /**
     * @return templateName
     */
    public String getTemplateName() {
        return this.templateName;
    }

    /**
     * @return templateRule
     */
    public String getTemplateRule() {
        return this.templateRule;
    }

    /**
     * @return templateType
     */
    public Integer getTemplateType() {
        return this.templateType;
    }

    /**
     * @return trafficDriving
     */
    public String getTrafficDriving() {
        return this.trafficDriving;
    }

    public static final class Builder extends Request.Builder<CreateSmsTemplateRequest, Builder> {
        private String applySceneContent; 
        private Integer intlType; 
        private java.util.List<String> moreData; 
        private Long ownerId; 
        private String relatedSignName; 
        private String remark; 
        private String resourceOwnerAccount; 
        private Long resourceOwnerId; 
        private String saleSkuCode; 
        private String templateContent; 
        private String templateName; 
        private String templateRule; 
        private Integer templateType; 
        private String trafficDriving; 

        private Builder() {
            super();
        } 

        private Builder(CreateSmsTemplateRequest request) {
            super(request);
            this.applySceneContent = request.applySceneContent;
            this.intlType = request.intlType;
            this.moreData = request.moreData;
            this.ownerId = request.ownerId;
            this.relatedSignName = request.relatedSignName;
            this.remark = request.remark;
            this.resourceOwnerAccount = request.resourceOwnerAccount;
            this.resourceOwnerId = request.resourceOwnerId;
            this.saleSkuCode = request.saleSkuCode;
            this.templateContent = request.templateContent;
            this.templateName = request.templateName;
            this.templateRule = request.templateRule;
            this.templateType = request.templateType;
            this.trafficDriving = request.trafficDriving;
        } 

        /**
         * <p>The business scenario.</p>
         * <ul>
         * <li>If the scenarios of the SMS signature associated with the template is &quot;Online app&quot;, <code>ApplySceneContent</code> must be an app link starting with <code>http://</code> or <code>https://</code>.</li>
         * <li>If the scenarios of the SMS signature associated with the template is &quot;Registered trademark name&quot; or &quot;Enterprise or public institution name&quot;, <code>ApplySceneContent</code> is required.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p><a href="http://www.aliyun.com/">http://www.aliyun.com/</a></p>
         */
        public Builder applySceneContent(String applySceneContent) {
            this.putQueryParameter("ApplySceneContent", applySceneContent);
            this.applySceneContent = applySceneContent;
            return this;
        }

        /**
         * <p>The international/Hong Kong (China), Macao (China), and Taiwan (China) template type. This parameter is required when the <strong>TemplateType</strong> parameter is set to <strong>3</strong>. Valid values:</p>
         * <ul>
         * <li><strong>0</strong>: SMS notification.</li>
         * <li><strong>1</strong>: Promotional SMS.</li>
         * <li><strong>2</strong>: Verification code.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        public Builder intlType(Integer intlType) {
            this.putQueryParameter("IntlType", intlType);
            this.intlType = intlType;
            return this;
        }

        /**
         * <p>Additional materials. You can upload business proof files or business screenshots to help reviewers understand your business details. If you are applying for a promotional SMS template (TemplateType is 2), upload user authorization proof materials. For specifications, see <a href="https://help.aliyun.com/document_detail/312341.html">User authorization proof material upload specifications</a>.</p>
         */
        public Builder moreData(java.util.List<String> moreData) {
            String moreDataShrink = shrink(moreData, "MoreData", "json");
            this.putQueryParameter("MoreData", moreDataShrink);
            this.moreData = moreData;
            return this;
        }

        /**
         * OwnerId.
         */
        public Builder ownerId(Long ownerId) {
            this.putQueryParameter("OwnerId", ownerId);
            this.ownerId = ownerId;
            return this;
        }

        /**
         * <p>The signature name to associate with the template. The associated SMS signature must be an approved signature.</p>
         * <notice>
         * 
         * <ul>
         * <li><p>This parameter is required when the TemplateType parameter is set to <strong>0</strong>, <strong>1</strong>, or <strong>2</strong>.</p>
         * </li>
         * <li><p>Associating a signature can improve the review efficiency. The signature associated here is not related to the signature selected when sending SMS messages.</notice></p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Verification code signature</p>
         */
        public Builder relatedSignName(String relatedSignName) {
            this.putQueryParameter("RelatedSignName", relatedSignName);
            this.relatedSignName = relatedSignName;
            return this;
        }

        /**
         * <p>Describe your SMS business scenario or provide an online link to the business scenario, and provide a complete SMS example with variable values filled in. Complete information helps improve the template approval rate. Failure to follow the specifications or leaving this field empty may affect the template review result.</p>
         * 
         * <strong>example:</strong>
         * <p>Apply for verification code SMS</p>
         */
        public Builder remark(String remark) {
            this.putQueryParameter("Remark", remark);
            this.remark = remark;
            return this;
        }

        /**
         * ResourceOwnerAccount.
         */
        public Builder resourceOwnerAccount(String resourceOwnerAccount) {
            this.putQueryParameter("ResourceOwnerAccount", resourceOwnerAccount);
            this.resourceOwnerAccount = resourceOwnerAccount;
            return this;
        }

        /**
         * ResourceOwnerId.
         */
        public Builder resourceOwnerId(Long resourceOwnerId) {
            this.putQueryParameter("ResourceOwnerId", resourceOwnerId);
            this.resourceOwnerId = resourceOwnerId;
            return this;
        }

        /**
         * <p>The Short Message Service specification code. Only verification code type templates support selecting an SMS service specification.</p>
         */
        public Builder saleSkuCode(String saleSkuCode) {
            this.putQueryParameter("SaleSkuCode", saleSkuCode);
            this.saleSkuCode = saleSkuCode;
            return this;
        }

        /**
         * <p>The template content. The content can be up to 500 characters in length.</p>
         * <p>The template content and variable content must comply with the <a href="https://help.aliyun.com/document_detail/463161.html">SMS template specifications</a>. Otherwise, the template will fail the review. You can also view common template examples on the <a href="https://dysms.console.aliyun.com/domestic/text/template/add">Apply for template</a> page. Using example templates can improve the review efficiency and approval rate. For variable specifications, see <a href="https://help.aliyun.com/document_detail/2806243.html">TemplateContent parameter variable specifications</a>.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>You are registering a mobile phone number. The verification code is ${code}, valid for 5 minutes</p>
         */
        public Builder templateContent(String templateContent) {
            this.putQueryParameter("TemplateContent", templateContent);
            this.templateContent = templateContent;
            return this;
        }

        /**
         * <p>The template name. The name can be up to 30 characters in length.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>Verification code</p>
         */
        public Builder templateName(String templateName) {
            this.putQueryParameter("TemplateName", templateName);
            this.templateName = templateName;
            return this;
        }

        /**
         * <p>The template variable rules. For how to fill in variable rules, see the <a href="https://help.aliyun.com/document_detail/2806243.html">example documentation</a>.</p>
         * <blockquote>
         * <ul>
         * <li>This field is required if the SMS template contains variables.</li>
         * </ul>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>{&quot;code&quot;:&quot;characterWithNumber2&quot;}</p>
         */
        public Builder templateRule(String templateRule) {
            this.putQueryParameter("TemplateRule", templateRule);
            this.templateRule = templateRule;
            return this;
        }

        /**
         * <p>The SMS type. Valid values:</p>
         * <ul>
         * <li><strong>0</strong>: Verification code.</li>
         * <li><strong>1</strong>: SMS notification.</li>
         * <li><strong>2</strong>: Promotional SMS.</li>
         * <li><strong>3</strong>: International/Hong Kong (China), Macao (China), and Taiwan (China) message.</li>
         * </ul>
         * <blockquote>
         * <p>Only users that have completed enterprise identity authentication can apply for promotional SMS and international/Hong Kong (China), Macao (China), and Taiwan (China) messages. For details about the differences between individual and enterprise user privileges, see <a href="https://www.alibabacloud.com/help/en/sms/user-guide/usage-notes">Usage notes</a>.</p>
         * </blockquote>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        public Builder templateType(Integer templateType) {
            this.putQueryParameter("TemplateType", templateType);
            this.templateType = templateType;
            return this;
        }

        /**
         * <blockquote>
         * <p>Warning: 
         * To manage SMS content security, SMS content that contains traffic-driving information such as phone numbers and links may be blocked by carriers, resulting in delivery failures. Avoid including such information in SMS templates to reduce the risk of delivery failures.</p>
         * </blockquote>
         * <p>The JSON string of the traffic-driving information list.</p>
         * <blockquote>
         * <p>Notice: Pass the value as a JSON string.</p>
         * </blockquote>
         * <h3>1. Field description:</h3>
         * <p>{
         *     &quot;trafficDrivingType&quot;:&quot;Traffic-driving type&quot;,
         *     &quot;trafficDrivingContent&quot;:&quot;Traffic-driving content&quot;,
         *     &quot;variableName&quot;:&quot;Variable name&quot;,
         *     &quot;companyName&quot;:&quot;Enterprise or public institution name&quot;,
         *     &quot;organizationCode&quot;:&quot;Unified social credit code&quot;,
         *     &quot;icpNo&quot;:&quot;ICP filing/license number&quot;,
         *     &quot;icpPicOssKey&quot;:&quot;ICP filing screenshot OssKey&quot;,
         *     &quot;companyDifferentFromSignQuaReason&quot;:&quot;Reason why the enterprise name differs from the signature qualification&quot;
         * }</p>
         * <h3>2. Precautions:</h3>
         * <ul>
         * <li><p>If the content is not a variable, do not pass variableName.</p>
         * </li>
         * <li><p>If the enterprise or public institution name differs from the enterprise name in the signature qualification, pass companyDifferentFromSignQuaReason.</p>
         * </li>
         * <li><p>If trafficDrivingType=DOMAIN, pass all parameters.</p>
         * </li>
         * <li><p>If trafficDrivingType is set to other values, pass trafficDrivingType, trafficDrivingContent, variableName (as needed), companyName, organizationCode, and companyDifferentFromSignQuaReason (as needed).</p>
         * </li>
         * </ul>
         * <h3>3. Enumerated values for trafficDrivingType:</h3>
         * <blockquote>
         * <p>Warning: Due to regulatory requirements, mobile phone numbers are not supported.</p>
         * </blockquote>
         * <ul>
         * <li>DOMAIN: domain name link.</li>
         * <li>FIXED_PHONE: landline phone number.</li>
         * <li>400_PHONE: phone number starting with 400.</li>
         * <li>800_PHONE: phone number starting with 800.</li>
         * <li>95_PHONE: phone number starting with 95.</li>
         * <li>96_PHONE: phone number starting with 96.</li>
         * <li>1_PHONE: phone number starting with 1, 3 to 8 digits.</li>
         * <li>OTHER_PHONE: other phone number.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;trafficDrivingType&quot;:&quot;DOMAIN&quot;,&quot;trafficDrivingContent&quot;:&quot;aliyun.com&quot;,&quot;companyName&quot;:&quot;Alibaba Cloud Computing Co., Ltd.&quot;,&quot;organizationCode&quot;:&quot;91330<strong><strong>73959654P&quot;,&quot;icpNo&quot;:&quot;ZheB2-20</strong></strong>01-4&quot;,&quot;icpPicOssKey&quot;:&quot;db7784d8-cb0c-498f-<strong><strong>-295f1ad6d665_mf29l7nf.png&quot;, &quot;companyDifferentFromSignQuaReason&quot;:&quot;This is an explanation&quot;},{&quot;trafficDrivingType&quot;:&quot;1_PHONE&quot;,&quot;trafficDrivingContent&quot;:&quot;1</strong>86&quot;,&quot;variableName&quot;:&quot;my1Phone&quot;,&quot;companyName&quot;:&quot;Alibaba Cloud Computing Co., Ltd.&quot;,&quot;organizationCode&quot;:&quot;91330**</strong>73959654P&quot;,&quot;companyDifferentFromSignQuaReason&quot;:&quot;This is an explanation&quot;}]</p>
         */
        public Builder trafficDriving(String trafficDriving) {
            this.putQueryParameter("TrafficDriving", trafficDriving);
            this.trafficDriving = trafficDriving;
            return this;
        }

        @Override
        public CreateSmsTemplateRequest build() {
            return new CreateSmsTemplateRequest(this);
        } 

    } 

}
