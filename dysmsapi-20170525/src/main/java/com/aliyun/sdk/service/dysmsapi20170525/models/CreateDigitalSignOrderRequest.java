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
 * {@link CreateDigitalSignOrderRequest} extends {@link RequestModel}
 *
 * <p>CreateDigitalSignOrderRequest</p>
 */
public class CreateDigitalSignOrderRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ExtendMessage")
    private String extendMessage;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OrderContext")
    private java.util.Map<String, ?> orderContext;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OrderType")
    private String orderType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OwnerId")
    private Long ownerId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("QualificationId")
    private Long qualificationId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("QualificationVersion")
    private Long qualificationVersion;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceOwnerAccount")
    private String resourceOwnerAccount;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceOwnerId")
    private Long resourceOwnerId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SignId")
    private Long signId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SignIndustry")
    private Long signIndustry;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SignName")
    private String signName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SignSource")
    private Long signSource;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Submitter")
    private String submitter;

    private CreateDigitalSignOrderRequest(Builder builder) {
        super(builder);
        this.extendMessage = builder.extendMessage;
        this.orderContext = builder.orderContext;
        this.orderType = builder.orderType;
        this.ownerId = builder.ownerId;
        this.qualificationId = builder.qualificationId;
        this.qualificationVersion = builder.qualificationVersion;
        this.resourceOwnerAccount = builder.resourceOwnerAccount;
        this.resourceOwnerId = builder.resourceOwnerId;
        this.signId = builder.signId;
        this.signIndustry = builder.signIndustry;
        this.signName = builder.signName;
        this.signSource = builder.signSource;
        this.submitter = builder.submitter;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateDigitalSignOrderRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return extendMessage
     */
    public String getExtendMessage() {
        return this.extendMessage;
    }

    /**
     * @return orderContext
     */
    public java.util.Map<String, ?> getOrderContext() {
        return this.orderContext;
    }

    /**
     * @return orderType
     */
    public String getOrderType() {
        return this.orderType;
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
     * @return qualificationVersion
     */
    public Long getQualificationVersion() {
        return this.qualificationVersion;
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
     * @return signId
     */
    public Long getSignId() {
        return this.signId;
    }

    /**
     * @return signIndustry
     */
    public Long getSignIndustry() {
        return this.signIndustry;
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
    public Long getSignSource() {
        return this.signSource;
    }

    /**
     * @return submitter
     */
    public String getSubmitter() {
        return this.submitter;
    }

    public static final class Builder extends Request.Builder<CreateDigitalSignOrderRequest, Builder> {
        private String extendMessage; 
        private java.util.Map<String, ?> orderContext; 
        private String orderType; 
        private Long ownerId; 
        private Long qualificationId; 
        private Long qualificationVersion; 
        private String resourceOwnerAccount; 
        private Long resourceOwnerId; 
        private Long signId; 
        private Long signIndustry; 
        private String signName; 
        private Long signSource; 
        private String submitter; 

        private Builder() {
            super();
        } 

        private Builder(CreateDigitalSignOrderRequest request) {
            super(request);
            this.extendMessage = request.extendMessage;
            this.orderContext = request.orderContext;
            this.orderType = request.orderType;
            this.ownerId = request.ownerId;
            this.qualificationId = request.qualificationId;
            this.qualificationVersion = request.qualificationVersion;
            this.resourceOwnerAccount = request.resourceOwnerAccount;
            this.resourceOwnerId = request.resourceOwnerId;
            this.signId = request.signId;
            this.signIndustry = request.signIndustry;
            this.signName = request.signName;
            this.signSource = request.signSource;
            this.submitter = request.submitter;
        } 

        /**
         * <p>Optional.</p>
         * 
         * <strong>example:</strong>
         * <p>example</p>
         */
        public Builder extendMessage(String extendMessage) {
            this.putQueryParameter("ExtendMessage", extendMessage);
            this.extendMessage = extendMessage;
            return this;
        }

        /**
         * <p>The qualification information. This parameter is required when you create a signature. It is also required when you update a signature and need to change the qualification information.</p>
         * <ul>
         * <li>qualificationCompanyName: the enterprise name. Only the middle dot (·), Chinese brackets ([], ()), English parentheses (()), and spaces are supported. Other symbols or pure numbers are not allowed. The length cannot exceed 150 characters.</li>
         * <li>qualificationOrganizationCode: the unified social credit code of the enterprise (18 digits). Only the 18-digit code consisting of numbers and uppercase or lowercase English letters is supported.</li>
         * <li>qualificationAdminName: the name of the handler (in Chinese) or the legal representative.</li>
         * <li>qualificationAdminIDCard: the ID card number of the handler (18 digits). Only ID cards are supported. The data validation format is the ID card format (18 digits consisting of numbers and letters).</li>
         * <li>qualificationLegalPersonName: the name of the legal representative or the handler.</li>
         * <li>qualificationLegalPersonIDCard: the ID card number (18 digits). Only ID cards are supported. The data validation format is the ID card format (18 digits consisting of numbers and letters).</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>{
         *   &quot;qualificationCompanyName&quot;: &quot;Alibaba&quot;,
         *   &quot;qualificationOrganizationCode&quot;: &quot;91330106MA2A0XABCD&quot;,
         *   &quot;qualificationLegalPersonName&quot;: &quot;Zhang San&quot;,
         *   &quot;qualificationLegalPersonIDCard&quot;: &quot;110105199001011234&quot;,
         *   &quot;qualificationAdminName&quot;: &quot;Li Si&quot;,
         *   &quot;qualificationAdminIDCard&quot;: &quot;11010519900101****&quot;
         * }</p>
         */
        public Builder orderContext(java.util.Map<String, ?> orderContext) {
            String orderContextShrink = shrink(orderContext, "OrderContext", "json");
            this.putQueryParameter("OrderContext", orderContextShrink);
            this.orderContext = orderContext;
            return this;
        }

        /**
         * <p>Required. The request type. Specifies the operation to perform on the signature based on the enumerated values. Valid values:</p>
         * <ul>
         * <li>UPDATE_DIGITALSMS_SIGN: Updates the signature.</li>
         * <li>DELETE_DIGITALSMS_SIGN: Deletes the signature.</li>
         * <li>CREATE_DIGITALSMS_SIGN: Creates the signature.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>CREATE_DIGITALSMS_SIGN</p>
         */
        public Builder orderType(String orderType) {
            this.putQueryParameter("OrderType", orderType);
            this.orderType = orderType;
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
         * <p>Optional.</p>
         * 
         * <strong>example:</strong>
         * <p>41</p>
         */
        public Builder qualificationId(Long qualificationId) {
            this.putQueryParameter("QualificationId", qualificationId);
            this.qualificationId = qualificationId;
            return this;
        }

        /**
         * <p>Optional.</p>
         * 
         * <strong>example:</strong>
         * <p>49</p>
         */
        public Builder qualificationVersion(Long qualificationVersion) {
            this.putQueryParameter("QualificationVersion", qualificationVersion);
            this.qualificationVersion = qualificationVersion;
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
         * <p>The signature ID, which is the unique identifier of the signature in the system.</p>
         * 
         * <strong>example:</strong>
         * <p>80</p>
         */
        public Builder signId(Long signId) {
            this.putQueryParameter("SignId", signId);
            this.signId = signId;
            return this;
        }

        /**
         * <p>The industry type. This parameter is required when you create or update a signature, and is optional when you delete a signature. Valid values:</p>
         * <ul>
         * <li>0: GENERAL.</li>
         * <li>1: ECOMMERCE.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        public Builder signIndustry(Long signIndustry) {
            this.putQueryParameter("SignIndustry", signIndustry);
            this.signIndustry = signIndustry;
            return this;
        }

        /**
         * <p>The signature name. This parameter is required when you create, update, or delete a signature.</p>
         * <ol>
         * <li><p>Only pure Chinese, Chinese and English, Chinese and numbers, or English and numbers are supported. The length must be 2 to 16 characters.</p>
         * </li>
         * <li><p>Input limits:</p>
         * </li>
         * </ol>
         * <ul>
         * <li>Special characters are not allowed, including but not limited to &quot;$, &amp;, %, #, @, !, ^, *, (, ), _, +, -, =, {, }, [, ], |, , :, &quot;, &quot;, &lt;, &gt;, ,, ., /, ?, ~, semicolon, and `&quot;.</li>
         * <li>Pure English letters are not supported.</li>
         * <li>Pure numbers are not supported. Spaces are strictly prohibited, whether single or multiple consecutive spaces.</li>
         * <li>Emojis are not allowed.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Alibaba Cloud Mall</p>
         */
        public Builder signName(String signName) {
            this.putQueryParameter("SignName", signName);
            this.signName = signName;
            return this;
        }

        /**
         * <p>The signature source. This parameter is required when you create or update a signature, and is optional when you delete a signature. Valid values:</p>
         * <ul>
         * <li>0: enterprise or institution.</li>
         * <li>2: app.</li>
         * <li>4: e-commerce or flagship store.</li>
         * <li>5: trademark name.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        public Builder signSource(Long signSource) {
            this.putQueryParameter("SignSource", signSource);
            this.signSource = signSource;
            return this;
        }

        /**
         * <p>Optional.</p>
         * 
         * <strong>example:</strong>
         * <p>110000001750080</p>
         */
        public Builder submitter(String submitter) {
            this.putQueryParameter("Submitter", submitter);
            this.submitter = submitter;
            return this;
        }

        @Override
        public CreateDigitalSignOrderRequest build() {
            return new CreateDigitalSignOrderRequest(this);
        } 

    } 

}
