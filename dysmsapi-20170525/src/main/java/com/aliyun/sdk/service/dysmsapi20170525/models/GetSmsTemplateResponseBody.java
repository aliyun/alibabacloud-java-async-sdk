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
 * {@link GetSmsTemplateResponseBody} extends {@link TeaModel}
 *
 * <p>GetSmsTemplateResponseBody</p>
 */
public class GetSmsTemplateResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("ApplyScene")
    private String applyScene;

    @com.aliyun.core.annotation.NameInMap("AuditInfo")
    private AuditInfo auditInfo;

    @com.aliyun.core.annotation.NameInMap("Code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("CreateDate")
    private String createDate;

    @com.aliyun.core.annotation.NameInMap("FileUrlList")
    private FileUrlList fileUrlList;

    @com.aliyun.core.annotation.NameInMap("IntlType")
    private Integer intlType;

    @com.aliyun.core.annotation.NameInMap("Message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("MoreDataFileUrlList")
    private MoreDataFileUrlList moreDataFileUrlList;

    @com.aliyun.core.annotation.NameInMap("OrderId")
    private String orderId;

    @com.aliyun.core.annotation.NameInMap("RelatedSignName")
    private String relatedSignName;

    @com.aliyun.core.annotation.NameInMap("Remark")
    private String remark;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("SignInfoList")
    private SignInfoList signInfoList;

    @com.aliyun.core.annotation.NameInMap("SignList")
    private SignList signList;

    @com.aliyun.core.annotation.NameInMap("TemplateCode")
    private String templateCode;

    @com.aliyun.core.annotation.NameInMap("TemplateContent")
    private String templateContent;

    @com.aliyun.core.annotation.NameInMap("TemplateName")
    private String templateName;

    @com.aliyun.core.annotation.NameInMap("TemplateStatus")
    private String templateStatus;

    @com.aliyun.core.annotation.NameInMap("TemplateTag")
    private Integer templateTag;

    @com.aliyun.core.annotation.NameInMap("TemplateType")
    private String templateType;

    @com.aliyun.core.annotation.NameInMap("VariableAttribute")
    private String variableAttribute;

    @com.aliyun.core.annotation.NameInMap("VendorAuditStatus")
    private java.util.Map<String, ?> vendorAuditStatus;

    private GetSmsTemplateResponseBody(Builder builder) {
        this.applyScene = builder.applyScene;
        this.auditInfo = builder.auditInfo;
        this.code = builder.code;
        this.createDate = builder.createDate;
        this.fileUrlList = builder.fileUrlList;
        this.intlType = builder.intlType;
        this.message = builder.message;
        this.moreDataFileUrlList = builder.moreDataFileUrlList;
        this.orderId = builder.orderId;
        this.relatedSignName = builder.relatedSignName;
        this.remark = builder.remark;
        this.requestId = builder.requestId;
        this.signInfoList = builder.signInfoList;
        this.signList = builder.signList;
        this.templateCode = builder.templateCode;
        this.templateContent = builder.templateContent;
        this.templateName = builder.templateName;
        this.templateStatus = builder.templateStatus;
        this.templateTag = builder.templateTag;
        this.templateType = builder.templateType;
        this.variableAttribute = builder.variableAttribute;
        this.vendorAuditStatus = builder.vendorAuditStatus;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetSmsTemplateResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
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
    public FileUrlList getFileUrlList() {
        return this.fileUrlList;
    }

    /**
     * @return intlType
     */
    public Integer getIntlType() {
        return this.intlType;
    }

    /**
     * @return message
     */
    public String getMessage() {
        return this.message;
    }

    /**
     * @return moreDataFileUrlList
     */
    public MoreDataFileUrlList getMoreDataFileUrlList() {
        return this.moreDataFileUrlList;
    }

    /**
     * @return orderId
     */
    public String getOrderId() {
        return this.orderId;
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
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return signInfoList
     */
    public SignInfoList getSignInfoList() {
        return this.signInfoList;
    }

    /**
     * @return signList
     */
    public SignList getSignList() {
        return this.signList;
    }

    /**
     * @return templateCode
     */
    public String getTemplateCode() {
        return this.templateCode;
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
     * @return templateStatus
     */
    public String getTemplateStatus() {
        return this.templateStatus;
    }

    /**
     * @return templateTag
     */
    public Integer getTemplateTag() {
        return this.templateTag;
    }

    /**
     * @return templateType
     */
    public String getTemplateType() {
        return this.templateType;
    }

    /**
     * @return variableAttribute
     */
    public String getVariableAttribute() {
        return this.variableAttribute;
    }

    /**
     * @return vendorAuditStatus
     */
    public java.util.Map<String, ?> getVendorAuditStatus() {
        return this.vendorAuditStatus;
    }

    public static final class Builder {
        private String applyScene; 
        private AuditInfo auditInfo; 
        private String code; 
        private String createDate; 
        private FileUrlList fileUrlList; 
        private Integer intlType; 
        private String message; 
        private MoreDataFileUrlList moreDataFileUrlList; 
        private String orderId; 
        private String relatedSignName; 
        private String remark; 
        private String requestId; 
        private SignInfoList signInfoList; 
        private SignList signList; 
        private String templateCode; 
        private String templateContent; 
        private String templateName; 
        private String templateStatus; 
        private Integer templateTag; 
        private String templateType; 
        private String variableAttribute; 
        private java.util.Map<String, ?> vendorAuditStatus; 

        private Builder() {
        } 

        private Builder(GetSmsTemplateResponseBody model) {
            this.applyScene = model.applyScene;
            this.auditInfo = model.auditInfo;
            this.code = model.code;
            this.createDate = model.createDate;
            this.fileUrlList = model.fileUrlList;
            this.intlType = model.intlType;
            this.message = model.message;
            this.moreDataFileUrlList = model.moreDataFileUrlList;
            this.orderId = model.orderId;
            this.relatedSignName = model.relatedSignName;
            this.remark = model.remark;
            this.requestId = model.requestId;
            this.signInfoList = model.signInfoList;
            this.signList = model.signList;
            this.templateCode = model.templateCode;
            this.templateContent = model.templateContent;
            this.templateName = model.templateName;
            this.templateStatus = model.templateStatus;
            this.templateTag = model.templateTag;
            this.templateType = model.templateType;
            this.variableAttribute = model.variableAttribute;
            this.vendorAuditStatus = model.vendorAuditStatus;
        } 

        /**
         * <p>The Common scenarios content.</p>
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
         * <p>The status code of the request. Valid values:</p>
         * <ul>
         * <li>OK: The request is successful.</li>
         * <li>Other error codes: For more information, see <a href="https://help.aliyun.com/document_detail/101346.html">API error codes</a>.</li>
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
         * <p>The time when the message template was created. The time is in the YYYY-MM-DD HH:mm:ss format.</p>
         * 
         * <strong>example:</strong>
         * <p>2024-06-03 10:02:34</p>
         */
        public Builder createDate(String createDate) {
            this.createDate = createDate;
            return this;
        }

        /**
         * FileUrlList.
         */
        public Builder fileUrlList(FileUrlList fileUrlList) {
            this.fileUrlList = fileUrlList;
            return this;
        }

        /**
         * <p>The type of the international or Hong Kong, Macao, and Taiwan template. When the <strong>TemplateType</strong> parameter is set to <strong>3</strong>, valid values of this parameter are:</p>
         * <ul>
         * <li><strong>0</strong>: SMS notification.</li>
         * <li><strong>1</strong>: Promotional message.</li>
         * <li><strong>2</strong>: Verification code.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        public Builder intlType(Integer intlType) {
            this.intlType = intlType;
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
         * MoreDataFileUrlList.
         */
        public Builder moreDataFileUrlList(MoreDataFileUrlList moreDataFileUrlList) {
            this.moreDataFileUrlList = moreDataFileUrlList;
            return this;
        }

        /**
         * <p>The ticket ID.</p>
         * <p>This parameter is used by reviewers when querying the review. You must provide this ticket ID when requesting an expedited review.</p>
         * 
         * <strong>example:</strong>
         * <p>2003019****</p>
         */
        public Builder orderId(String orderId) {
            this.orderId = orderId;
            return this;
        }

        /**
         * <p>The associated message signature when the template is applied for.</p>
         * 
         * <strong>example:</strong>
         * <p>Alibaba Cloud</p>
         */
        public Builder relatedSignName(String relatedSignName) {
            this.relatedSignName = relatedSignName;
            return this;
        }

        /**
         * <p>The application description of the message template, which is one of the reference information for template review.</p>
         * 
         * <strong>example:</strong>
         * <p>Apply for a verification code template</p>
         */
        public Builder remark(String remark) {
            this.remark = remark;
            return this;
        }

        /**
         * <p>The ID of the request. The ID is a unique identifier generated by Alibaba Cloud for the request and can be used to troubleshoot and locate issues.</p>
         * 
         * <strong>example:</strong>
         * <p>F655A8D5-B967-440B-8683-DAD6FF8DE990</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * SignInfoList.
         */
        public Builder signInfoList(SignInfoList signInfoList) {
            this.signInfoList = signInfoList;
            return this;
        }

        /**
         * SignList.
         */
        public Builder signList(SignList signList) {
            this.signList = signList;
            return this;
        }

        /**
         * <p>The code of the message template.</p>
         * 
         * <strong>example:</strong>
         * <p>SMS_20375****</p>
         */
        public Builder templateCode(String templateCode) {
            this.templateCode = templateCode;
            return this;
        }

        /**
         * <p>The content of the message template.</p>
         * 
         * <strong>example:</strong>
         * <p>You are registering with your mobile phone number. The verification code is: ${code}. It is valid for 5 minutes</p>
         */
        public Builder templateContent(String templateContent) {
            this.templateContent = templateContent;
            return this;
        }

        /**
         * <p>The name of the message template.</p>
         * 
         * <strong>example:</strong>
         * <p>Verification code</p>
         */
        public Builder templateName(String templateName) {
            this.templateName = templateName;
            return this;
        }

        /**
         * <p>The review status of the template. Valid values:</p>
         * <ul>
         * <li><strong>0</strong>: Under review.</li>
         * <li><strong>1</strong>: Approved.</li>
         * <li><strong>2</strong>: Rejected. The reason for the rejection is returned. Refer to <a href="https://www.alibabacloud.com/help/en/sms/user-guide/causes-of-application-failures-and-suggestions">Suggestions for handling SMS review failures</a>, call the <a href="https://www.alibabacloud.com/help/en/sms/developer-reference/api-dysmsapi-2017-05-25-updatesmstemplate">UpdateSmsTemplate</a> operation, or modify the message template on the <a href="https://dysms.console.aliyun.com/domestic/text/template">Template Management</a> page.</li>
         * <li><strong>10</strong>: Review canceled.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        public Builder templateStatus(String templateStatus) {
            this.templateStatus = templateStatus;
            return this;
        }

        /**
         * <p>The template tag. Valid values:</p>
         * <ul>
         * <li><p>2: Custom template created by the user.</p>
         * </li>
         * <li><p>3: Template provided by the system.</p>
         * </li>
         * <li><p>4: Test template.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        public Builder templateTag(Integer templateTag) {
            this.templateTag = templateTag;
            return this;
        }

        /**
         * <p>The message type. Valid values:</p>
         * <ul>
         * <li><strong>0</strong>: Verification code used to authenticate.</li>
         * <li><strong>1</strong>: SMS notification.</li>
         * <li><strong>2</strong>: Promotional message.</li>
         * <li><strong>3</strong>: International or Hong Kong, Macao, and Taiwan message.</li>
         * </ul>
         * <blockquote>
         * <p>Only users who verify your identity - Enterprise account can apply for promotional messages and international or Hong Kong, Macao, and Taiwan messages. For details about the differences in privileges between individual and enterprise users, see <a href="https://www.alibabacloud.com/help/en/sms/user-guide/usage-notes">Usage notes</a>.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        public Builder templateType(String templateType) {
            this.templateType = templateType;
            return this;
        }

        /**
         * <p>The template variable rules.</p>
         * <p>For more information about the template variable rules, see <a href="https://www.alibabacloud.com/help/en/sms/templaterule-template-variable-parameter-filling-example">Sample document</a>.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;code&quot;:&quot;characterWithNumber&quot;}</p>
         */
        public Builder variableAttribute(String variableAttribute) {
            this.variableAttribute = variableAttribute;
            return this;
        }

        /**
         * <p>The audit status of each carrier. This parameter is returned only for digital messages.</p>
         * <p>The key represents the carrier. Valid values:</p>
         * <ul>
         * <li><p>MOBILE_VENDOR: China Mobile.</p>
         * </li>
         * <li><p>TELECOM_VENDOR: China Telecom.</p>
         * </li>
         * <li><p>UNICOM_VENDOR: China Unicom.</p>
         * </li>
         * </ul>
         * <p>The value represents the audit status. Valid values: </p>
         * <ul>
         * <li><p>0: Under review.</p>
         * </li>
         * <li><p>1: Approved.</p>
         * </li>
         * <li><p>2: Rejected.</p>
         * </li>
         * <li><p>15: Invalid.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>{
         *     &quot;MOBILE_VENDOR&quot;: 0,
         *     &quot;TELCOM_VENDOR&quot;: 0,
         *     &quot;UNICOM_VENDOR&quot;: 0
         *   }</p>
         */
        public Builder vendorAuditStatus(java.util.Map<String, ?> vendorAuditStatus) {
            this.vendorAuditStatus = vendorAuditStatus;
            return this;
        }

        public GetSmsTemplateResponseBody build() {
            return new GetSmsTemplateResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetSmsTemplateResponseBody} extends {@link TeaModel}
     *
     * <p>GetSmsTemplateResponseBody</p>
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
             * <p>The review time. The time is in the YYYY-MM-DD HH:mm:ss format.</p>
             * 
             * <strong>example:</strong>
             * <p>2024-06-03 11:20:34</p>
             */
            public Builder auditDate(String auditDate) {
                this.auditDate = auditDate;
                return this;
            }

            /**
             * <p>The reason for the review rejection.</p>
             * 
             * <strong>example:</strong>
             * <p>The template content contains typos</p>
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
     * {@link GetSmsTemplateResponseBody} extends {@link TeaModel}
     *
     * <p>GetSmsTemplateResponseBody</p>
     */
    public static class FileUrlList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("FileUrl")
        private java.util.List<String> fileUrl;

        private FileUrlList(Builder builder) {
            this.fileUrl = builder.fileUrl;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static FileUrlList create() {
            return builder().build();
        }

        /**
         * @return fileUrl
         */
        public java.util.List<String> getFileUrl() {
            return this.fileUrl;
        }

        public static final class Builder {
            private java.util.List<String> fileUrl; 

            private Builder() {
            } 

            private Builder(FileUrlList model) {
                this.fileUrl = model.fileUrl;
            } 

            /**
             * FileUrl.
             */
            public Builder fileUrl(java.util.List<String> fileUrl) {
                this.fileUrl = fileUrl;
                return this;
            }

            public FileUrlList build() {
                return new FileUrlList(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetSmsTemplateResponseBody} extends {@link TeaModel}
     *
     * <p>GetSmsTemplateResponseBody</p>
     */
    public static class MoreDataFileUrlList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("MoreDataFileUrl")
        private java.util.List<String> moreDataFileUrl;

        private MoreDataFileUrlList(Builder builder) {
            this.moreDataFileUrl = builder.moreDataFileUrl;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static MoreDataFileUrlList create() {
            return builder().build();
        }

        /**
         * @return moreDataFileUrl
         */
        public java.util.List<String> getMoreDataFileUrl() {
            return this.moreDataFileUrl;
        }

        public static final class Builder {
            private java.util.List<String> moreDataFileUrl; 

            private Builder() {
            } 

            private Builder(MoreDataFileUrlList model) {
                this.moreDataFileUrl = model.moreDataFileUrl;
            } 

            /**
             * MoreDataFileUrl.
             */
            public Builder moreDataFileUrl(java.util.List<String> moreDataFileUrl) {
                this.moreDataFileUrl = moreDataFileUrl;
                return this;
            }

            public MoreDataFileUrlList build() {
                return new MoreDataFileUrlList(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetSmsTemplateResponseBody} extends {@link TeaModel}
     *
     * <p>GetSmsTemplateResponseBody</p>
     */
    public static class SignInfoListSignInfoList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("SaleSkuCode")
        private String saleSkuCode;

        @com.aliyun.core.annotation.NameInMap("SignName")
        private String signName;

        @com.aliyun.core.annotation.NameInMap("SkuName")
        private String skuName;

        @com.aliyun.core.annotation.NameInMap("SkuStatus")
        private Integer skuStatus;

        private SignInfoListSignInfoList(Builder builder) {
            this.saleSkuCode = builder.saleSkuCode;
            this.signName = builder.signName;
            this.skuName = builder.skuName;
            this.skuStatus = builder.skuStatus;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static SignInfoListSignInfoList create() {
            return builder().build();
        }

        /**
         * @return saleSkuCode
         */
        public String getSaleSkuCode() {
            return this.saleSkuCode;
        }

        /**
         * @return signName
         */
        public String getSignName() {
            return this.signName;
        }

        /**
         * @return skuName
         */
        public String getSkuName() {
            return this.skuName;
        }

        /**
         * @return skuStatus
         */
        public Integer getSkuStatus() {
            return this.skuStatus;
        }

        public static final class Builder {
            private String saleSkuCode; 
            private String signName; 
            private String skuName; 
            private Integer skuStatus; 

            private Builder() {
            } 

            private Builder(SignInfoListSignInfoList model) {
                this.saleSkuCode = model.saleSkuCode;
                this.signName = model.signName;
                this.skuName = model.skuName;
                this.skuStatus = model.skuStatus;
            } 

            /**
             * SaleSkuCode.
             */
            public Builder saleSkuCode(String saleSkuCode) {
                this.saleSkuCode = saleSkuCode;
                return this;
            }

            /**
             * SignName.
             */
            public Builder signName(String signName) {
                this.signName = signName;
                return this;
            }

            /**
             * SkuName.
             */
            public Builder skuName(String skuName) {
                this.skuName = skuName;
                return this;
            }

            /**
             * SkuStatus.
             */
            public Builder skuStatus(Integer skuStatus) {
                this.skuStatus = skuStatus;
                return this;
            }

            public SignInfoListSignInfoList build() {
                return new SignInfoListSignInfoList(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetSmsTemplateResponseBody} extends {@link TeaModel}
     *
     * <p>GetSmsTemplateResponseBody</p>
     */
    public static class SignInfoList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("SignInfoList")
        private java.util.List<SignInfoListSignInfoList> signInfoList;

        private SignInfoList(Builder builder) {
            this.signInfoList = builder.signInfoList;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static SignInfoList create() {
            return builder().build();
        }

        /**
         * @return signInfoList
         */
        public java.util.List<SignInfoListSignInfoList> getSignInfoList() {
            return this.signInfoList;
        }

        public static final class Builder {
            private java.util.List<SignInfoListSignInfoList> signInfoList; 

            private Builder() {
            } 

            private Builder(SignInfoList model) {
                this.signInfoList = model.signInfoList;
            } 

            /**
             * SignInfoList.
             */
            public Builder signInfoList(java.util.List<SignInfoListSignInfoList> signInfoList) {
                this.signInfoList = signInfoList;
                return this;
            }

            public SignInfoList build() {
                return new SignInfoList(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetSmsTemplateResponseBody} extends {@link TeaModel}
     *
     * <p>GetSmsTemplateResponseBody</p>
     */
    public static class SignList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("SignList")
        private java.util.List<String> signList;

        private SignList(Builder builder) {
            this.signList = builder.signList;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static SignList create() {
            return builder().build();
        }

        /**
         * @return signList
         */
        public java.util.List<String> getSignList() {
            return this.signList;
        }

        public static final class Builder {
            private java.util.List<String> signList; 

            private Builder() {
            } 

            private Builder(SignList model) {
                this.signList = model.signList;
            } 

            /**
             * SignList.
             */
            public Builder signList(java.util.List<String> signList) {
                this.signList = signList;
                return this;
            }

            public SignList build() {
                return new SignList(this);
            } 

        } 

    }
}
