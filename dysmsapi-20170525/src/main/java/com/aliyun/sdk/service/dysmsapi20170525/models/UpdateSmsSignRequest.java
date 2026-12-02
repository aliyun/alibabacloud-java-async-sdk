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
 * {@link UpdateSmsSignRequest} extends {@link RequestModel}
 *
 * <p>UpdateSmsSignRequest</p>
 */
public class UpdateSmsSignRequest extends Request {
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

    private UpdateSmsSignRequest(Builder builder) {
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

    public static UpdateSmsSignRequest create() {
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

    public static final class Builder extends Request.Builder<UpdateSmsSignRequest, Builder> {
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

        private Builder(UpdateSmsSignRequest request) {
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
         * <li>If SignSource is set to 2, you must pass the ICP filing entity ID.</li>
         * <li>You can obtain the ICP filing entity ID by calling the <a href="~~CreateSmsAppIcpRecord~~">CreateSmsAppIcpRecord</a> API operation.</li>
         * </ul>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>100001***1234</p>
         */
        public Builder appIcpRecordId(Long appIcpRecordId) {
            this.putQueryParameter("AppIcpRecordId", appIcpRecordId);
            this.appIcpRecordId = appIcpRecordId;
            return this;
        }

        /**
         * <p>The app store link. If the signature source is &quot;Launched App&quot;, which means the SignSource parameter is set to 2, enter an app store link that starts with http:// or https:// and make sure that the app is launched.</p>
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
         * <p>The ID of the letter of authorization. If the signature is for third-party use, the ID of the letter of authorization cannot be empty. Otherwise, the signature review fails. The unified social credit code in the letter of authorization must be consistent with the unified social credit code field in the qualification information bound to the signature. Otherwise, the signature creation fails.</p>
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
         * <p>The additional materials. Upload supplementary business proof documents or business screenshots to help reviewers understand your business details. For more information, see <a href="~~108076#section-xup-k46-yi4~~">Signature application materials</a> and upload the relevant materials.</p>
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
         * <li>Before applying for an SMS signature, <a href="https://www.alibabacloud.com/help/en/sms/user-guide/new-qualification">apply for a qualification</a>.</li>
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
         * <p>The scenario description of the SMS signature. This is one of the reference information for signature review. The length cannot exceed 200 characters.</p>
         * <blockquote>
         * <ul>
         * <li>You can provide the usage scenarios of launched services and provide website links or app store download links for the actual services.</li>
         * <li>You can provide a complete SMS example to reflect your business scenarios.</li>
         * <li>You can provide the parameter passing content of variables to describe the business usage scenarios and the reasons for selecting the variable attributes in detail.</li>
         * <li>If the signature involves government or enterprise institutions, add a remark with the landline phone number of the institution.</li>
         * </ul>
         * </blockquote>
         * <p>A complete application description improves the review efficiency of signatures and templates. If the description is not filled out according to the specifications or is left blank, the signature review may be affected.</p>
         * 
         * <strong>example:</strong>
         * <p>Apply for a verification code for the logon scenario</p>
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
         * <p>The SMS signature that has not passed the review. You can view the SMS signatures that failed the review on the <a href="https://dysms.console.aliyun.com/domestic/text/sign">Domestic Message &gt; Signature Management</a> tab in the console. You can also call the <a href="~~QuerySmsSignList~~">QuerySmsSignList</a> API operation to view the SMS signatures that failed the review.</p>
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
         * <p>The signature source. Valid values:</p>
         * <ul>
         * <li><strong>0</strong>: The full name or abbreviation of an enterprise or institution. <strong>(Recommended)</strong></li>
         * <li><strong>5</strong>: The full name or abbreviation of a trademark.</li>
         * <li><strong>2</strong>: The full name or abbreviation of an app. <strong>(Not recommended)</strong></li>
         * </ul>
         * <p>For detailed descriptions of signature sources, see <a href="~~108076#section-fow-bfu-wo9~~">Signature sources</a>.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        public Builder signSource(Integer signSource) {
            this.putQueryParameter("SignSource", signSource);
            this.signSource = signSource;
            return this;
        }

        /**
         * <p>The signature type. Valid values:</p>
         * <ul>
         * <li><strong>0</strong>: Verification code.</li>
         * <li><strong>1</strong>: General (default).</li>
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
         * <p>The signature usage. Valid values:</p>
         * <ul>
         * <li><p>false: Self-use (default). The signature is the enterprise, website, or product name that has passed the real-name verification of the current account.</p>
         * </li>
         * <li><p>true: Third-party use. The signature is an enterprise, website, or product name that has not passed the real-name verification of the current account.</p>
         * <blockquote>
         * <p>Notice: If the signature is for self-use, select a self-use qualification ID. If the signature is for third-party use, select a third-party use qualification ID.</notice></p>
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
         * <li>If SignSource is set to 5, you must pass the trademark entity ID.</li>
         * <li>You can obtain the trademark entity ID by calling the <a href="~~CreateSmsTrademark~~">CreateSmsTrademark</a> API operation.</li>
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
        public UpdateSmsSignRequest build() {
            return new UpdateSmsSignRequest(this);
        } 

    } 

}
