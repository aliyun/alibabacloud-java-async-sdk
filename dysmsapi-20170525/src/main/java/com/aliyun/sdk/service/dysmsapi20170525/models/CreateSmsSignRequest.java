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
 * {@link CreateSmsSignRequest} extends {@link RequestModel}
 *
 * <p>CreateSmsSignRequest</p>
 */
public class CreateSmsSignRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AppIcpRecordId")
    private Long appIcpRecordId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ApplySceneContent")
    private String applySceneContent;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AuthorizationLetterId")
    private Long authorizationLetterId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("MoreData")
    private java.util.List<String> moreData;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OwnerId")
    private Long ownerId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("QualificationId")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long qualificationId;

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
    @com.aliyun.core.annotation.NameInMap("SignName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String signName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SignSource")
    @com.aliyun.core.annotation.Validation(required = true)
    private Integer signSource;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SignType")
    private Integer signType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ThirdParty")
    private Boolean thirdParty;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TrademarkId")
    private Long trademarkId;

    private CreateSmsSignRequest(Builder builder) {
        super(builder);
        this.appIcpRecordId = builder.appIcpRecordId;
        this.applySceneContent = builder.applySceneContent;
        this.authorizationLetterId = builder.authorizationLetterId;
        this.moreData = builder.moreData;
        this.ownerId = builder.ownerId;
        this.qualificationId = builder.qualificationId;
        this.remark = builder.remark;
        this.resourceOwnerAccount = builder.resourceOwnerAccount;
        this.resourceOwnerId = builder.resourceOwnerId;
        this.signName = builder.signName;
        this.signSource = builder.signSource;
        this.signType = builder.signType;
        this.thirdParty = builder.thirdParty;
        this.trademarkId = builder.trademarkId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateSmsSignRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return appIcpRecordId
     */
    public Long getAppIcpRecordId() {
        return this.appIcpRecordId;
    }

    /**
     * @return applySceneContent
     */
    public String getApplySceneContent() {
        return this.applySceneContent;
    }

    /**
     * @return authorizationLetterId
     */
    public Long getAuthorizationLetterId() {
        return this.authorizationLetterId;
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
     * @return qualificationId
     */
    public Long getQualificationId() {
        return this.qualificationId;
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
     * @return signName
     */
    public String getSignName() {
        return this.signName;
    }

    /**
     * @return signSource
     */
    public Integer getSignSource() {
        return this.signSource;
    }

    /**
     * @return signType
     */
    public Integer getSignType() {
        return this.signType;
    }

    /**
     * @return thirdParty
     */
    public Boolean getThirdParty() {
        return this.thirdParty;
    }

    /**
     * @return trademarkId
     */
    public Long getTrademarkId() {
        return this.trademarkId;
    }

    public static final class Builder extends Request.Builder<CreateSmsSignRequest, Builder> {
        private Long appIcpRecordId; 
        private String applySceneContent; 
        private Long authorizationLetterId; 
        private java.util.List<String> moreData; 
        private Long ownerId; 
        private Long qualificationId; 
        private String remark; 
        private String resourceOwnerAccount; 
        private Long resourceOwnerId; 
        private String signName; 
        private Integer signSource; 
        private Integer signType; 
        private Boolean thirdParty; 
        private Long trademarkId; 

        private Builder() {
            super();
        } 

        private Builder(CreateSmsSignRequest request) {
            super(request);
            this.appIcpRecordId = request.appIcpRecordId;
            this.applySceneContent = request.applySceneContent;
            this.authorizationLetterId = request.authorizationLetterId;
            this.moreData = request.moreData;
            this.ownerId = request.ownerId;
            this.qualificationId = request.qualificationId;
            this.remark = request.remark;
            this.resourceOwnerAccount = request.resourceOwnerAccount;
            this.resourceOwnerId = request.resourceOwnerId;
            this.signName = request.signName;
            this.signSource = request.signSource;
            this.signType = request.signType;
            this.thirdParty = request.thirdParty;
            this.trademarkId = request.trademarkId;
        } 

        /**
         * <p>The ID of the app ICP filing entity.</p>
         * <blockquote>
         * <ul>
         * <li>When SignSource is 2, the ICP filing entity ID is required.</li>
         * <li>You can obtain the ICP filing entity ID by calling the <a href="~~CreateSmsAppIcpRecord~~">Create an ICP filing entity</a> API operation.</li>
         * </ul>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>10000****029</p>
         */
        public Builder appIcpRecordId(Long appIcpRecordId) {
            this.putQueryParameter("AppIcpRecordId", appIcpRecordId);
            this.appIcpRecordId = appIcpRecordId;
            return this;
        }

        /**
         * <blockquote>
         * <p>Notice: Signatures from launched apps are no longer supported.
         * The app store link. If the signature source is &quot;Launched App&quot;, which means the value of SignSource is 2, enter an app store link starting with http:// or https://, and ensure that the app is launched.</p>
         * </blockquote>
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
         * <p>The ID of the letter of authorization. When the signature is for third-party use, the letter of authorization ID cannot be empty, otherwise the signature review will fail. The unified social credit code in the letter of authorization must be consistent with the unified social credit code field in the qualification information bound to the signature, otherwise the signature creation fails.</p>
         * 
         * <strong>example:</strong>
         * <p>1000********1234</p>
         */
        public Builder authorizationLetterId(Long authorizationLetterId) {
            this.putQueryParameter("AuthorizationLetterId", authorizationLetterId);
            this.authorizationLetterId = authorizationLetterId;
            return this;
        }

        /**
         * <p>Additional materials. Upload supplementary business proof documents or business screenshots to help reviewers understand your business details. For more information, see <a href="~~108076#section-xup-k46-yi4~~">Signature application materials</a> to upload relevant materials.</p>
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
         * <p>The ID of the approved qualification.</p>
         * <blockquote>
         * <ul>
         * <li>Before applying for a text message signature, <a href="https://help.aliyun.com/document_detail/2539801.html">apply for a qualification</a> first.</li>
         * <li>You can view the qualification ID on the <a href="https://dysms.console.aliyun.com/domestic/text/qualification">Qualification Management</a> page.</li>
         * </ul>
         * </blockquote>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>8563**</p>
         */
        public Builder qualificationId(Long qualificationId) {
            this.putQueryParameter("QualificationId", qualificationId);
            this.qualificationId = qualificationId;
            return this;
        }

        /**
         * <p>The scenario description of the text message signature. This is one of the reference information for signature review. The length cannot exceed 200 characters.</p>
         * <blockquote>
         * <ul>
         * <li>You can provide the usage scenarios of launched services and provide website links or app store download links of the actual services.</li>
         * <li>You can provide a complete text message example to reflect your business scenario.</li>
         * <li>You can provide the parameter passing content of variables to describe the business usage scenarios and the reasons for choosing this variable attribute in detail.</li>
         * <li>If the signature involves government or enterprise institutions, note the fixed telephone number of the institution.</li>
         * </ul>
         * </blockquote>
         * <p>Complete application descriptions improve the review efficiency of signatures and templates. Failure to fill in or filling in incorrectly according to the specifications may affect the approval of your signature review.</p>
         * 
         * <strong>example:</strong>
         * <p>Use verification codes for logon scenarios</p>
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
         * <p>The name of the signature. The signature name must comply with the <a href="~~108076#section-0p8-qn8-mmy~~">Signature specifications</a>:</p>
         * <ul>
         * <li><p>The length is limited to 2 to 18 characters. Words such as &quot;test&quot; are not supported.</p>
         * </li>
         * <li><p>Symbols such as [], (), and [] are not supported. Special characters such as enumeration commas, commas, periods, and spaces are not supported.</p>
         * </li>
         * </ul>
         * <blockquote>
         * <ul>
         * <li>The signature name is case-sensitive. For example, [Aliyun Communication] and [aliyun Communication] are considered two different signatures.</li>
         * <li>If your verification code signature and general signature have the same name, the system uses the general signature to send text messages by default.</li>
         * </ul>
         * </blockquote>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>Alibaba Cloud Verification Code</p>
         */
        public Builder signName(String signName) {
            this.putQueryParameter("SignName", signName);
            this.signName = signName;
            return this;
        }

        /**
         * <p>The source of the signature. Valid values:</p>
         * <ul>
         * <li><strong>0</strong>: The full name or abbreviation of an enterprise or institution. <strong>(Recommended)</strong></li>
         * <li><strong>5</strong>: The full name or abbreviation of a trademark.</li>
         * <li><strong>2</strong>: The full name or abbreviation of an app. <strong>(Not recommended)</strong></li>
         * </ul>
         * <p>For detailed descriptions of signature sources, see <a href="~~108076#section-fow-bfu-wo9~~">Signature sources</a>.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        public Builder signSource(Integer signSource) {
            this.putQueryParameter("SignSource", signSource);
            this.signSource = signSource;
            return this;
        }

        /**
         * <p>The type of the signature. Valid values:</p>
         * <ul>
         * <li><p><strong>0</strong>: Verification code.</p>
         * </li>
         * <li><p><strong>1</strong>: General (default).</p>
         * </li>
         * </ul>
         * <p>Use the default value: <strong>General</strong>.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder signType(Integer signType) {
            this.putQueryParameter("SignType", signType);
            this.signType = signType;
            return this;
        }

        /**
         * <p>The purpose of the signature. Valid values:</p>
         * <ul>
         * <li><p>false: Self-use (default). The signature is the enterprise, website, or product name verified under the current account.</p>
         * </li>
         * <li><p>true: Third-party use. The signature is an enterprise, website, or product name not verified under the current account.</p>
         * <blockquote>
         * <p>Notice: When the signature is for self-use, select a self-use qualification ID. When the signature is for third-party use, select a third-party qualification ID.</p>
         * </blockquote>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder thirdParty(Boolean thirdParty) {
            this.putQueryParameter("ThirdParty", thirdParty);
            this.thirdParty = thirdParty;
            return this;
        }

        /**
         * <p>The ID of the trademark entity.</p>
         * <blockquote>
         * <ul>
         * <li><ol>
         * <li>When SignSource is 5, the trademark entity ID is required.</li>
         * </ol>
         * </li>
         * <li><ol start="2">
         * <li>You can obtain the trademark entity ID by calling the <a href="~~CreateSmsTrademark~~">Create a trademark entity</a> API operation.</li>
         * </ol>
         * </li>
         * <li><ol start="3">
         * <li>According to the real-name registration and reporting regulatory requirements of operators, you must transmit the relevant field information. Otherwise, the probability of review failure or operator reporting failure will significantly increase.</li>
         * </ol>
         * </li>
         * </ul>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>1000009081***</p>
         */
        public Builder trademarkId(Long trademarkId) {
            this.putQueryParameter("TrademarkId", trademarkId);
            this.trademarkId = trademarkId;
            return this;
        }

        @Override
        public CreateSmsSignRequest build() {
            return new CreateSmsSignRequest(this);
        } 

    } 

}
