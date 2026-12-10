// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.aiccs20191015.models;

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
 * {@link ImportTaskNumberDatasRequest} extends {@link RequestModel}
 *
 * <p>ImportTaskNumberDatasRequest</p>
 */
public class ImportTaskNumberDatasRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DataType")
    @com.aliyun.core.annotation.Validation(required = true)
    private String dataType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("EncryptionType")
    private Long encryptionType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OssFileName")
    private String ossFileName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("OwnerId")
    private Long ownerId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("PhoneNumberList")
    private java.util.List<java.util.Map<String, ?>> phoneNumberList;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceOwnerAccount")
    private String resourceOwnerAccount;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceOwnerId")
    private Long resourceOwnerId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TaskId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String taskId;

    private ImportTaskNumberDatasRequest(Builder builder) {
        super(builder);
        this.dataType = builder.dataType;
        this.encryptionType = builder.encryptionType;
        this.ossFileName = builder.ossFileName;
        this.ownerId = builder.ownerId;
        this.phoneNumberList = builder.phoneNumberList;
        this.resourceOwnerAccount = builder.resourceOwnerAccount;
        this.resourceOwnerId = builder.resourceOwnerId;
        this.taskId = builder.taskId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ImportTaskNumberDatasRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return dataType
     */
    public String getDataType() {
        return this.dataType;
    }

    /**
     * @return encryptionType
     */
    public Long getEncryptionType() {
        return this.encryptionType;
    }

    /**
     * @return ossFileName
     */
    public String getOssFileName() {
        return this.ossFileName;
    }

    /**
     * @return ownerId
     */
    public Long getOwnerId() {
        return this.ownerId;
    }

    /**
     * @return phoneNumberList
     */
    public java.util.List<java.util.Map<String, ?>> getPhoneNumberList() {
        return this.phoneNumberList;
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
     * @return taskId
     */
    public String getTaskId() {
        return this.taskId;
    }

    public static final class Builder extends Request.Builder<ImportTaskNumberDatasRequest, Builder> {
        private String dataType; 
        private Long encryptionType; 
        private String ossFileName; 
        private Long ownerId; 
        private java.util.List<java.util.Map<String, ?>> phoneNumberList; 
        private String resourceOwnerAccount; 
        private Long resourceOwnerId; 
        private String taskId; 

        private Builder() {
            super();
        } 

        private Builder(ImportTaskNumberDatasRequest request) {
            super(request);
            this.dataType = request.dataType;
            this.encryptionType = request.encryptionType;
            this.ossFileName = request.ossFileName;
            this.ownerId = request.ownerId;
            this.phoneNumberList = request.phoneNumberList;
            this.resourceOwnerAccount = request.resourceOwnerAccount;
            this.resourceOwnerId = request.resourceOwnerId;
            this.taskId = request.taskId;
        } 

        /**
         * <p>The data type. Valid values:</p>
         * <ul>
         * <li>EXCEL</li>
         * <li>JSON<blockquote>
         * <p>Notice: API calls currently support only the JSON data type.</notice></p>
         * </blockquote>
         * </li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>JSON</p>
         */
        public Builder dataType(String dataType) {
            this.putQueryParameter("DataType", dataType);
            this.dataType = dataType;
            return this;
        }

        /**
         * <p>The encryption method. Valid values: 0: no encryption. 1: MD5. 2: SHA256. 3: SM3.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder encryptionType(Long encryptionType) {
            this.putQueryParameter("EncryptionType", encryptionType);
            this.encryptionType = encryptionType;
            return this;
        }

        /**
         * <p>The OSS file path. This parameter is not required.</p>
         * <blockquote>
         * <p>API calls do not currently support the Excel data type. Therefore, the method of uploading an OSS file path is currently unavailable.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>123dsdfsdfsdf.xlsx</p>
         */
        public Builder ossFileName(String ossFileName) {
            this.putQueryParameter("OssFileName", ossFileName);
            this.ossFileName = ossFileName;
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
         * <p>If DataType is set to JSON, you must use this field to upload data. A maximum of 1,000 entries can be uploaded in a single request.</p>
         */
        public Builder phoneNumberList(java.util.List<java.util.Map<String, ?>> phoneNumberList) {
            String phoneNumberListShrink = shrink(phoneNumberList, "PhoneNumberList", "json");
            this.putBodyParameter("PhoneNumberList", phoneNumberListShrink);
            this.phoneNumberList = phoneNumberList;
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
         * <p>The task ID.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>119181071278******</p>
         */
        public Builder taskId(String taskId) {
            this.putQueryParameter("TaskId", taskId);
            this.taskId = taskId;
            return this;
        }

        @Override
        public ImportTaskNumberDatasRequest build() {
            return new ImportTaskNumberDatasRequest(this);
        } 

    } 

}
