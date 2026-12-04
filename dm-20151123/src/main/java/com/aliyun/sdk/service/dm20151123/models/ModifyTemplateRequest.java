// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.dm20151123.models;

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
 * {@link ModifyTemplateRequest} extends {@link RequestModel}
 *
 * <p>ModifyTemplateRequest</p>
 */
public class ModifyTemplateRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("FromType")
    @com.aliyun.core.annotation.Validation(maximum = 2, minimum = 1)
    private Integer fromType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OwnerId")
    private Long ownerId;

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
    @com.aliyun.core.annotation.NameInMap("SmsContent")
    private String smsContent;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SmsType")
    private Integer smsType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TemplateId")
    @com.aliyun.core.annotation.Validation(required = true)
    private Integer templateId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TemplateName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String templateName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TemplateNickName")
    private String templateNickName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TemplateSubject")
    private String templateSubject;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TemplateText")
    private String templateText;

    private ModifyTemplateRequest(Builder builder) {
        super(builder);
        this.fromType = builder.fromType;
        this.ownerId = builder.ownerId;
        this.remark = builder.remark;
        this.resourceOwnerAccount = builder.resourceOwnerAccount;
        this.resourceOwnerId = builder.resourceOwnerId;
        this.smsContent = builder.smsContent;
        this.smsType = builder.smsType;
        this.templateId = builder.templateId;
        this.templateName = builder.templateName;
        this.templateNickName = builder.templateNickName;
        this.templateSubject = builder.templateSubject;
        this.templateText = builder.templateText;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ModifyTemplateRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return fromType
     */
    public Integer getFromType() {
        return this.fromType;
    }

    /**
     * @return ownerId
     */
    public Long getOwnerId() {
        return this.ownerId;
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
     * @return smsContent
     */
    public String getSmsContent() {
        return this.smsContent;
    }

    /**
     * @return smsType
     */
    public Integer getSmsType() {
        return this.smsType;
    }

    /**
     * @return templateId
     */
    public Integer getTemplateId() {
        return this.templateId;
    }

    /**
     * @return templateName
     */
    public String getTemplateName() {
        return this.templateName;
    }

    /**
     * @return templateNickName
     */
    public String getTemplateNickName() {
        return this.templateNickName;
    }

    /**
     * @return templateSubject
     */
    public String getTemplateSubject() {
        return this.templateSubject;
    }

    /**
     * @return templateText
     */
    public String getTemplateText() {
        return this.templateText;
    }

    public static final class Builder extends Request.Builder<ModifyTemplateRequest, Builder> {
        private Integer fromType; 
        private Long ownerId; 
        private String remark; 
        private String resourceOwnerAccount; 
        private Long resourceOwnerId; 
        private String smsContent; 
        private Integer smsType; 
        private Integer templateId; 
        private String templateName; 
        private String templateNickName; 
        private String templateSubject; 
        private String templateText; 

        private Builder() {
            super();
        } 

        private Builder(ModifyTemplateRequest request) {
            super(request);
            this.fromType = request.fromType;
            this.ownerId = request.ownerId;
            this.remark = request.remark;
            this.resourceOwnerAccount = request.resourceOwnerAccount;
            this.resourceOwnerId = request.resourceOwnerId;
            this.smsContent = request.smsContent;
            this.smsType = request.smsType;
            this.templateId = request.templateId;
            this.templateName = request.templateName;
            this.templateNickName = request.templateNickName;
            this.templateSubject = request.templateSubject;
            this.templateText = request.templateText;
        } 

        /**
         * <p>The source channel through which the user connects. Default value: 1.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder fromType(Integer fromType) {
            this.putQueryParameter("FromType", fromType);
            this.fromType = fromType;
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
         * <p>The remarks or application description for the SMS template. This parameter is required only when the templatetype is SMS. Maximum length: 100 characters.</p>
         * 
         * <strong>example:</strong>
         * <p>for verification</p>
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
         * <p>The body content of the SMS template. This parameter is required only when the templatetype is SMS. Length: 2 to 400 characters.</p>
         * 
         * <strong>example:</strong>
         * <p>hello {name}</p>
         */
        public Builder smsContent(String smsContent) {
            this.putQueryParameter("SmsContent", smsContent);
            this.smsContent = smsContent;
            return this;
        }

        /**
         * <p>The business type of the SMS template. This parameter is required only when the templatetype is SMS.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        public Builder smsType(Integer smsType) {
            this.putQueryParameter("SmsType", smsType);
            this.smsType = smsType;
            return this;
        }

        /**
         * <p>The template ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>409481</p>
         */
        public Builder templateId(Integer templateId) {
            this.putQueryParameter("TemplateId", templateId);
            this.templateId = templateId;
            return this;
        }

        /**
         * <p>The template name. Maximum length: 30 characters.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>verification code</p>
         */
        public Builder templateName(String templateName) {
            this.putQueryParameter("TemplateName", templateName);
            this.templateName = templateName;
            return this;
        }

        /**
         * <p>The nickname of the template or the alias of the sender. This parameter is required only when the templatetype is email. Maximum length: 30 characters.</p>
         * 
         * <strong>example:</strong>
         * <p>Lisa Gao</p>
         */
        public Builder templateNickName(String templateNickName) {
            this.putQueryParameter("TemplateNickName", templateNickName);
            this.templateNickName = templateNickName;
            return this;
        }

        /**
         * <p>The subject of the email template. This parameter is required only when the templatetype is email. Maximum length: 256 characters.</p>
         * 
         * <strong>example:</strong>
         * <p>REAL&quot;EN OPEN TONNAGE</p>
         */
        public Builder templateSubject(String templateSubject) {
            this.putQueryParameter("TemplateSubject", templateSubject);
            this.templateSubject = templateSubject;
            return this;
        }

        /**
         * <p>The body content of the email. This parameter is required only when the templatetype is email. Maximum size: 1 MB.</p>
         * 
         * <strong>example:</strong>
         * <p>hello {name}</p>
         */
        public Builder templateText(String templateText) {
            this.putQueryParameter("TemplateText", templateText);
            this.templateText = templateText;
            return this;
        }

        @Override
        public ModifyTemplateRequest build() {
            return new ModifyTemplateRequest(this);
        } 

    } 

}
