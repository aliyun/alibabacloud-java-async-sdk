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
 * {@link UpdateSmsQualificationRequest} extends {@link RequestModel}
 *
 * <p>UpdateSmsQualificationRequest</p>
 */
public class UpdateSmsQualificationRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AdminIDCardExpDate")
    private String adminIDCardExpDate;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AdminIDCardFrontFace")
    private String adminIDCardFrontFace;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AdminIDCardNo")
    private String adminIDCardNo;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AdminIDCardPic")
    private String adminIDCardPic;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AdminIDCardType")
    private String adminIDCardType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AdminName")
    private String adminName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AdminPhoneNo")
    @com.aliyun.core.annotation.Validation(required = true)
    private String adminPhoneNo;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("BusinessLicensePics")
    private java.util.List<BusinessLicensePics> businessLicensePics;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("BussinessLicenseExpDate")
    private String bussinessLicenseExpDate;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CertifyCode")
    @com.aliyun.core.annotation.Validation(required = true)
    private String certifyCode;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CompanyName")
    private String companyName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("LegalPersonIDCardNo")
    private String legalPersonIDCardNo;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("LegalPersonIDCardType")
    private String legalPersonIDCardType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("LegalPersonIdCardBackSide")
    private String legalPersonIdCardBackSide;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("LegalPersonIdCardEffTime")
    private String legalPersonIdCardEffTime;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("LegalPersonIdCardFrontSide")
    private String legalPersonIdCardFrontSide;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("LegalPersonName")
    private String legalPersonName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OrderId")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long orderId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OtherFiles")
    private java.util.List<OtherFiles> otherFiles;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OwnerId")
    private Long ownerId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("QualificationGroupId")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long qualificationGroupId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceOwnerAccount")
    private String resourceOwnerAccount;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceOwnerId")
    private Long resourceOwnerId;

    private UpdateSmsQualificationRequest(Builder builder) {
        super(builder);
        this.adminIDCardExpDate = builder.adminIDCardExpDate;
        this.adminIDCardFrontFace = builder.adminIDCardFrontFace;
        this.adminIDCardNo = builder.adminIDCardNo;
        this.adminIDCardPic = builder.adminIDCardPic;
        this.adminIDCardType = builder.adminIDCardType;
        this.adminName = builder.adminName;
        this.adminPhoneNo = builder.adminPhoneNo;
        this.businessLicensePics = builder.businessLicensePics;
        this.bussinessLicenseExpDate = builder.bussinessLicenseExpDate;
        this.certifyCode = builder.certifyCode;
        this.companyName = builder.companyName;
        this.legalPersonIDCardNo = builder.legalPersonIDCardNo;
        this.legalPersonIDCardType = builder.legalPersonIDCardType;
        this.legalPersonIdCardBackSide = builder.legalPersonIdCardBackSide;
        this.legalPersonIdCardEffTime = builder.legalPersonIdCardEffTime;
        this.legalPersonIdCardFrontSide = builder.legalPersonIdCardFrontSide;
        this.legalPersonName = builder.legalPersonName;
        this.orderId = builder.orderId;
        this.otherFiles = builder.otherFiles;
        this.ownerId = builder.ownerId;
        this.qualificationGroupId = builder.qualificationGroupId;
        this.resourceOwnerAccount = builder.resourceOwnerAccount;
        this.resourceOwnerId = builder.resourceOwnerId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateSmsQualificationRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return adminIDCardExpDate
     */
    public String getAdminIDCardExpDate() {
        return this.adminIDCardExpDate;
    }

    /**
     * @return adminIDCardFrontFace
     */
    public String getAdminIDCardFrontFace() {
        return this.adminIDCardFrontFace;
    }

    /**
     * @return adminIDCardNo
     */
    public String getAdminIDCardNo() {
        return this.adminIDCardNo;
    }

    /**
     * @return adminIDCardPic
     */
    public String getAdminIDCardPic() {
        return this.adminIDCardPic;
    }

    /**
     * @return adminIDCardType
     */
    public String getAdminIDCardType() {
        return this.adminIDCardType;
    }

    /**
     * @return adminName
     */
    public String getAdminName() {
        return this.adminName;
    }

    /**
     * @return adminPhoneNo
     */
    public String getAdminPhoneNo() {
        return this.adminPhoneNo;
    }

    /**
     * @return businessLicensePics
     */
    public java.util.List<BusinessLicensePics> getBusinessLicensePics() {
        return this.businessLicensePics;
    }

    /**
     * @return bussinessLicenseExpDate
     */
    public String getBussinessLicenseExpDate() {
        return this.bussinessLicenseExpDate;
    }

    /**
     * @return certifyCode
     */
    public String getCertifyCode() {
        return this.certifyCode;
    }

    /**
     * @return companyName
     */
    public String getCompanyName() {
        return this.companyName;
    }

    /**
     * @return legalPersonIDCardNo
     */
    public String getLegalPersonIDCardNo() {
        return this.legalPersonIDCardNo;
    }

    /**
     * @return legalPersonIDCardType
     */
    public String getLegalPersonIDCardType() {
        return this.legalPersonIDCardType;
    }

    /**
     * @return legalPersonIdCardBackSide
     */
    public String getLegalPersonIdCardBackSide() {
        return this.legalPersonIdCardBackSide;
    }

    /**
     * @return legalPersonIdCardEffTime
     */
    public String getLegalPersonIdCardEffTime() {
        return this.legalPersonIdCardEffTime;
    }

    /**
     * @return legalPersonIdCardFrontSide
     */
    public String getLegalPersonIdCardFrontSide() {
        return this.legalPersonIdCardFrontSide;
    }

    /**
     * @return legalPersonName
     */
    public String getLegalPersonName() {
        return this.legalPersonName;
    }

    /**
     * @return orderId
     */
    public Long getOrderId() {
        return this.orderId;
    }

    /**
     * @return otherFiles
     */
    public java.util.List<OtherFiles> getOtherFiles() {
        return this.otherFiles;
    }

    /**
     * @return ownerId
     */
    public Long getOwnerId() {
        return this.ownerId;
    }

    /**
     * @return qualificationGroupId
     */
    public Long getQualificationGroupId() {
        return this.qualificationGroupId;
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

    public static final class Builder extends Request.Builder<UpdateSmsQualificationRequest, Builder> {
        private String adminIDCardExpDate; 
        private String adminIDCardFrontFace; 
        private String adminIDCardNo; 
        private String adminIDCardPic; 
        private String adminIDCardType; 
        private String adminName; 
        private String adminPhoneNo; 
        private java.util.List<BusinessLicensePics> businessLicensePics; 
        private String bussinessLicenseExpDate; 
        private String certifyCode; 
        private String companyName; 
        private String legalPersonIDCardNo; 
        private String legalPersonIDCardType; 
        private String legalPersonIdCardBackSide; 
        private String legalPersonIdCardEffTime; 
        private String legalPersonIdCardFrontSide; 
        private String legalPersonName; 
        private Long orderId; 
        private java.util.List<OtherFiles> otherFiles; 
        private Long ownerId; 
        private Long qualificationGroupId; 
        private String resourceOwnerAccount; 
        private Long resourceOwnerId; 

        private Builder() {
            super();
        } 

        private Builder(UpdateSmsQualificationRequest request) {
            super(request);
            this.adminIDCardExpDate = request.adminIDCardExpDate;
            this.adminIDCardFrontFace = request.adminIDCardFrontFace;
            this.adminIDCardNo = request.adminIDCardNo;
            this.adminIDCardPic = request.adminIDCardPic;
            this.adminIDCardType = request.adminIDCardType;
            this.adminName = request.adminName;
            this.adminPhoneNo = request.adminPhoneNo;
            this.businessLicensePics = request.businessLicensePics;
            this.bussinessLicenseExpDate = request.bussinessLicenseExpDate;
            this.certifyCode = request.certifyCode;
            this.companyName = request.companyName;
            this.legalPersonIDCardNo = request.legalPersonIDCardNo;
            this.legalPersonIDCardType = request.legalPersonIDCardType;
            this.legalPersonIdCardBackSide = request.legalPersonIdCardBackSide;
            this.legalPersonIdCardEffTime = request.legalPersonIdCardEffTime;
            this.legalPersonIdCardFrontSide = request.legalPersonIdCardFrontSide;
            this.legalPersonName = request.legalPersonName;
            this.orderId = request.orderId;
            this.otherFiles = request.otherFiles;
            this.ownerId = request.ownerId;
            this.qualificationGroupId = request.qualificationGroupId;
            this.resourceOwnerAccount = request.resourceOwnerAccount;
            this.resourceOwnerId = request.resourceOwnerId;
        } 

        /**
         * <p>The validity period of the administrator&quot;s ID card. Format: YYYY-MM-DD~YYYY-MM-DD.</p>
         * <blockquote>
         * <p>If the ID card has a long-term validity period, you can set the end date to 2099-12-31.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>2023-01-01~2033-01-01</p>
         */
        public Builder adminIDCardExpDate(String adminIDCardExpDate) {
            this.putQueryParameter("AdminIDCardExpDate", adminIDCardExpDate);
            this.adminIDCardExpDate = adminIDCardExpDate;
            return this;
        }

        /**
         * <p>The front photo of the administrator&quot;s ID card (the side with the national emblem). Only JPG, PNG, GIF, and JPEG formats are supported. The image size cannot exceed 5 MB. Specify the file path of the image uploaded to OSS. The file name cannot contain Chinese characters or special characters. For more information about the upload operation, see <a href="https://help.aliyun.com/document_detail/2833114.html">Upload objects to OSS</a>.</p>
         * <blockquote>
         * <p>Notice: 
         * Color originals of the certificate do not require a seal. If you upload a photocopy or a black-and-white photo, you must affix the official red seal of the enterprise on the photocopy and upload a photo of it.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>123456/111.png</p>
         */
        public Builder adminIDCardFrontFace(String adminIDCardFrontFace) {
            this.putQueryParameter("AdminIDCardFrontFace", adminIDCardFrontFace);
            this.adminIDCardFrontFace = adminIDCardFrontFace;
            return this;
        }

        /**
         * <p>The ID card number of the administrator.</p>
         * 
         * <strong>example:</strong>
         * <p>511391********5123</p>
         */
        public Builder adminIDCardNo(String adminIDCardNo) {
            this.putQueryParameter("AdminIDCardNo", adminIDCardNo);
            this.adminIDCardNo = adminIDCardNo;
            return this;
        }

        /**
         * <p>The back photo of the administrator&quot;s ID card (the side with the portrait). Only JPG, PNG, GIF, and JPEG formats are supported. The image size cannot exceed 5 MB. Specify the file path of the image uploaded to OSS. The file name cannot contain Chinese characters or special characters. For more information about the upload operation, see <a href="https://help.aliyun.com/document_detail/2833114.html">Upload objects to OSS</a>.</p>
         * <blockquote>
         * <p>Notice: 
         * Color originals of the certificate do not require a seal. If you upload a photocopy or a black-and-white photo, you must affix the official red seal of the enterprise on the photocopy and upload a photo of it.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>123456/111.png</p>
         */
        public Builder adminIDCardPic(String adminIDCardPic) {
            this.putQueryParameter("AdminIDCardPic", adminIDCardPic);
            this.adminIDCardPic = adminIDCardPic;
            return this;
        }

        /**
         * <p>The ID card type of the administrator. Valid values:</p>
         * <ul>
         * <li>identityCard: Resident identity card.</li>
         * <li>passport: Passport.</li>
         * <li>homeReturnPermit: Mainland Travel Permit for Hong Kong and Macao Residents.</li>
         * <li>TaiwanCompatriotPermit: Mainland Travel Permit for Taiwan Residents.</li>
         * <li>residencePermit: Residence Permit for Hong Kong, Macao, and Taiwan Residents.</li>
         * <li>other: Other.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>identityCard</p>
         */
        public Builder adminIDCardType(String adminIDCardType) {
            this.putQueryParameter("AdminIDCardType", adminIDCardType);
            this.adminIDCardType = adminIDCardType;
            return this;
        }

        /**
         * <p>The name of the administrator.</p>
         * <blockquote>
         * <p>The administrator (also known as the handler) refers to the person who logs on to the Alibaba Cloud account and manages the SMS business. This is typically the operations personnel who manages the qualifications, signatures, and templates under the Alibaba Cloud account, sends SMS messages, and can receive verification codes on their mobile phone. The administrator is not necessarily the account administrator of the Alibaba Cloud account, and the administrator can be the same person as the legal representative of the enterprise.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>Li Hua</p>
         */
        public Builder adminName(String adminName) {
            this.putQueryParameter("AdminName", adminName);
            this.adminName = adminName;
            return this;
        }

        /**
         * <p>The mobile phone number of the administrator. Format: a mobile phone number with the +, +86, 0086, or 86 prefix, or without any prefix, such as 1390000****.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>137********</p>
         */
        public Builder adminPhoneNo(String adminPhoneNo) {
            this.putQueryParameter("AdminPhoneNo", adminPhoneNo);
            this.adminPhoneNo = adminPhoneNo;
            return this;
        }

        /**
         * <p>The enterprise business certificate information. This parameter is required when the purpose of the qualification to be modified is for third-party use.</p>
         */
        public Builder businessLicensePics(java.util.List<BusinessLicensePics> businessLicensePics) {
            String businessLicensePicsShrink = shrink(businessLicensePics, "BusinessLicensePics", "json");
            this.putQueryParameter("BusinessLicensePics", businessLicensePicsShrink);
            this.businessLicensePics = businessLicensePics;
            return this;
        }

        /**
         * <p>The validity period of the business certificate. Format: YYYY-MM-DD~YYYY-MM-DD.</p>
         * <blockquote>
         * <p>If the certificate has a long-term validity period, you can set the end date to 2099-12-31.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>2023-01-01~2033-01-01</p>
         */
        public Builder bussinessLicenseExpDate(String bussinessLicenseExpDate) {
            this.putQueryParameter("BussinessLicenseExpDate", bussinessLicenseExpDate);
            this.bussinessLicenseExpDate = bussinessLicenseExpDate;
            return this;
        }

        /**
         * <p>The mobile phone verification code. Call the <a href="~~RequiredPhoneCode~~">RequiredPhoneCode</a> operation and pass in the <strong>administrator mobile phone number</strong>, and then enter the received SMS verification code here.</p>
         * <blockquote>
         * <p>You can use <a href="~~ValidPhoneCode~~">ValidPhoneCode</a> to verify whether the SMS verification code is correct before passing it in.</p>
         * </blockquote>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1234</p>
         */
        public Builder certifyCode(String certifyCode) {
            this.putQueryParameter("CertifyCode", certifyCode);
            this.certifyCode = certifyCode;
            return this;
        }

        /**
         * <p>The enterprise name. Supported symbols include the middle dot (·), Chinese brackets (【】 and （）), English parentheses (()), and spaces. The name cannot contain other symbols or consist only of digits. The maximum length is 150 characters.</p>
         * 
         * <strong>example:</strong>
         * <p>Alibaba Cloud Communications Co., Ltd</p>
         */
        public Builder companyName(String companyName) {
            this.putQueryParameter("CompanyName", companyName);
            this.companyName = companyName;
            return this;
        }

        /**
         * <p>The ID card number of the legal representative.</p>
         * 
         * <strong>example:</strong>
         * <p>511391********5123</p>
         */
        public Builder legalPersonIDCardNo(String legalPersonIDCardNo) {
            this.putQueryParameter("LegalPersonIDCardNo", legalPersonIDCardNo);
            this.legalPersonIDCardNo = legalPersonIDCardNo;
            return this;
        }

        /**
         * <p>The ID card type of the legal representative. Valid values:</p>
         * <ul>
         * <li>identityCard: Resident identity card.</li>
         * <li>passport: Passport.</li>
         * <li>homeReturnPermit: Mainland Travel Permit for Hong Kong and Macao Residents.</li>
         * <li>TaiwanCompatriotPermit: Mainland Travel Permit for Taiwan Residents.</li>
         * <li>residencePermit: Residence Permit for Hong Kong, Macao, and Taiwan Residents.</li>
         * <li>other: Other.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>identityCard</p>
         */
        public Builder legalPersonIDCardType(String legalPersonIDCardType) {
            this.putQueryParameter("LegalPersonIDCardType", legalPersonIDCardType);
            this.legalPersonIDCardType = legalPersonIDCardType;
            return this;
        }

        /**
         * <p>The back photo of the legal representative&quot;s ID card (the side with the portrait). Only JPG, PNG, GIF, and JPEG formats are supported. The image size cannot exceed 5 MB. Specify the file path of the image uploaded to OSS. The file name cannot contain Chinese characters or special characters. For more information about the upload operation, see <a href="https://help.aliyun.com/document_detail/2833114.html">Upload objects to OSS</a>.</p>
         * <blockquote>
         * <p>The system verifies the information based on the legal representative&quot;s name and ID card number that you provide. If the verification fails, you must upload the photo of the legal representative&quot;s ID card.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>123456/111.png</p>
         */
        public Builder legalPersonIdCardBackSide(String legalPersonIdCardBackSide) {
            this.putQueryParameter("LegalPersonIdCardBackSide", legalPersonIdCardBackSide);
            this.legalPersonIdCardBackSide = legalPersonIdCardBackSide;
            return this;
        }

        /**
         * <p>The validity period of the legal representative&quot;s ID card. Format: YYYY-MM-DD~YYYY-MM-DD.</p>
         * <blockquote>
         * <p>If the ID card has a long-term validity period, you can set the end date to 2099-12-31.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>2023-01-01~2033-01-01</p>
         */
        public Builder legalPersonIdCardEffTime(String legalPersonIdCardEffTime) {
            this.putQueryParameter("LegalPersonIdCardEffTime", legalPersonIdCardEffTime);
            this.legalPersonIdCardEffTime = legalPersonIdCardEffTime;
            return this;
        }

        /**
         * <p>The front photo of the legal representative&quot;s ID card (the side with the national emblem). Only JPG, PNG, GIF, and JPEG formats are supported. The image size cannot exceed 5 MB. Specify the file path of the image uploaded to OSS. The file name cannot contain Chinese characters or special characters. For more information about the upload operation, see <a href="https://help.aliyun.com/document_detail/2833114.html">Upload objects to OSS</a>.</p>
         * <blockquote>
         * <p>The system verifies the information based on the legal representative&quot;s name and ID card number that you provide. If the verification fails, you must upload the photo of the legal representative&quot;s ID card.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>123456/111.png</p>
         */
        public Builder legalPersonIdCardFrontSide(String legalPersonIdCardFrontSide) {
            this.putQueryParameter("LegalPersonIdCardFrontSide", legalPersonIdCardFrontSide);
            this.legalPersonIdCardFrontSide = legalPersonIdCardFrontSide;
            return this;
        }

        /**
         * <p>The name of the legal representative.</p>
         * <blockquote>
         * <ul>
         * <li>If the organization certificate does not contain information about the legal representative but contains information about the person in charge or chief representative, prepare the ID card photo of the corresponding person in charge or chief representative on the certificate.</li>
         * <li>If the organization certificate does not contain information about the legal representative or any person in charge, prepare the name and ID card photo of the primary person in charge of the business.</li>
         * </ul>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>Li Hua</p>
         */
        public Builder legalPersonName(String legalPersonName) {
            this.putQueryParameter("LegalPersonName", legalPersonName);
            this.legalPersonName = legalPersonName;
            return this;
        }

        /**
         * <p>The review order ID. You can obtain the qualifications and their corresponding review order IDs under the current account by <a href="~~QuerySmsQualificationRecord~~">querying the qualification list</a>.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>2001*****</p>
         */
        public Builder orderId(Long orderId) {
            this.putQueryParameter("OrderId", orderId);
            this.orderId = orderId;
            return this;
        }

        /**
         * <p>The additional materials. If you have other supporting documents, remark materials, or photos, you can upload them here.</p>
         */
        public Builder otherFiles(java.util.List<OtherFiles> otherFiles) {
            String otherFilesShrink = shrink(otherFiles, "OtherFiles", "json");
            this.putQueryParameter("OtherFiles", otherFilesShrink);
            this.otherFiles = otherFiles;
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
         * <p>The qualification ID, which is the ID returned when you <a href="~~SubmitSmsQualification~~">apply for an SMS qualification</a>. You can obtain the qualification IDs under the current account by <a href="~~QuerySmsQualificationRecord~~">querying the qualification list</a>.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>10000****</p>
         */
        public Builder qualificationGroupId(Long qualificationGroupId) {
            this.putQueryParameter("QualificationGroupId", qualificationGroupId);
            this.qualificationGroupId = qualificationGroupId;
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

        @Override
        public UpdateSmsQualificationRequest build() {
            return new UpdateSmsQualificationRequest(this);
        } 

    } 

    /**
     * 
     * {@link UpdateSmsQualificationRequest} extends {@link TeaModel}
     *
     * <p>UpdateSmsQualificationRequest</p>
     */
    public static class BusinessLicensePics extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("LicensePic")
        private String licensePic;

        @com.aliyun.core.annotation.NameInMap("Type")
        private String type;

        private BusinessLicensePics(Builder builder) {
            this.licensePic = builder.licensePic;
            this.type = builder.type;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static BusinessLicensePics create() {
            return builder().build();
        }

        /**
         * @return licensePic
         */
        public String getLicensePic() {
            return this.licensePic;
        }

        /**
         * @return type
         */
        public String getType() {
            return this.type;
        }

        public static final class Builder {
            private String licensePic; 
            private String type; 

            private Builder() {
            } 

            private Builder(BusinessLicensePics model) {
                this.licensePic = model.licensePic;
                this.type = model.type;
            } 

            /**
             * <p>The business certificate image. Only JPG, PNG, GIF, and JPEG formats are supported. The image size cannot exceed 5 MB. Specify the file path of the image uploaded to OSS. The file name cannot contain Chinese characters or special characters. For more information about the upload operation, see <a href="https://help.aliyun.com/document_detail/2833114.html">Upload objects to OSS</a>.</p>
             * <blockquote>
             * <p>Notice: 
             * Color originals of the certificate do not require a seal. If you upload a photocopy or a black-and-white photo, you must affix the official red seal of the enterprise on the photocopy and upload a photo of it.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>123456/111.png</p>
             */
            public Builder licensePic(String licensePic) {
                this.licensePic = licensePic;
                return this;
            }

            /**
             * <p>The business certificate type. Valid values:</p>
             * <ul>
             * <li>socialCreditLicense: Social credit code certificate.</li>
             * <li>businessLicense: Enterprise business license.</li>
             * <li>signLegalLicense: Legal person certificate of a public institution.</li>
             * <li>otherLicense: Other.</li>
             * </ul>
             * <p>Upload one of the preceding certificates. The certificate must contain the enterprise name, unified social credit code, and certificate validity period.</p>
             * 
             * <strong>example:</strong>
             * <p>businessLicense</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            public BusinessLicensePics build() {
                return new BusinessLicensePics(this);
            } 

        } 

    }
    /**
     * 
     * {@link UpdateSmsQualificationRequest} extends {@link TeaModel}
     *
     * <p>UpdateSmsQualificationRequest</p>
     */
    public static class OtherFiles extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("LicensePic")
        private String licensePic;

        private OtherFiles(Builder builder) {
            this.licensePic = builder.licensePic;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static OtherFiles create() {
            return builder().build();
        }

        /**
         * @return licensePic
         */
        public String getLicensePic() {
            return this.licensePic;
        }

        public static final class Builder {
            private String licensePic; 

            private Builder() {
            } 

            private Builder(OtherFiles model) {
                this.licensePic = model.licensePic;
            } 

            /**
             * <p>The additional material file. Only PNG, JPG, JPEG, DOC, DOCX, and PDF formats are supported. The file size cannot exceed 5 MB. Specify the file path of the file uploaded to OSS. The file name cannot contain Chinese characters or special characters. For more information about the upload operation, see <a href="https://help.aliyun.com/document_detail/2833114.html">Upload objects to OSS</a>.</p>
             * 
             * <strong>example:</strong>
             * <p>123456/111.png</p>
             */
            public Builder licensePic(String licensePic) {
                this.licensePic = licensePic;
                return this;
            }

            public OtherFiles build() {
                return new OtherFiles(this);
            } 

        } 

    }
}
