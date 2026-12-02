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
 * {@link SubmitSmsQualificationRequest} extends {@link RequestModel}
 *
 * <p>SubmitSmsQualificationRequest</p>
 */
public class SubmitSmsQualificationRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AdminIDCardExpDate")
    @com.aliyun.core.annotation.Validation(required = true)
    private String adminIDCardExpDate;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AdminIDCardFrontFace")
    @com.aliyun.core.annotation.Validation(required = true)
    private String adminIDCardFrontFace;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AdminIDCardNo")
    @com.aliyun.core.annotation.Validation(required = true)
    private String adminIDCardNo;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AdminIDCardPic")
    @com.aliyun.core.annotation.Validation(required = true)
    private String adminIDCardPic;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AdminIDCardType")
    @com.aliyun.core.annotation.Validation(required = true)
    private String adminIDCardType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AdminName")
    @com.aliyun.core.annotation.Validation(required = true)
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
    @com.aliyun.core.annotation.Validation(required = true)
    private String bussinessLicenseExpDate;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CertifyCode")
    @com.aliyun.core.annotation.Validation(required = true)
    private String certifyCode;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CompanyName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String companyName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CompanyType")
    @com.aliyun.core.annotation.Validation(required = true)
    private String companyType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("LegalPersonIDCardNo")
    @com.aliyun.core.annotation.Validation(required = true)
    private String legalPersonIDCardNo;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("LegalPersonIDCardType")
    @com.aliyun.core.annotation.Validation(required = true)
    private String legalPersonIDCardType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("LegalPersonIdCardBackSide")
    private String legalPersonIdCardBackSide;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("LegalPersonIdCardEffTime")
    @com.aliyun.core.annotation.Validation(required = true)
    private String legalPersonIdCardEffTime;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("LegalPersonIdCardFrontSide")
    private String legalPersonIdCardFrontSide;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("LegalPersonName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String legalPersonName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OrganizationCode")
    @com.aliyun.core.annotation.Validation(required = true)
    private String organizationCode;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OtherFiles")
    private java.util.List<OtherFiles> otherFiles;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OwnerId")
    private Long ownerId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("QualificationName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String qualificationName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Remark")
    private String remark;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceOwnerAccount")
    private String resourceOwnerAccount;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceOwnerId")
    private Long resourceOwnerId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("UseBySelf")
    @com.aliyun.core.annotation.Validation(required = true)
    private Boolean useBySelf;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("WhetherShare")
    @com.aliyun.core.annotation.Validation(required = true)
    private Boolean whetherShare;

    private SubmitSmsQualificationRequest(Builder builder) {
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
        this.companyType = builder.companyType;
        this.legalPersonIDCardNo = builder.legalPersonIDCardNo;
        this.legalPersonIDCardType = builder.legalPersonIDCardType;
        this.legalPersonIdCardBackSide = builder.legalPersonIdCardBackSide;
        this.legalPersonIdCardEffTime = builder.legalPersonIdCardEffTime;
        this.legalPersonIdCardFrontSide = builder.legalPersonIdCardFrontSide;
        this.legalPersonName = builder.legalPersonName;
        this.organizationCode = builder.organizationCode;
        this.otherFiles = builder.otherFiles;
        this.ownerId = builder.ownerId;
        this.qualificationName = builder.qualificationName;
        this.remark = builder.remark;
        this.resourceOwnerAccount = builder.resourceOwnerAccount;
        this.resourceOwnerId = builder.resourceOwnerId;
        this.useBySelf = builder.useBySelf;
        this.whetherShare = builder.whetherShare;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SubmitSmsQualificationRequest create() {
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
     * @return companyType
     */
    public String getCompanyType() {
        return this.companyType;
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
     * @return organizationCode
     */
    public String getOrganizationCode() {
        return this.organizationCode;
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
     * @return qualificationName
     */
    public String getQualificationName() {
        return this.qualificationName;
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
     * @return useBySelf
     */
    public Boolean getUseBySelf() {
        return this.useBySelf;
    }

    /**
     * @return whetherShare
     */
    public Boolean getWhetherShare() {
        return this.whetherShare;
    }

    public static final class Builder extends Request.Builder<SubmitSmsQualificationRequest, Builder> {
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
        private String companyType; 
        private String legalPersonIDCardNo; 
        private String legalPersonIDCardType; 
        private String legalPersonIdCardBackSide; 
        private String legalPersonIdCardEffTime; 
        private String legalPersonIdCardFrontSide; 
        private String legalPersonName; 
        private String organizationCode; 
        private java.util.List<OtherFiles> otherFiles; 
        private Long ownerId; 
        private String qualificationName; 
        private String remark; 
        private String resourceOwnerAccount; 
        private Long resourceOwnerId; 
        private Boolean useBySelf; 
        private Boolean whetherShare; 

        private Builder() {
            super();
        } 

        private Builder(SubmitSmsQualificationRequest request) {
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
            this.companyType = request.companyType;
            this.legalPersonIDCardNo = request.legalPersonIDCardNo;
            this.legalPersonIDCardType = request.legalPersonIDCardType;
            this.legalPersonIdCardBackSide = request.legalPersonIdCardBackSide;
            this.legalPersonIdCardEffTime = request.legalPersonIdCardEffTime;
            this.legalPersonIdCardFrontSide = request.legalPersonIdCardFrontSide;
            this.legalPersonName = request.legalPersonName;
            this.organizationCode = request.organizationCode;
            this.otherFiles = request.otherFiles;
            this.ownerId = request.ownerId;
            this.qualificationName = request.qualificationName;
            this.remark = request.remark;
            this.resourceOwnerAccount = request.resourceOwnerAccount;
            this.resourceOwnerId = request.resourceOwnerId;
            this.useBySelf = request.useBySelf;
            this.whetherShare = request.whetherShare;
        } 

        /**
         * <p>The validity period of the administrator&quot;s ID card. Format: YYYY-MM-DD~YYYY-MM-DD.</p>
         * <blockquote>
         * <p>If the ID card has a long-term validity period, you can enter 2099-12-31 as the end date.</p>
         * </blockquote>
         * <p>This parameter is required.</p>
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
         * <p>The front-side photo of the administrator&quot;s ID card (the side with the national emblem). Only JPG, PNG, GIF, and JPEG formats are supported. The image size cannot exceed 5 MB. Enter the file path parameter of the file uploaded to OSS. The name of the file to be uploaded cannot contain Chinese characters or special characters. For more information about the upload operation, see <a href="https://help.aliyun.com/document_detail/2833114.html">Upload objects</a>.</p>
         * <blockquote>
         * <p>Notice: 
         * The color original of the certificate does not need to be stamped. If you upload a photocopy or a black-and-white photo, you must affix the official red seal of the enterprise on the photocopy and upload the photo.</p>
         * </blockquote>
         * <p>This parameter is required.</p>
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
         * <p>This parameter is required.</p>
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
         * <p>The back-side photo of the administrator&quot;s ID card (the side with the portrait). Only JPG, PNG, GIF, and JPEG formats are supported. The image size cannot exceed 5 MB. Enter the file path parameter of the file uploaded to OSS. The name of the file to be uploaded cannot contain Chinese characters or special characters. For more information about the upload operation, see <a href="https://help.aliyun.com/document_detail/2833114.html">Upload objects</a>.</p>
         * <blockquote>
         * <p>Notice: 
         * The color original of the certificate does not need to be stamped. If you upload a photocopy or a black-and-white photo, you must affix the official red seal of the enterprise on the photocopy and upload the photo.</p>
         * </blockquote>
         * <p>This parameter is required.</p>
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
         * <p>The type of the administrator&quot;s ID card. Valid values:</p>
         * <ul>
         * <li>identityCard: Resident identity card.</li>
         * <li>passport: Passport.</li>
         * <li>homeReturnPermit: Mainland Travel Permit for Hong Kong and Macao Residents.</li>
         * <li>TaiwanCompatriotPermit: Mainland Travel Permit for Taiwan Residents.</li>
         * <li>residencePermit: Residence Permit for Hong Kong, Macao, and Taiwan Residents.</li>
         * <li>other: Other.</li>
         * </ul>
         * <p>This parameter is required.</p>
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
         * <p>The name of the administrator. The length cannot exceed 50 characters. <strong>Under the current <a href="https://help.aliyun.com/document_detail/2873145.html">real-name registration requirements for SMS signatures</a>, if the same administrator applies for qualifications for multiple different enterprises, the registration will fail. Ensure one administrator per enterprise to improve the registration success rate.</strong></p>
         * <blockquote>
         * <p>The administrator (also known as the handler) refers to the person who logs on to the Alibaba Cloud account and manages the SMS business. Generally, this is the operations personnel who manages the qualifications, signatures, and templates under this Alibaba Cloud account and sends SMS messages, and whose mobile phone number can receive verification codes. The administrator is not necessarily the administrator of this Alibaba Cloud account, and the administrator can be the same person as the legal person of the enterprise.</p>
         * </blockquote>
         * <p>This parameter is required.</p>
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
         * <p>The mobile phone number of the administrator. Format: +, +86, 0086, 86, or a mobile phone number without any prefix, such as 1390000****.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>137****1234</p>
         */
        public Builder adminPhoneNo(String adminPhoneNo) {
            this.putQueryParameter("AdminPhoneNo", adminPhoneNo);
            this.adminPhoneNo = adminPhoneNo;
            return this;
        }

        /**
         * <p>The enterprise business license information. This parameter is required when <code>UseBySelf</code> is set to <code>false</code> (third-party use).</p>
         * <blockquote>
         * <ul>
         * <li>According to the real-name registration and regulatory requirements of carriers, provide the relevant field information. Otherwise, the probability of review failure or carrier registration failure significantly increases.</li>
         * </ul>
         * </blockquote>
         */
        public Builder businessLicensePics(java.util.List<BusinessLicensePics> businessLicensePics) {
            String businessLicensePicsShrink = shrink(businessLicensePics, "BusinessLicensePics", "json");
            this.putQueryParameter("BusinessLicensePics", businessLicensePicsShrink);
            this.businessLicensePics = businessLicensePics;
            return this;
        }

        /**
         * <p>The validity period of the business license. Format: YYYY-MM-DD~YYYY-MM-DD.</p>
         * <blockquote>
         * <p>If the certificate has a long-term validity period, you can enter 2099-12-31 as the end date.</p>
         * </blockquote>
         * <p>This parameter is required.</p>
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
         * <p>The mobile phone verification code. Call the <a href="~~RequiredPhoneCode~~">RequiredPhoneCode</a> operation and pass in the <strong>administrator&quot;s mobile phone number</strong>, and then enter the received SMS verification code here.</p>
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
         * <p>The enterprise name. Supported symbols include the middle dot <code>·</code>, Chinese brackets <code>【】</code> and <code>（）</code>, English parentheses <code>()</code>, and spaces. Other symbols or pure digits are not allowed. The length cannot exceed 150 characters.</p>
         * <p>This parameter is required.</p>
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
         * <p>The type of the enterprise. Valid values:</p>
         * <ul>
         * <li><p>COMPANY: Enterprise.</p>
         * </li>
         * <li><p>NON_PROFIT_ORGANIZATION: Government agency or public institution.</p>
         * </li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>COMPANY</p>
         */
        public Builder companyType(String companyType) {
            this.putQueryParameter("CompanyType", companyType);
            this.companyType = companyType;
            return this;
        }

        /**
         * <p>The ID card number of the legal representative.</p>
         * <p>This parameter is required.</p>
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
         * <p>The type of the legal representative&quot;s ID card. Valid values:</p>
         * <ul>
         * <li>identityCard: Resident identity card.</li>
         * <li>passport: Passport.</li>
         * <li>homeReturnPermit: Mainland Travel Permit for Hong Kong and Macao Residents.</li>
         * <li>TaiwanCompatriotPermit: Mainland Travel Permit for Taiwan Residents.</li>
         * <li>residencePermit: Residence Permit for Hong Kong, Macao, and Taiwan Residents.</li>
         * <li>other: Other.</li>
         * </ul>
         * <p>This parameter is required.</p>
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
         * <p>The back-side photo of the legal representative&quot;s ID card (the side with the portrait). Only JPG, PNG, GIF, and JPEG formats are supported. The image size cannot exceed 5 MB. Enter the file path parameter of the file uploaded to OSS. The name of the file to be uploaded cannot contain Chinese characters or special characters. For more information about the upload operation, see <a href="https://help.aliyun.com/document_detail/2833114.html">Upload objects</a>.</p>
         * <blockquote>
         * <p>The system verifies the information based on the legal person&quot;s name and ID card number you entered. If the verification fails, you must upload the photo of the legal representative&quot;s ID card.</p>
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
         * <p>If the ID card has a long-term validity period, you can enter 2099-12-31 as the end date.</p>
         * </blockquote>
         * <p>This parameter is required.</p>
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
         * <p>The front-side photo of the legal representative&quot;s ID card (the side with the national emblem). Only JPG, PNG, GIF, and JPEG formats are supported. The image size cannot exceed 5 MB. Enter the file path parameter of the file uploaded to OSS. The name of the file to be uploaded cannot contain Chinese characters or special characters. For more information about the upload operation, see <a href="https://help.aliyun.com/document_detail/2833114.html">Upload objects</a>.</p>
         * <blockquote>
         * <p>The system verifies the information based on the legal person&quot;s name and ID card number you entered. If the verification fails, you must upload the photo of the legal representative&quot;s ID card.</p>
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
         * <p>The name of the legal representative. The length cannot exceed 50 characters.</p>
         * <blockquote>
         * <ul>
         * <li>If the organization certificate does not contain information about the legal representative but contains information about the person in charge or chief representative, prepare the ID card photo of the corresponding person in charge or chief representative on the certificate.</li>
         * <li>If the organization certificate does not contain information about the legal representative or any person in charge, prepare the name and ID card photo of the main person in charge of the business.</li>
         * </ul>
         * </blockquote>
         * <p>This parameter is required.</p>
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
         * <p>The unified social credit code. The length cannot exceed 150 characters.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>910X********0012</p>
         */
        public Builder organizationCode(String organizationCode) {
            this.putQueryParameter("OrganizationCode", organizationCode);
            this.organizationCode = organizationCode;
            return this;
        }

        /**
         * <p>Additional materials. If you have other certificates, remark materials, or photos, you can upload them here.</p>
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
         * <p>The name of the qualification. It is used to manage and distinguish multiple qualifications you apply for and does not appear in SMS content. The name cannot be the same as an existing qualification name. It supports only Chinese characters, English letters, or a combination of letters and digits. Symbols and pure digits are not supported. The length cannot exceed 100 characters.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>Alibaba Cloud Communications Co., Ltd. qualification Li Hua</p>
         */
        public Builder qualificationName(String qualificationName) {
            this.putQueryParameter("QualificationName", qualificationName);
            this.qualificationName = qualificationName;
            return this;
        }

        /**
         * <p>The remarks. If you have other information to explain or need to leave notes for the qualification verification personnel, you can add a description here.</p>
         * 
         * <strong>example:</strong>
         * <p>None</p>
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
         * <p>The purpose of the qualification application. Valid values:</p>
         * <ul>
         * <li><strong>true</strong>: <strong>Self-use</strong>. The entity to which the signature belongs is the same as the entity that has completed the real-name verification for this account.</li>
         * <li><strong>false</strong>: <strong>Third-party use</strong>. The entity to which the signature belongs is different from the entity that has completed the real-name verification for this account.</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder useBySelf(Boolean useBySelf) {
            this.putQueryParameter("UseBySelf", useBySelf);
            this.useBySelf = useBySelf;
            return this;
        }

        /**
         * <p>Qualification authorization. Specifies whether you agree to share qualifications with other Cloud Communications products (such as domestic voice and domestic number privacy protection). Qualifications can be shared and reused only when you apply for a <strong>self-use qualification</strong> and the qualification information <strong>is consistent with the enterprise information verified for the current Alibaba Cloud account</strong>. It is invalid in other cases. Valid values:</p>
         * <ul>
         * <li>true: Agree. Your qualification information can be invoked during the qualification verification phase of other Cloud Communications products, exempting you from repeated verification.</li>
         * <li>false: Disagree.</li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder whetherShare(Boolean whetherShare) {
            this.putQueryParameter("WhetherShare", whetherShare);
            this.whetherShare = whetherShare;
            return this;
        }

        @Override
        public SubmitSmsQualificationRequest build() {
            return new SubmitSmsQualificationRequest(this);
        } 

    } 

    /**
     * 
     * {@link SubmitSmsQualificationRequest} extends {@link TeaModel}
     *
     * <p>SubmitSmsQualificationRequest</p>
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
             * <p>The business license image. Only JPG, PNG, GIF, and JPEG formats are supported. The image size cannot exceed 5 MB. Enter the file path parameter of the file uploaded to OSS. The name of the file to be uploaded cannot contain Chinese characters or special characters. For more information about the upload operation, see <a href="https://help.aliyun.com/document_detail/2833114.html">Upload objects</a>.</p>
             * <blockquote>
             * <p>Notice: </p>
             * </blockquote>
             * <p>The color original of the certificate does not need to be stamped. If you upload a photocopy or a black-and-white photo, you must affix the official red seal of the enterprise on the photocopy and upload the photo.</p>
             * 
             * <strong>example:</strong>
             * <p>123456/111.png</p>
             */
            public Builder licensePic(String licensePic) {
                this.licensePic = licensePic;
                return this;
            }

            /**
             * <p>The type of the business license. Valid values:</p>
             * <ul>
             * <li>socialCreditLicense: Unified social credit code certificate.</li>
             * <li>businessLicense: Enterprise business license.</li>
             * <li>signLegalLicense: Legal person certificate of a public institution.</li>
             * <li>otherLicense: Other.</li>
             * </ul>
             * <p>Select one type to upload. The certificate must contain the enterprise name, unified social credit code, and certificate validity period.</p>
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
     * {@link SubmitSmsQualificationRequest} extends {@link TeaModel}
     *
     * <p>SubmitSmsQualificationRequest</p>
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
             * <p>The additional material file. Only PNG, JPG, JPEG, DOC, DOCX, and PDF formats are supported. The file size cannot exceed 5 MB. Enter the file path parameter of the file uploaded to OSS. The name of the file to be uploaded cannot contain Chinese characters or special characters. For more information about the upload operation, see <a href="https://help.aliyun.com/document_detail/2833114.html">Upload objects</a>.</p>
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
