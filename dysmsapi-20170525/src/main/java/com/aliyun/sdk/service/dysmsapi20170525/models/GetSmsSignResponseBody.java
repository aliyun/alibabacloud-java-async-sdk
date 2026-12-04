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
 * {@link GetSmsSignResponseBody} extends {@link TeaModel}
 *
 * <p>GetSmsSignResponseBody</p>
 */
public class GetSmsSignResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("AppIcpRecordId")
    private Long appIcpRecordId;

    @com.aliyun.core.annotation.NameInMap("ApplyScene")
    private String applyScene;

    @com.aliyun.core.annotation.NameInMap("AuditInfo")
    private AuditInfo auditInfo;

    @com.aliyun.core.annotation.NameInMap("AuthorizationLetterAuditPass")
    private Boolean authorizationLetterAuditPass;

    @com.aliyun.core.annotation.NameInMap("AuthorizationLetterId")
    private Long authorizationLetterId;

    @com.aliyun.core.annotation.NameInMap("Code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("CreateDate")
    private String createDate;

    @com.aliyun.core.annotation.NameInMap("FileUrlList")
    private java.util.List<String> fileUrlList;

    @com.aliyun.core.annotation.NameInMap("Message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("OrderId")
    private String orderId;

    @com.aliyun.core.annotation.NameInMap("QualificationId")
    private Long qualificationId;

    @com.aliyun.core.annotation.NameInMap("RegisterResult")
    private Integer registerResult;

    @com.aliyun.core.annotation.NameInMap("Remark")
    private String remark;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("SignCode")
    private String signCode;

    @com.aliyun.core.annotation.NameInMap("SignIspRegisterDetailList")
    private java.util.List<SignIspRegisterDetailList> signIspRegisterDetailList;

    @com.aliyun.core.annotation.NameInMap("SignName")
    private String signName;

    @com.aliyun.core.annotation.NameInMap("SignStatus")
    private Long signStatus;

    @com.aliyun.core.annotation.NameInMap("SignTag")
    private String signTag;

    @com.aliyun.core.annotation.NameInMap("SignUsage")
    private String signUsage;

    @com.aliyun.core.annotation.NameInMap("ThirdParty")
    private Boolean thirdParty;

    @com.aliyun.core.annotation.NameInMap("TrademarkId")
    private Long trademarkId;

    private GetSmsSignResponseBody(Builder builder) {
        this.appIcpRecordId = builder.appIcpRecordId;
        this.applyScene = builder.applyScene;
        this.auditInfo = builder.auditInfo;
        this.authorizationLetterAuditPass = builder.authorizationLetterAuditPass;
        this.authorizationLetterId = builder.authorizationLetterId;
        this.code = builder.code;
        this.createDate = builder.createDate;
        this.fileUrlList = builder.fileUrlList;
        this.message = builder.message;
        this.orderId = builder.orderId;
        this.qualificationId = builder.qualificationId;
        this.registerResult = builder.registerResult;
        this.remark = builder.remark;
        this.requestId = builder.requestId;
        this.signCode = builder.signCode;
        this.signIspRegisterDetailList = builder.signIspRegisterDetailList;
        this.signName = builder.signName;
        this.signStatus = builder.signStatus;
        this.signTag = builder.signTag;
        this.signUsage = builder.signUsage;
        this.thirdParty = builder.thirdParty;
        this.trademarkId = builder.trademarkId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetSmsSignResponseBody create() {
        return builder().build();
    }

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
     * @return applyScene
     */
    public String getApplyScene() {
        return this.applyScene;
    }

    /**
     * @return auditInfo
     */
    public AuditInfo getAuditInfo() {
        return this.auditInfo;
    }

    /**
     * @return authorizationLetterAuditPass
     */
    public Boolean getAuthorizationLetterAuditPass() {
        return this.authorizationLetterAuditPass;
    }

    /**
     * @return authorizationLetterId
     */
    public Long getAuthorizationLetterId() {
        return this.authorizationLetterId;
    }

    /**
     * @return code
     */
    public String getCode() {
        return this.code;
    }

    /**
     * @return createDate
     */
    public String getCreateDate() {
        return this.createDate;
    }

    /**
     * @return fileUrlList
     */
    public java.util.List<String> getFileUrlList() {
        return this.fileUrlList;
    }

    /**
     * @return message
     */
    public String getMessage() {
        return this.message;
    }

    /**
     * @return orderId
     */
    public String getOrderId() {
        return this.orderId;
    }

    /**
     * @return qualificationId
     */
    public Long getQualificationId() {
        return this.qualificationId;
    }

    /**
     * @return registerResult
     */
    public Integer getRegisterResult() {
        return this.registerResult;
    }

    /**
     * @return remark
     */
    public String getRemark() {
        return this.remark;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return signCode
     */
    public String getSignCode() {
        return this.signCode;
    }

    /**
     * @return signIspRegisterDetailList
     */
    public java.util.List<SignIspRegisterDetailList> getSignIspRegisterDetailList() {
        return this.signIspRegisterDetailList;
    }

    /**
     * @return signName
     */
    public String getSignName() {
        return this.signName;
    }

    /**
     * @return signStatus
     */
    public Long getSignStatus() {
        return this.signStatus;
    }

    /**
     * @return signTag
     */
    public String getSignTag() {
        return this.signTag;
    }

    /**
     * @return signUsage
     */
    public String getSignUsage() {
        return this.signUsage;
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

    public static final class Builder {
        private Long appIcpRecordId; 
        private String applyScene; 
        private AuditInfo auditInfo; 
        private Boolean authorizationLetterAuditPass; 
        private Long authorizationLetterId; 
        private String code; 
        private String createDate; 
        private java.util.List<String> fileUrlList; 
        private String message; 
        private String orderId; 
        private Long qualificationId; 
        private Integer registerResult; 
        private String remark; 
        private String requestId; 
        private String signCode; 
        private java.util.List<SignIspRegisterDetailList> signIspRegisterDetailList; 
        private String signName; 
        private Long signStatus; 
        private String signTag; 
        private String signUsage; 
        private Boolean thirdParty; 
        private Long trademarkId; 

        private Builder() {
        } 

        private Builder(GetSmsSignResponseBody model) {
            this.appIcpRecordId = model.appIcpRecordId;
            this.applyScene = model.applyScene;
            this.auditInfo = model.auditInfo;
            this.authorizationLetterAuditPass = model.authorizationLetterAuditPass;
            this.authorizationLetterId = model.authorizationLetterId;
            this.code = model.code;
            this.createDate = model.createDate;
            this.fileUrlList = model.fileUrlList;
            this.message = model.message;
            this.orderId = model.orderId;
            this.qualificationId = model.qualificationId;
            this.registerResult = model.registerResult;
            this.remark = model.remark;
            this.requestId = model.requestId;
            this.signCode = model.signCode;
            this.signIspRegisterDetailList = model.signIspRegisterDetailList;
            this.signName = model.signName;
            this.signStatus = model.signStatus;
            this.signTag = model.signTag;
            this.signUsage = model.signUsage;
            this.thirdParty = model.thirdParty;
            this.trademarkId = model.trademarkId;
        } 

        /**
         * <p>The ID of the app ICP filing entity.</p>
         * 
         * <strong>example:</strong>
         * <p>1000009***123</p>
         */
        public Builder appIcpRecordId(Long appIcpRecordId) {
            this.appIcpRecordId = appIcpRecordId;
            return this;
        }

        /**
         * <p>The content of common scenarios.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="http://www.aliyun.com/">http://www.aliyun.com/</a></p>
         */
        public Builder applyScene(String applyScene) {
            this.applyScene = applyScene;
            return this;
        }

        /**
         * <p>The review information.</p>
         */
        public Builder auditInfo(AuditInfo auditInfo) {
            this.auditInfo = auditInfo;
            return this;
        }

        /**
         * <p>The review status of the letter of authorization. Valid values:</p>
         * <ul>
         * <li>true: Approved.</li>
         * <li>false: Not approved (includes all statuses other than approved).</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder authorizationLetterAuditPass(Boolean authorizationLetterAuditPass) {
            this.authorizationLetterAuditPass = authorizationLetterAuditPass;
            return this;
        }

        /**
         * <p>The ID of the letter of authorization.</p>
         * 
         * <strong>example:</strong>
         * <p>1000********1234</p>
         */
        public Builder authorizationLetterId(Long authorizationLetterId) {
            this.authorizationLetterId = authorizationLetterId;
            return this;
        }

        /**
         * <p>The status code of the request. Valid values:</p>
         * <ul>
         * <li>OK: The request is successful.</li>
         * <li>For other error codes, see <a href="https://help.aliyun.com/document_detail/101346.html">API error codes</a>.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>OK</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The date and time when the text message signature was created. The format is yyyy-MM-dd HH:mm:ss.</p>
         * 
         * <strong>example:</strong>
         * <p>2024-06-03 10:02:34</p>
         */
        public Builder createDate(String createDate) {
            this.createDate = createDate;
            return this;
        }

        /**
         * <p>The list of additional materials, which includes supplementary uploaded business proof files or business screenshot files.</p>
         */
        public Builder fileUrlList(java.util.List<String> fileUrlList) {
            this.fileUrlList = fileUrlList;
            return this;
        }

        /**
         * <p>The description of the status code.</p>
         * 
         * <strong>example:</strong>
         * <p>OK</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>The ticket ID.</p>
         * <p>Reviewers use this parameter when querying the review. You must provide this ticket ID when you request to expedite the review.</p>
         * 
         * <strong>example:</strong>
         * <p>20044156924</p>
         */
        public Builder orderId(String orderId) {
            this.orderId = orderId;
            return this;
        }

        /**
         * <p>The ID of the qualification. This is the ID of the qualification associated with the signature application.</p>
         * 
         * <strong>example:</strong>
         * <p>2004393****</p>
         */
        public Builder qualificationId(Long qualificationId) {
            this.qualificationId = qualificationId;
            return this;
        }

        /**
         * <p><strong>[Deprecated]</strong> Use SignIspRegisterDetailList to view the real-name registration results for each carrier.</p>
         * <p>The real-name registration result of the signature. Valid values:</p>
         * <ul>
         * <li>0: Registration failed.</li>
         * <li>1: Registration successful.</li>
         * <li>2: Registration invalid.</li>
         * <li>-1: No status.</li>
         * </ul>
         * <p>For more information about signature real-name registration and recommended operations, see <a href="https://help.aliyun.com/document_detail/2873145.html">More content and recommended operations for signature real-name registration</a>.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder registerResult(Integer registerResult) {
            this.registerResult = registerResult;
            return this;
        }

        /**
         * <p>The scenario description of the text message signature. The description cannot exceed 200 characters in length.</p>
         * 
         * <strong>example:</strong>
         * <p>Verification code for logon scenarios</p>
         */
        public Builder remark(String remark) {
            this.remark = remark;
            return this;
        }

        /**
         * <p>The ID of the request. This ID is a unique identifier generated by Alibaba Cloud for the request and can be used to troubleshoot and locate issues.</p>
         * 
         * <strong>example:</strong>
         * <p>F655A8D5-B967-440B-8683-DAD6FF8DE990</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The code of the text message signature.</p>
         * 
         * <strong>example:</strong>
         * <p>SIGN_100000077042023_17174665*****_ZM2kG</p>
         */
        public Builder signCode(String signCode) {
            this.signCode = signCode;
            return this;
        }

        /**
         * <p>The list of carrier registration statuses. To obtain the returned data for this parameter, you must <a href="https://api.aliyun.com/api-tools/sdk/Dysmsapi?version=2017-05-25&language=java-tea&tab=primer-doc">update the SDK</a> to version 4.1.2 or later.</p>
         */
        public Builder signIspRegisterDetailList(java.util.List<SignIspRegisterDetailList> signIspRegisterDetailList) {
            this.signIspRegisterDetailList = signIspRegisterDetailList;
            return this;
        }

        /**
         * <p>The name of the text message signature.</p>
         * 
         * <strong>example:</strong>
         * <p>Logon verification</p>
         */
        public Builder signName(String signName) {
            this.signName = signName;
            return this;
        }

        /**
         * <p>The review status of the signature. Valid values:</p>
         * <ul>
         * <li><strong>0</strong>: Under review.</li>
         * <li><strong>1</strong>: Approved.</li>
         * <li><strong>2</strong>: Rejected. Check the AuditInfo.RejectInfo response parameter for the rejection reason.</li>
         * <li><strong>10</strong>: Review canceled.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        public Builder signStatus(Long signStatus) {
            this.signStatus = signStatus;
            return this;
        }

        /**
         * <p>The signature tag. Valid values:</p>
         * <ul>
         * <li>2: Custom signature created by the user.</li>
         * <li>3: Signature provided by the system.</li>
         * <li>4: Test signature.</li>
         * <li>5: Trial signature.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        public Builder signTag(String signTag) {
            this.signTag = signTag;
            return this;
        }

        /**
         * <p>The scenarios of the signature.</p>
         * 
         * <strong>example:</strong>
         * <p>Registered trademark name</p>
         */
        public Builder signUsage(String signUsage) {
            this.signUsage = signUsage;
            return this;
        }

        /**
         * <p>Specifies whether the signature is for self-use or third-party use.</p>
         * <ul>
         * <li><p>false: Self-use (default value).</p>
         * </li>
         * <li><p>true: Third-party use.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder thirdParty(Boolean thirdParty) {
            this.thirdParty = thirdParty;
            return this;
        }

        /**
         * <p>The ID of the trademark entity.</p>
         * 
         * <strong>example:</strong>
         * <p>1000009081***</p>
         */
        public Builder trademarkId(Long trademarkId) {
            this.trademarkId = trademarkId;
            return this;
        }

        public GetSmsSignResponseBody build() {
            return new GetSmsSignResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetSmsSignResponseBody} extends {@link TeaModel}
     *
     * <p>GetSmsSignResponseBody</p>
     */
    public static class AuditInfo extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("AuditDate")
        private String auditDate;

        @com.aliyun.core.annotation.NameInMap("RejectInfo")
        private String rejectInfo;

        private AuditInfo(Builder builder) {
            this.auditDate = builder.auditDate;
            this.rejectInfo = builder.rejectInfo;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static AuditInfo create() {
            return builder().build();
        }

        /**
         * @return auditDate
         */
        public String getAuditDate() {
            return this.auditDate;
        }

        /**
         * @return rejectInfo
         */
        public String getRejectInfo() {
            return this.rejectInfo;
        }

        public static final class Builder {
            private String auditDate; 
            private String rejectInfo; 

            private Builder() {
            } 

            private Builder(AuditInfo model) {
                this.auditDate = model.auditDate;
                this.rejectInfo = model.rejectInfo;
            } 

            /**
             * <p>The review time. The format is yyyy-MM-dd HH:mm:ss.</p>
             * 
             * <strong>example:</strong>
             * <p>2024-06-03 12:02:34</p>
             */
            public Builder auditDate(String auditDate) {
                this.auditDate = auditDate;
                return this;
            }

            /**
             * <p>The reason for the rejection.</p>
             * 
             * <strong>example:</strong>
             * <p>It cannot be determined whether this signature can be applied for based on the qualification information</p>
             */
            public Builder rejectInfo(String rejectInfo) {
                this.rejectInfo = rejectInfo;
                return this;
            }

            public AuditInfo build() {
                return new AuditInfo(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetSmsSignResponseBody} extends {@link TeaModel}
     *
     * <p>GetSmsSignResponseBody</p>
     */
    public static class RegisterStatusReasons extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ReasonCode")
        private String reasonCode;

        @com.aliyun.core.annotation.NameInMap("ReasonDescList")
        private java.util.List<String> reasonDescList;

        private RegisterStatusReasons(Builder builder) {
            this.reasonCode = builder.reasonCode;
            this.reasonDescList = builder.reasonDescList;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static RegisterStatusReasons create() {
            return builder().build();
        }

        /**
         * @return reasonCode
         */
        public String getReasonCode() {
            return this.reasonCode;
        }

        /**
         * @return reasonDescList
         */
        public java.util.List<String> getReasonDescList() {
            return this.reasonDescList;
        }

        public static final class Builder {
            private String reasonCode; 
            private java.util.List<String> reasonDescList; 

            private Builder() {
            } 

            private Builder(RegisterStatusReasons model) {
                this.reasonCode = model.reasonCode;
                this.reasonDescList = model.reasonDescList;
            } 

            /**
             * <p>The reason code for the registration status. Valid values:</p>
             * <ul>
             * <li><strong>UNBINDING_QUA</strong>: The signature is not associated with a qualification.</li>
             * <li><strong>BINDING_INCOMPLETE_QUA</strong>: The associated qualification information is incomplete.</li>
             * <li><strong>NON_REGISTER</strong>: Registration not initiated.</li>
             * <li><strong>REGISTERING</strong>: The signature is being registered.</li>
             * <li><strong>DETECTING</strong>: Detection not initiated or in progress.</li>
             * <li><strong>DETECT_SUCCESS</strong>: Registration successful.</li>
             * <li><strong>QUALIFICATION_ERROR</strong>: Qualification reason.</li>
             * <li><strong>SIGNATURE_ERROR</strong>: Signature reason.</li>
             * <li><strong>SIGNATURE_QUALIFICATION_ERROR</strong>: The relationship between the signature and the qualification does not match.</li>
             * <li><strong>ONE_CODE_MULTIPLE_SIGN</strong>: Extension code reason.</li>
             * <li><strong>OTHERS_ERROR</strong>: Other reasons.</li>
             * <li><strong>REGISTER_TIMEOUT</strong>: Registration timed out.</li>
             * <li><strong>NO_SEND_RECORD</strong>: The signature has no sending records for more than 6 months.</li>
             * <li><strong>EXT_CODE_RECYCLE</strong>: The extension code is reclaimed.</li>
             * <li><strong>SUBPORT_RECYCLE</strong>: The sub-port is regulated by the carrier.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>REGISTER_TIMEOUT</p>
             */
            public Builder reasonCode(String reasonCode) {
                this.reasonCode = reasonCode;
                return this;
            }

            /**
             * <p>The list of reason descriptions. Zero or more reason descriptions may be returned. A returned reason code does not necessarily include a reason description.</p>
             */
            public Builder reasonDescList(java.util.List<String> reasonDescList) {
                this.reasonDescList = reasonDescList;
                return this;
            }

            public RegisterStatusReasons build() {
                return new RegisterStatusReasons(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetSmsSignResponseBody} extends {@link TeaModel}
     *
     * <p>GetSmsSignResponseBody</p>
     */
    public static class SignIspRegisterDetailList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("OperatorCode")
        private String operatorCode;

        @com.aliyun.core.annotation.NameInMap("OperatorCompleteTime")
        private String operatorCompleteTime;

        @com.aliyun.core.annotation.NameInMap("ProductType")
        private String productType;

        @com.aliyun.core.annotation.NameInMap("RegisterStatus")
        private Integer registerStatus;

        @com.aliyun.core.annotation.NameInMap("RegisterStatusReasons")
        private java.util.List<RegisterStatusReasons> registerStatusReasons;

        private SignIspRegisterDetailList(Builder builder) {
            this.operatorCode = builder.operatorCode;
            this.operatorCompleteTime = builder.operatorCompleteTime;
            this.productType = builder.productType;
            this.registerStatus = builder.registerStatus;
            this.registerStatusReasons = builder.registerStatusReasons;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static SignIspRegisterDetailList create() {
            return builder().build();
        }

        /**
         * @return operatorCode
         */
        public String getOperatorCode() {
            return this.operatorCode;
        }

        /**
         * @return operatorCompleteTime
         */
        public String getOperatorCompleteTime() {
            return this.operatorCompleteTime;
        }

        /**
         * @return productType
         */
        public String getProductType() {
            return this.productType;
        }

        /**
         * @return registerStatus
         */
        public Integer getRegisterStatus() {
            return this.registerStatus;
        }

        /**
         * @return registerStatusReasons
         */
        public java.util.List<RegisterStatusReasons> getRegisterStatusReasons() {
            return this.registerStatusReasons;
        }

        public static final class Builder {
            private String operatorCode; 
            private String operatorCompleteTime; 
            private String productType; 
            private Integer registerStatus; 
            private java.util.List<RegisterStatusReasons> registerStatusReasons; 

            private Builder() {
            } 

            private Builder(SignIspRegisterDetailList model) {
                this.operatorCode = model.operatorCode;
                this.operatorCompleteTime = model.operatorCompleteTime;
                this.productType = model.productType;
                this.registerStatus = model.registerStatus;
                this.registerStatusReasons = model.registerStatusReasons;
            } 

            /**
             * <p>The carrier type. Valid values:</p>
             * <ul>
             * <li><strong>mobile</strong>: China Mobile.</li>
             * <li><strong>unicom</strong>: China Unicom.</li>
             * <li><strong>telecom</strong>: China Telecom.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>telecom</p>
             */
            public Builder operatorCode(String operatorCode) {
                this.operatorCode = operatorCode;
                return this;
            }

            /**
             * <p>The feedback time from the carrier. The format is yyyy-MM-dd HH:mm:ss.</p>
             * 
             * <strong>example:</strong>
             * <p>2025-06-13 15:55:26</p>
             */
            public Builder operatorCompleteTime(String operatorCompleteTime) {
                this.operatorCompleteTime = operatorCompleteTime;
                return this;
            }

            /**
             * <p>The product type. Valid values:</p>
             * <ul>
             * <li><strong>verify</strong>: Verification code.</li>
             * <li><strong>notify</strong>: Notification.</li>
             * <li><strong>market</strong>: Promotion.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>verify</p>
             */
            public Builder productType(String productType) {
                this.productType = productType;
                return this;
            }

            /**
             * <p>The registration status. Valid values:</p>
             * <ul>
             * <li><strong>0</strong>: Registration failed. The reason may be that the qualification information is inconsistent with the Ministry of Industry and Information Technology (MIIT) registration information or the carrier does not support it. Log on to the <a href="https://dysms.console.aliyun.com/domestic/text/sign">Short Message Service console</a> to view the specific failure reason and follow the prompts.</li>
             * <li><strong>1</strong>: Registered and pending verification. At least one sub-port carrier has returned a successful registration result. Send verification codes and notification messages to mobile phone numbers of different carriers in small batches and multiple times for verification.</li>
             * <li><strong>2</strong>: Registration invalid. The registration result becomes invalid when the signature has no sending records for more than 6 months. To reuse the signature, initiate the registration again in the <a href="https://dysms.console.aliyun.com/domestic/text/sign">Short Message Service console</a>.</li>
             * <li><strong>3</strong>: Registration successful. At least one sub-port carrier has returned a successful registration result, and the verified message delivery success rate meets expectations. Continue to monitor the delivery success rate.</li>
             * <li><strong>-1</strong>: Registering. No registration result feedback has been received from the carrier. Wait until the signature registration status changes to Registered and pending verification before sending messages in batches. You can try sending messages by using this signature in small batches and multiple times to observe the delivery effect.</li>
             * <li><strong>-2</strong>: Not registered. The reason may be that the current signature is not associated with a real-name qualification or the associated qualification information is incomplete. Modify the current qualification or edit the signature to bind it to another qualification and re-initiate the registration.</li>
             * </ul>
             * <p>For more information about signature real-name registration and recommended operations, see <a href="https://help.aliyun.com/document_detail/2873145.html">More content and recommended operations for signature real-name registration</a>.</p>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder registerStatus(Integer registerStatus) {
                this.registerStatus = registerStatus;
                return this;
            }

            /**
             * <p>The list of reasons for the registration status.</p>
             */
            public Builder registerStatusReasons(java.util.List<RegisterStatusReasons> registerStatusReasons) {
                this.registerStatusReasons = registerStatusReasons;
                return this;
            }

            public SignIspRegisterDetailList build() {
                return new SignIspRegisterDetailList(this);
            } 

        } 

    }
}
