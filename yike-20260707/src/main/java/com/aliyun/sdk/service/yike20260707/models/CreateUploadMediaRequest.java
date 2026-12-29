// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.yike20260707.models;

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
 * {@link CreateUploadMediaRequest} extends {@link RequestModel}
 *
 * <p>CreateUploadMediaRequest</p>
 */
public class CreateUploadMediaRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("BizConfig")
    private String bizConfig;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("CredentialType")
    private String credentialType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("EntityId")
    private String entityId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("FileInfo")
    private String fileInfo;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("MediaId")
    private String mediaId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("MediaMetaData")
    private String mediaMetaData;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Overwrite")
    private Boolean overwrite;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ProjectId")
    private String projectId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("StorageLocation")
    private String storageLocation;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("UserData")
    private String userData;

    private CreateUploadMediaRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.bizConfig = builder.bizConfig;
        this.credentialType = builder.credentialType;
        this.entityId = builder.entityId;
        this.fileInfo = builder.fileInfo;
        this.mediaId = builder.mediaId;
        this.mediaMetaData = builder.mediaMetaData;
        this.overwrite = builder.overwrite;
        this.projectId = builder.projectId;
        this.storageLocation = builder.storageLocation;
        this.userData = builder.userData;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateUploadMediaRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    /**
     * @return bizConfig
     */
    public String getBizConfig() {
        return this.bizConfig;
    }

    /**
     * @return credentialType
     */
    public String getCredentialType() {
        return this.credentialType;
    }

    /**
     * @return entityId
     */
    public String getEntityId() {
        return this.entityId;
    }

    /**
     * @return fileInfo
     */
    public String getFileInfo() {
        return this.fileInfo;
    }

    /**
     * @return mediaId
     */
    public String getMediaId() {
        return this.mediaId;
    }

    /**
     * @return mediaMetaData
     */
    public String getMediaMetaData() {
        return this.mediaMetaData;
    }

    /**
     * @return overwrite
     */
    public Boolean getOverwrite() {
        return this.overwrite;
    }

    /**
     * @return projectId
     */
    public String getProjectId() {
        return this.projectId;
    }

    /**
     * @return storageLocation
     */
    public String getStorageLocation() {
        return this.storageLocation;
    }

    /**
     * @return userData
     */
    public String getUserData() {
        return this.userData;
    }

    public static final class Builder extends Request.Builder<CreateUploadMediaRequest, Builder> {
        private String regionId; 
        private String bizConfig; 
        private String credentialType; 
        private String entityId; 
        private String fileInfo; 
        private String mediaId; 
        private String mediaMetaData; 
        private Boolean overwrite; 
        private String projectId; 
        private String storageLocation; 
        private String userData; 

        private Builder() {
            super();
        } 

        private Builder(CreateUploadMediaRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.bizConfig = request.bizConfig;
            this.credentialType = request.credentialType;
            this.entityId = request.entityId;
            this.fileInfo = request.fileInfo;
            this.mediaId = request.mediaId;
            this.mediaMetaData = request.mediaMetaData;
            this.overwrite = request.overwrite;
            this.projectId = request.projectId;
            this.storageLocation = request.storageLocation;
            this.userData = request.userData;
        } 

        /**
         * RegionId.
         */
        public Builder regionId(String regionId) {
            this.putHostParameter("RegionId", regionId);
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>The <strong>business configuration JSON</strong>, which includes ProductionId and FolderId.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;ProductionId&quot;: &quot;pd_***&quot;, &quot;FolderId&quot;: &quot;fd_***&quot;}</p>
         */
        public Builder bizConfig(String bizConfig) {
            this.putQueryParameter("BizConfig", bizConfig);
            this.bizConfig = bizConfig;
            return this;
        }

        /**
         * <p>The upload credential type. Valid values:</p>
         * <ul>
         * <li>STS_TOKEN: Default value. Used for direct upload by using the OSS SDK.</li>
         * <li>POST_POLICY: Used for form-based upload.</li>
         * <li>PRESIGNED_URL: Used for pre-signed PUT upload.</li>
         * <li>UPLOAD_TICKET: Ticket mode. The actual credential is issued only when the ticket is exchanged.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>STS_TOKEN</p>
         */
        public Builder credentialType(String credentialType) {
            this.putQueryParameter("CredentialType", credentialType);
            this.credentialType = credentialType;
            return this;
        }

        /**
         * <p>The entity ID. Default value: AiSaasMediaAsset. You can ignore this parameter for general calls.</p>
         * 
         * <strong>example:</strong>
         * <p>AiSaasMediaAsset</p>
         */
        public Builder entityId(String entityId) {
            this.putQueryParameter("EntityId", entityId);
            this.entityId = entityId;
            return this;
        }

        /**
         * <p>The file information, formatted as a JSON string. This parameter is required when creating a new media asset. The Type field is required and valid values are video, audio, and image. Optional fields include Name (file name), Ext (file name extension without the dot), and Size (file size in bytes). This parameter can be omitted when overwriting an existing media asset (Overwrite=true). If omitted, the original media asset type and source file name extension are used.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;Type&quot;:&quot;video&quot;,&quot;Name&quot;:&quot;demo.mp4&quot;,&quot;Ext&quot;:&quot;mp4&quot;,&quot;Size&quot;:10485760}</p>
         */
        public Builder fileInfo(String fileInfo) {
            this.putQueryParameter("FileInfo", fileInfo);
            this.fileInfo = fileInfo;
            return this;
        }

        /**
         * <p>The ID of the existing media asset. This parameter is required when Overwrite is set to true for overwriting an existing media asset. When CredentialType is set to UPLOAD_TICKET, this parameter indicates a ticket exchange. Do not specify this parameter in other credential modes.</p>
         * 
         * <strong>example:</strong>
         * <p>b7e94fc0e*****6e7c5486601</p>
         */
        public Builder mediaId(String mediaId) {
            this.putQueryParameter("MediaId", mediaId);
            this.mediaId = mediaId;
            return this;
        }

        /**
         * <p>The media metadata, formatted as a JSON string. This parameter is required when creating a new media asset. It can include the following fields: Title (title, defaults to FileInfo.Name if not specified), Description, CateId (category ID), Tags (comma-separated), BusinessType (falls back to general for invalid values), CoverURL, DynamicMetaData (JSON string, such as ProductionId), ReferenceId (external reference ID), and RegisterConfig (object containing SearchLibName to specify the search library). This parameter can be omitted when overwriting an existing media asset.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;Title&quot;:&quot;demo&quot;,&quot;Description&quot;:&quot;test&quot;,&quot;Tags&quot;:&quot;test,demo&quot;,&quot;BusinessType&quot;:&quot;general&quot;,&quot;DynamicMetaData&quot;:&quot;{&quot;ProductionId&quot;:&quot;pd_123456&quot;}&quot;}</p>
         */
        public Builder mediaMetaData(String mediaMetaData) {
            this.putQueryParameter("MediaMetaData", mediaMetaData);
            this.mediaMetaData = mediaMetaData;
            return this;
        }

        /**
         * <p>Specifies whether to overwrite the existing media asset. Default value: false. If this parameter is set to true, MediaId is required. The original media asset is reset by clearing old files, snapshots, and analysis artifacts, and its status is set to uploading. Then, credentials are reissued as if it were the first upload.</p>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder overwrite(Boolean overwrite) {
            this.putQueryParameter("Overwrite", overwrite);
            this.overwrite = overwrite;
            return this;
        }

        /**
         * <p>The project ID. This parameter has the highest priority and is written to dynamicMetaData.ProductionId, overwriting the value with the same name in DynamicMetaData. It is automatically paired with the default folder fd__default. Only the default entity is supported. If a non-default entity is specified, an InvalidParameter error is returned. If this parameter is not specified, the system falls back to retrieving ProductionId from the existing data.</p>
         * 
         * <strong>example:</strong>
         * <p>pd_123456</p>
         */
        public Builder projectId(String projectId) {
            this.putQueryParameter("ProjectId", projectId);
            this.projectId = projectId;
            return this;
        }

        /**
         * <p>The specified storage location in the bucket.endpoint format. If this parameter is not specified, the default bucket selection policy is used.</p>
         * 
         * <strong>example:</strong>
         * <p>yike-shared-ap-southeast-1-1.oss-ap-southeast-1.aliyuncs.com</p>
         */
        public Builder storageLocation(String storageLocation) {
            this.putQueryParameter("StorageLocation", storageLocation);
            this.storageLocation = storageLocation;
            return this;
        }

        /**
         * <p>The custom user data, formatted as a JSON string.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;bizId&quot;:&quot;order-123&quot;}</p>
         */
        public Builder userData(String userData) {
            this.putQueryParameter("UserData", userData);
            this.userData = userData;
            return this;
        }

        @Override
        public CreateUploadMediaRequest build() {
            return new CreateUploadMediaRequest(this);
        } 

    } 

}
