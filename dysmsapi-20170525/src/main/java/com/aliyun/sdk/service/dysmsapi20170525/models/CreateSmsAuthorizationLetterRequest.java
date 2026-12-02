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
 * {@link CreateSmsAuthorizationLetterRequest} extends {@link RequestModel}
 *
 * <p>CreateSmsAuthorizationLetterRequest</p>
 */
public class CreateSmsAuthorizationLetterRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Authorization")
    @com.aliyun.core.annotation.Validation(required = true)
    private String authorization;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AuthorizationLetterExpDate")
    @com.aliyun.core.annotation.Validation(required = true)
    private String authorizationLetterExpDate;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AuthorizationLetterName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String authorizationLetterName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AuthorizationLetterPic")
    @com.aliyun.core.annotation.Validation(required = true)
    private String authorizationLetterPic;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OrganizationCode")
    @com.aliyun.core.annotation.Validation(required = true)
    private String organizationCode;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OwnerId")
    private Long ownerId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ProxyAuthorization")
    @com.aliyun.core.annotation.Validation(required = true)
    private String proxyAuthorization;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceOwnerAccount")
    private String resourceOwnerAccount;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceOwnerId")
    private Long resourceOwnerId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("SignList")
    @com.aliyun.core.annotation.Validation(required = true)
    private java.util.List<String> signList;

    private CreateSmsAuthorizationLetterRequest(Builder builder) {
        super(builder);
        this.authorization = builder.authorization;
        this.authorizationLetterExpDate = builder.authorizationLetterExpDate;
        this.authorizationLetterName = builder.authorizationLetterName;
        this.authorizationLetterPic = builder.authorizationLetterPic;
        this.organizationCode = builder.organizationCode;
        this.ownerId = builder.ownerId;
        this.proxyAuthorization = builder.proxyAuthorization;
        this.resourceOwnerAccount = builder.resourceOwnerAccount;
        this.resourceOwnerId = builder.resourceOwnerId;
        this.signList = builder.signList;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateSmsAuthorizationLetterRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return authorization
     */
    public String getAuthorization() {
        return this.authorization;
    }

    /**
     * @return authorizationLetterExpDate
     */
    public String getAuthorizationLetterExpDate() {
        return this.authorizationLetterExpDate;
    }

    /**
     * @return authorizationLetterName
     */
    public String getAuthorizationLetterName() {
        return this.authorizationLetterName;
    }

    /**
     * @return authorizationLetterPic
     */
    public String getAuthorizationLetterPic() {
        return this.authorizationLetterPic;
    }

    /**
     * @return organizationCode
     */
    public String getOrganizationCode() {
        return this.organizationCode;
    }

    /**
     * @return ownerId
     */
    public Long getOwnerId() {
        return this.ownerId;
    }

    /**
     * @return proxyAuthorization
     */
    public String getProxyAuthorization() {
        return this.proxyAuthorization;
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
     * @return signList
     */
    public java.util.List<String> getSignList() {
        return this.signList;
    }

    public static final class Builder extends Request.Builder<CreateSmsAuthorizationLetterRequest, Builder> {
        private String authorization; 
        private String authorizationLetterExpDate; 
        private String authorizationLetterName; 
        private String authorizationLetterPic; 
        private String organizationCode; 
        private Long ownerId; 
        private String proxyAuthorization; 
        private String resourceOwnerAccount; 
        private Long resourceOwnerId; 
        private java.util.List<String> signList; 

        private Builder() {
            super();
        } 

        private Builder(CreateSmsAuthorizationLetterRequest request) {
            super(request);
            this.authorization = request.authorization;
            this.authorizationLetterExpDate = request.authorizationLetterExpDate;
            this.authorizationLetterName = request.authorizationLetterName;
            this.authorizationLetterPic = request.authorizationLetterPic;
            this.organizationCode = request.organizationCode;
            this.ownerId = request.ownerId;
            this.proxyAuthorization = request.proxyAuthorization;
            this.resourceOwnerAccount = request.resourceOwnerAccount;
            this.resourceOwnerId = request.resourceOwnerId;
            this.signList = request.signList;
        } 

        /**
         * <p>The authorizer, which is the signature owner. Only the middle dot <code>·</code>, Chinese brackets <code>【】（）</code>, English parentheses <code>()</code>, and spaces are supported as symbols. Other symbols or pure numeric input is not allowed. The maximum length is 150 characters.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>Cainiao Network Technology Co., Ltd</p>
         */
        public Builder authorization(String authorization) {
            this.putQueryParameter("Authorization", authorization);
            this.authorization = authorization;
            return this;
        }

        /**
         * <p>The validity period of the authorization letter. Format: <code>YYYY-MM-DD~YYYY-MM-DD</code>.</p>
         * <blockquote>
         * <p>The recommended validity period is 1 to 3 years. Set a reasonable time period to avoid an excessively long or short validity period.</p>
         * </blockquote>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>2023-01-01~2026-01-01</p>
         */
        public Builder authorizationLetterExpDate(String authorizationLetterExpDate) {
            this.putQueryParameter("AuthorizationLetterExpDate", authorizationLetterExpDate);
            this.authorizationLetterExpDate = authorizationLetterExpDate;
            return this;
        }

        /**
         * <p>The name of the authorization letter. The name cannot be the same as any of your other authorization letters. Only Chinese characters, English letters, or combinations with numbers are supported. Symbols or pure numeric input is not allowed. The maximum length is 100 characters.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>Cainiao Company Authorization Letter</p>
         */
        public Builder authorizationLetterName(String authorizationLetterName) {
            this.putQueryParameter("AuthorizationLetterName", authorizationLetterName);
            this.authorizationLetterName = authorizationLetterName;
            return this;
        }

        /**
         * <p>The fileKey of the authorization letter.</p>
         * <ol>
         * <li>The file information of the authorization letter uploaded to OSS. Download the <a href="https://help-static-aliyun-doc.aliyuncs.com/file-manage-files/zh-CN/20250414/bvpcmo/%E6%8E%88%E6%9D%83%E5%A7%94%E6%89%98%E4%B9%A6%E6%A8%A1%E7%89%88.doc">authorization letter template</a>, fill in the template according to the <a href="https://help.aliyun.com/document_detail/56741.html">specifications</a>, stamp it, and upload it. File upload requirements:</li>
         * </ol>
         * <ul>
         * <li>The file name cannot contain Chinese characters or special characters.</li>
         * <li>Only images in jpg, png, gif, or jpeg format are supported. The image size cannot exceed 5 MB.</li>
         * </ul>
         * <ol start="2">
         * <li>For information about how to obtain the fileKey, see <a href="https://help.aliyun.com/document_detail/2833114.html">Upload a file through OSS</a>.</li>
         * </ol>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>123456/test1719383196031.jpg</p>
         */
        public Builder authorizationLetterPic(String authorizationLetterPic) {
            this.putQueryParameter("AuthorizationLetterPic", authorizationLetterPic);
            this.authorizationLetterPic = authorizationLetterPic;
            return this;
        }

        /**
         * <p>The unified social credit code of the authorizer. The maximum length is 150 characters. The credit code must be consistent with the unified social credit code field in the qualification information bound to the signature. Otherwise, the signature creation fails.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>9****************A</p>
         */
        public Builder organizationCode(String organizationCode) {
            this.putQueryParameter("OrganizationCode", organizationCode);
            this.organizationCode = organizationCode;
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
         * <p>The authorized party, which is the signature applicant. Only the middle dot <code>·</code>, Chinese brackets <code>【】（）</code>, English parentheses <code>()</code>, and spaces are supported as symbols. Other symbols or pure numeric input is not allowed. The maximum length is 150 characters.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>Alipay (China) Network Technology Co., Ltd</p>
         */
        public Builder proxyAuthorization(String proxyAuthorization) {
            this.putQueryParameter("ProxyAuthorization", proxyAuthorization);
            this.proxyAuthorization = proxyAuthorization;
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
         * <p>The list of authorized signatures. The number of signatures cannot exceed 100.</p>
         * <blockquote>
         * <p>We recommend that you authorize all signatures that you may need in the authorization letter at one time. This prevents signature applications from being rejected because the signature is not within the scope of the authorization letter, which would require you to create a new authorization letter.</p>
         * </blockquote>
         * <p>This parameter is required.</p>
         */
        public Builder signList(java.util.List<String> signList) {
            String signListShrink = shrink(signList, "SignList", "json");
            this.putQueryParameter("SignList", signListShrink);
            this.signList = signList;
            return this;
        }

        @Override
        public CreateSmsAuthorizationLetterRequest build() {
            return new CreateSmsAuthorizationLetterRequest(this);
        } 

    } 

}
