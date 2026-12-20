// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.eds_user20210308.models;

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
 * {@link FileImportUsersRequest} extends {@link RequestModel}
 *
 * <p>FileImportUsersRequest</p>
 */
public class FileImportUsersRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("AutoLockTime")
    private String autoLockTime;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("BusinessChannel")
    private String businessChannel;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("FilePath")
    private String filePath;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("IsLocalAdmin")
    private Boolean isLocalAdmin;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("OwnerType")
    private String ownerType;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("PasswordExpireDays")
    private Integer passwordExpireDays;

    private FileImportUsersRequest(Builder builder) {
        super(builder);
        this.autoLockTime = builder.autoLockTime;
        this.businessChannel = builder.businessChannel;
        this.filePath = builder.filePath;
        this.isLocalAdmin = builder.isLocalAdmin;
        this.ownerType = builder.ownerType;
        this.passwordExpireDays = builder.passwordExpireDays;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static FileImportUsersRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return autoLockTime
     */
    public String getAutoLockTime() {
        return this.autoLockTime;
    }

    /**
     * @return businessChannel
     */
    public String getBusinessChannel() {
        return this.businessChannel;
    }

    /**
     * @return filePath
     */
    public String getFilePath() {
        return this.filePath;
    }

    /**
     * @return isLocalAdmin
     */
    public Boolean getIsLocalAdmin() {
        return this.isLocalAdmin;
    }

    /**
     * @return ownerType
     */
    public String getOwnerType() {
        return this.ownerType;
    }

    /**
     * @return passwordExpireDays
     */
    public Integer getPasswordExpireDays() {
        return this.passwordExpireDays;
    }

    public static final class Builder extends Request.Builder<FileImportUsersRequest, Builder> {
        private String autoLockTime; 
        private String businessChannel; 
        private String filePath; 
        private Boolean isLocalAdmin; 
        private String ownerType; 
        private Integer passwordExpireDays; 

        private Builder() {
            super();
        } 

        private Builder(FileImportUsersRequest request) {
            super(request);
            this.autoLockTime = request.autoLockTime;
            this.businessChannel = request.businessChannel;
            this.filePath = request.filePath;
            this.isLocalAdmin = request.isLocalAdmin;
            this.ownerType = request.ownerType;
            this.passwordExpireDays = request.passwordExpireDays;
        } 

        /**
         * <p>The automatic lock time of the convenience account, in the YYYY-MM-DD HH:mm:ss format.</p>
         * 
         * <strong>example:</strong>
         * <p>2027-12-31 18:00:00</p>
         */
        public Builder autoLockTime(String autoLockTime) {
            this.putBodyParameter("AutoLockTime", autoLockTime);
            this.autoLockTime = autoLockTime;
            return this;
        }

        /**
         * <p>The channel.</p>
         * 
         * <strong>example:</strong>
         * <p>ENTERPRISE</p>
         */
        public Builder businessChannel(String businessChannel) {
            this.putBodyParameter("BusinessChannel", businessChannel);
            this.businessChannel = businessChannel;
            return this;
        }

        /**
         * <p>The object key of the user file to import in OSS.</p>
         * 
         * <strong>example:</strong>
         * <p>import_user_file_folder/1234567890123456/00000000-0000-4000-8000-000000000001_example-users.xlsx</p>
         */
        public Builder filePath(String filePath) {
            this.putBodyParameter("FilePath", filePath);
            this.filePath = filePath;
            return this;
        }

        /**
         * <p>Specifies whether to set the imported account as the local administrator of the cloud desktop.</p>
         */
        public Builder isLocalAdmin(Boolean isLocalAdmin) {
            this.putBodyParameter("IsLocalAdmin", isLocalAdmin);
            this.isLocalAdmin = isLocalAdmin;
            return this;
        }

        /**
         * <p>The activation type of the convenience account to import.</p>
         * 
         * <strong>example:</strong>
         * <p>Normal</p>
         */
        public Builder ownerType(String ownerType) {
            this.putBodyParameter("OwnerType", ownerType);
            this.ownerType = ownerType;
            return this;
        }

        /**
         * <p>The password validity period of the imported account, in days.</p>
         * 
         * <strong>example:</strong>
         * <p>30</p>
         */
        public Builder passwordExpireDays(Integer passwordExpireDays) {
            this.putBodyParameter("PasswordExpireDays", passwordExpireDays);
            this.passwordExpireDays = passwordExpireDays;
            return this;
        }

        @Override
        public FileImportUsersRequest build() {
            return new FileImportUsersRequest(this);
        } 

    } 

}
