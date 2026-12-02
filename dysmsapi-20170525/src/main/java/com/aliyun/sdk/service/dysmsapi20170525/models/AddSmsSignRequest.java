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
 * {@link AddSmsSignRequest} extends {@link RequestModel}
 *
 * <p>AddSmsSignRequest</p>
 */
public class AddSmsSignRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OwnerId")
    private Long ownerId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Remark")
    @com.aliyun.core.annotation.Validation(required = true)
    private String remark;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceOwnerAccount")
    private String resourceOwnerAccount;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceOwnerId")
    private Long resourceOwnerId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("SignFileList")
    @com.aliyun.core.annotation.Validation(required = true)
    private java.util.List<SignFileList> signFileList;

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

    private AddSmsSignRequest(Builder builder) {
        super(builder);
        this.ownerId = builder.ownerId;
        this.remark = builder.remark;
        this.resourceOwnerAccount = builder.resourceOwnerAccount;
        this.resourceOwnerId = builder.resourceOwnerId;
        this.signFileList = builder.signFileList;
        this.signName = builder.signName;
        this.signSource = builder.signSource;
        this.signType = builder.signType;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static AddSmsSignRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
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
     * @return signFileList
     */
    public java.util.List<SignFileList> getSignFileList() {
        return this.signFileList;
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

    public static final class Builder extends Request.Builder<AddSmsSignRequest, Builder> {
        private Long ownerId; 
        private String remark; 
        private String resourceOwnerAccount; 
        private Long resourceOwnerId; 
        private java.util.List<SignFileList> signFileList; 
        private String signName; 
        private Integer signSource; 
        private Integer signType; 

        private Builder() {
            super();
        } 

        private Builder(AddSmsSignRequest request) {
            super(request);
            this.ownerId = request.ownerId;
            this.remark = request.remark;
            this.resourceOwnerAccount = request.resourceOwnerAccount;
            this.resourceOwnerId = request.resourceOwnerId;
            this.signFileList = request.signFileList;
            this.signName = request.signName;
            this.signSource = request.signSource;
            this.signType = request.signType;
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
         * <p>The description of the SMS signature scenario. The description can be up to 200 characters in length.</p>
         * <p>The description serves as reference information for signature review. A complete description helps reviewers understand your business scenario and improves review efficiency. Guidelines:</p>
         * <ul>
         * <li><p>Provide the use scenario of your launched business.</p>
         * </li>
         * <li><p>Provide real-scenario SMS examples that reflect your business scenario.</p>
         * </li>
         * <li><p>Provide the content of variable parameters and describe the business scenario and the reason for selecting the variable attribute in detail.</p>
         * </li>
         * <li><p>Provide the website link of your actual business, filed domain name address, or app marketplace download link.</p>
         * </li>
         * <li><p>For logon scenarios, provide a test account and password.</p>
         * </li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>The current SMS signature is used for Double 11 promotional marketing.</p>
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
         * <p>The list of signature files.</p>
         * <p>This parameter is required.</p>
         */
        public Builder signFileList(java.util.List<SignFileList> signFileList) {
            this.putBodyParameter("SignFileList", signFileList);
            this.signFileList = signFileList;
            return this;
        }

        /**
         * <p>The signature name. The signature name must comply with the <a href="~~108076#section-0p8-qn8-mmy~~">signature specifications</a>.</p>
         * <blockquote>
         * <ul>
         * <li>Signature names are case-insensitive. For example, <strong>Aliyun Communication</strong> and <strong>aliyun communication</strong> are considered the same name.</li>
         * <li>If your verification code signature and general-purpose signature have the same name, the system uses the general-purpose signature to send messages by default.</li>
         * </ul>
         * </blockquote>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>China Chinese Chinese.</p>
         */
        public Builder signName(String signName) {
            this.putQueryParameter("SignName", signName);
            this.signName = signName;
            return this;
        }

        /**
         * <p>The source of the signature. Valid values:</p>
         * <ul>
         * <li><strong>0</strong>: the full name or abbreviation of an enterprise or public institution.</li>
         * <li><strong>1</strong>: the full name or abbreviation of a website that has an Chinese Chinese Chinese Chinese filing.</li>
         * <li><strong>2</strong>: the full name or abbreviation of an app.</li>
         * <li><strong>3</strong>: the full name or abbreviation of an official account or mini program.</li>
         * <li><strong>4</strong>: the full name or abbreviation of an e-commerce store.</li>
         * <li><strong>5</strong>: the full name or abbreviation of a trademark.</li>
         * </ul>
         * <p>For more information about signature sources, see <a href="https://www.alibabacloud.com/help/en/sms/user-guide/signature-specifications-1#section-xup-k46-yi4">Signature sources</a>.</p>
         * <blockquote>
         * <p>This operation does not support applying for signatures whose source is <strong>Testing or Learning</strong> or <strong>Online Trial</strong>. To apply for signatures with these sources, go to the <a href="https://dysms.console.aliyun.com/domestic/text/sign/add/qualification">China Chinese Chinese console</a>.</p>
         * </blockquote>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder signSource(Integer signSource) {
            this.putQueryParameter("SignSource", signSource);
            this.signSource = signSource;
            return this;
        }

        /**
         * <p>The type of the signature. Valid values:</p>
         * <ul>
         * <li><strong>0</strong>: verification code</li>
         * <li><strong>1</strong>: general-purpose</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder signType(Integer signType) {
            this.putQueryParameter("SignType", signType);
            this.signType = signType;
            return this;
        }

        @Override
        public AddSmsSignRequest build() {
            return new AddSmsSignRequest(this);
        } 

    } 

    /**
     * 
     * {@link AddSmsSignRequest} extends {@link TeaModel}
     *
     * <p>AddSmsSignRequest</p>
     */
    public static class SignFileList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("FileContents")
        @com.aliyun.core.annotation.Validation(required = true)
        private String fileContents;

        @com.aliyun.core.annotation.NameInMap("FileSuffix")
        @com.aliyun.core.annotation.Validation(required = true)
        private String fileSuffix;

        private SignFileList(Builder builder) {
            this.fileContents = builder.fileContents;
            this.fileSuffix = builder.fileSuffix;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static SignFileList create() {
            return builder().build();
        }

        /**
         * @return fileContents
         */
        public String getFileContents() {
            return this.fileContents;
        }

        /**
         * @return fileSuffix
         */
        public String getFileSuffix() {
            return this.fileSuffix;
        }

        public static final class Builder {
            private String fileContents; 
            private String fileSuffix; 

            private Builder() {
            } 

            private Builder(SignFileList model) {
                this.fileContents = model.fileContents;
                this.fileSuffix = model.fileSuffix;
            } 

            /**
             * <p>The Base64-encoded string of the qualification certificate file for the signature. The image cannot exceed 2 MB. In some scenarios, you must upload a certificate file when applying for a signature.</p>
             * <p>For more information, see <a href="https://help.aliyun.com/document_detail/463316.html">File upload specifications</a>.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>R0lGODlhHAAmAKIHAKqqqsvLy0hISObm5vf394uL****</p>
             */
            public Builder fileContents(String fileContents) {
                this.fileContents = fileContents;
                return this;
            }

            /**
             * <p>The format of the certificate file for the signature. You can upload multiple images. Supported plaintext formats are JPG, PNG, GIF, and JPEG. In some scenarios, you must upload a certificate file when applying for a signature.</p>
             * <blockquote>
             * <p>If the signature is used by others or the signature source of a user who has completed verify your identity - Individual account is an enterprise or public institution name, you must also upload a certificate file and a delegate authorization letter. For details, see <a href="https://help.aliyun.com/document_detail/108076.html">Certificate files</a> and <a href="https://help.aliyun.com/document_detail/56741.html">Letter of authorization</a>.</p>
             * </blockquote>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>jpg</p>
             */
            public Builder fileSuffix(String fileSuffix) {
                this.fileSuffix = fileSuffix;
                return this;
            }

            public SignFileList build() {
                return new SignFileList(this);
            } 

        } 

    }
}
