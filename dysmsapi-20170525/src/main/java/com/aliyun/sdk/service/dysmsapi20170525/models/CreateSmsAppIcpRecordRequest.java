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
 * {@link CreateSmsAppIcpRecordRequest} extends {@link RequestModel}
 *
 * <p>CreateSmsAppIcpRecordRequest</p>
 */
public class CreateSmsAppIcpRecordRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AppApprovalDate")
    @com.aliyun.core.annotation.Validation(required = true)
    private String appApprovalDate;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AppIcpLicenseNumber")
    @com.aliyun.core.annotation.Validation(required = true)
    private String appIcpLicenseNumber;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AppIcpRecordPic")
    @com.aliyun.core.annotation.Validation(required = true)
    private String appIcpRecordPic;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AppPrincipalUnitName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String appPrincipalUnitName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AppRuntimePic")
    private String appRuntimePic;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AppServiceName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String appServiceName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AppStoreDownloadPic")
    private String appStoreDownloadPic;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Domain")
    @com.aliyun.core.annotation.Validation(required = true)
    private String domain;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OwnerId")
    private Long ownerId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceOwnerAccount")
    private String resourceOwnerAccount;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceOwnerId")
    private Long resourceOwnerId;

    private CreateSmsAppIcpRecordRequest(Builder builder) {
        super(builder);
        this.appApprovalDate = builder.appApprovalDate;
        this.appIcpLicenseNumber = builder.appIcpLicenseNumber;
        this.appIcpRecordPic = builder.appIcpRecordPic;
        this.appPrincipalUnitName = builder.appPrincipalUnitName;
        this.appRuntimePic = builder.appRuntimePic;
        this.appServiceName = builder.appServiceName;
        this.appStoreDownloadPic = builder.appStoreDownloadPic;
        this.domain = builder.domain;
        this.ownerId = builder.ownerId;
        this.resourceOwnerAccount = builder.resourceOwnerAccount;
        this.resourceOwnerId = builder.resourceOwnerId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateSmsAppIcpRecordRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return appApprovalDate
     */
    public String getAppApprovalDate() {
        return this.appApprovalDate;
    }

    /**
     * @return appIcpLicenseNumber
     */
    public String getAppIcpLicenseNumber() {
        return this.appIcpLicenseNumber;
    }

    /**
     * @return appIcpRecordPic
     */
    public String getAppIcpRecordPic() {
        return this.appIcpRecordPic;
    }

    /**
     * @return appPrincipalUnitName
     */
    public String getAppPrincipalUnitName() {
        return this.appPrincipalUnitName;
    }

    /**
     * @return appRuntimePic
     */
    public String getAppRuntimePic() {
        return this.appRuntimePic;
    }

    /**
     * @return appServiceName
     */
    public String getAppServiceName() {
        return this.appServiceName;
    }

    /**
     * @return appStoreDownloadPic
     */
    public String getAppStoreDownloadPic() {
        return this.appStoreDownloadPic;
    }

    /**
     * @return domain
     */
    public String getDomain() {
        return this.domain;
    }

    /**
     * @return ownerId
     */
    public Long getOwnerId() {
        return this.ownerId;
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

    public static final class Builder extends Request.Builder<CreateSmsAppIcpRecordRequest, Builder> {
        private String appApprovalDate; 
        private String appIcpLicenseNumber; 
        private String appIcpRecordPic; 
        private String appPrincipalUnitName; 
        private String appRuntimePic; 
        private String appServiceName; 
        private String appStoreDownloadPic; 
        private String domain; 
        private Long ownerId; 
        private String resourceOwnerAccount; 
        private Long resourceOwnerId; 

        private Builder() {
            super();
        } 

        private Builder(CreateSmsAppIcpRecordRequest request) {
            super(request);
            this.appApprovalDate = request.appApprovalDate;
            this.appIcpLicenseNumber = request.appIcpLicenseNumber;
            this.appIcpRecordPic = request.appIcpRecordPic;
            this.appPrincipalUnitName = request.appPrincipalUnitName;
            this.appRuntimePic = request.appRuntimePic;
            this.appServiceName = request.appServiceName;
            this.appStoreDownloadPic = request.appStoreDownloadPic;
            this.domain = request.domain;
            this.ownerId = request.ownerId;
            this.resourceOwnerAccount = request.resourceOwnerAccount;
            this.resourceOwnerId = request.resourceOwnerId;
        } 

        /**
         * <p>The ICP filing approval date. The format is YYYY-MM-DD.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>2025-05-22</p>
         */
        public Builder appApprovalDate(String appApprovalDate) {
            this.putQueryParameter("AppApprovalDate", appApprovalDate);
            this.appApprovalDate = appApprovalDate;
            return this;
        }

        /**
         * <p>The ICP filing/license number. The length cannot exceed 15 characters.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>浙B2-20080101</p>
         */
        public Builder appIcpLicenseNumber(String appIcpLicenseNumber) {
            this.putQueryParameter("AppIcpLicenseNumber", appIcpLicenseNumber);
            this.appIcpLicenseNumber = appIcpLicenseNumber;
            return this;
        }

        /**
         * <p>The fileKey of the APP-ICP filing details screenshot.</p>
         * <ol>
         * <li><p>ICP filing query method:
         * Go to the <a href="https://beian.miit.gov.cn/#/Integrated/recordQuery">MIIT Service Platform</a> to query the ICP filing and go to the details page.</p>
         * </li>
         * <li><p>ICP filing file information uploaded to OSS. File upload requirements:</p>
         * </li>
         * </ol>
         * <ul>
         * <li>The name of the file to be uploaded cannot contain Chinese characters or special characters.</li>
         * <li>Only JPG, PNG, GIF, and JPEG image formats are supported. The image size cannot exceed 5 MB.</li>
         * <li>The screenshot must contain the complete URL.</li>
         * <li>Select APP for the filing type in the search.</li>
         * <li>The name of the sponsoring unit must be exactly the same as the name of the enterprise or institution associated with the signature qualification.</li>
         * <li>The ICP filing/license number must be complete and clear.</li>
         * <li>The service name must be exactly the same as the signature name.</li>
         * </ul>
         * <ol start="3">
         * <li>How to obtain the fileKey: <a href="https://help.aliyun.com/document_detail/2833114.html">Upload files through OSS</a>.</li>
         * </ol>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>123456/test1719383196031.jpg</p>
         */
        public Builder appIcpRecordPic(String appIcpRecordPic) {
            this.putQueryParameter("AppIcpRecordPic", appIcpRecordPic);
            this.appIcpRecordPic = appIcpRecordPic;
            return this;
        }

        /**
         * <p>ICP filing: the name of the sponsoring unit. The length cannot exceed 50 characters.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>Alibaba Cloud Computing Ltd</p>
         */
        public Builder appPrincipalUnitName(String appPrincipalUnitName) {
            this.putQueryParameter("AppPrincipalUnitName", appPrincipalUnitName);
            this.appPrincipalUnitName = appPrincipalUnitName;
            return this;
        }

        /**
         * <p>The OSS key of the APP actual runtime screenshot.</p>
         * 
         * <strong>example:</strong>
         * <p>Sample value sample value sample value</p>
         */
        public Builder appRuntimePic(String appRuntimePic) {
            this.putQueryParameter("AppRuntimePic", appRuntimePic);
            this.appRuntimePic = appRuntimePic;
            return this;
        }

        /**
         * <p>ICP filing: the service name. The length cannot exceed 15 characters.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>Alibaba Cloud</p>
         */
        public Builder appServiceName(String appServiceName) {
            this.putQueryParameter("AppServiceName", appServiceName);
            this.appServiceName = appServiceName;
            return this;
        }

        /**
         * <p>The OSS key of the APP app store download screenshot.</p>
         * 
         * <strong>example:</strong>
         * <p>Sample value sample value sample value</p>
         */
        public Builder appStoreDownloadPic(String appStoreDownloadPic) {
            this.putQueryParameter("AppStoreDownloadPic", appStoreDownloadPic);
            this.appStoreDownloadPic = appStoreDownloadPic;
            return this;
        }

        /**
         * <p>The APP app store link.</p>
         * <blockquote>
         * <ul>
         * <li>The link must start with http:// or https://.</li>
         * </ul>
         * </blockquote>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="https://apps.apple.com/cn/app/alibaba-cloud/id981011420">https://apps.apple.com/cn/app/alibaba-cloud/id981011420</a></p>
         */
        public Builder domain(String domain) {
            this.putQueryParameter("Domain", domain);
            this.domain = domain;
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
        public CreateSmsAppIcpRecordRequest build() {
            return new CreateSmsAppIcpRecordRequest(this);
        } 

    } 

}
